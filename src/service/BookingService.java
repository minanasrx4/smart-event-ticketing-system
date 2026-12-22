package service;

import discount.DiscountStrategy;
import exception.PaymentFailedException;
import model.Booking;
import model.Customer;
import model.Event;
import notification.NotificationChannel;
import payment.Payable;
import payment.Refundable;
import refund.RefundPolicy;
import repository.BookingRepository;

public class BookingService {
    private final BookingRepository repository;
    private final RefundPolicy refundPolicy;
    private final NotificationChannel notificationChannel;
    private int bookingCounter = 0;

    public BookingService(BookingRepository repository,
                          RefundPolicy refundPolicy,
                          NotificationChannel notificationChannel) {
        if (repository == null || refundPolicy == null || notificationChannel == null) {
            throw new IllegalArgumentException("Service dependencies cannot be null.");
        }
        this.repository = repository;
        this.refundPolicy = refundPolicy;
        this.notificationChannel = notificationChannel;
    }

    public Booking createBooking(Customer customer) {
        bookingCounter++;
        String bookingId = "B" + bookingCounter;
        Booking booking = new Booking(bookingId, customer);
        repository.save(booking);
        return booking;
    }

    public void addItem(String bookingId, Event event, int quantity) {
        Booking booking = repository.findById(bookingId);
        booking.addItem(event, quantity);
        repository.save(booking);
    }

    public void applyDiscount(String bookingId, DiscountStrategy discount) {
        Booking booking = repository.findById(bookingId);
        booking.setDiscount(discount);
        repository.save(booking);
    }

    public double checkout(String bookingId, Payable paymentMethod) {
        Booking booking = repository.findById(bookingId);
        if (booking.isPaid()) {
            throw new IllegalStateException("Booking " + bookingId + " is already paid.");
        }
        if (booking.isCancelled()) {
            throw new IllegalStateException("Cannot pay for a cancelled booking: " + bookingId);
        }

        double totalAfterDiscount = booking.calculateTotalAfterDiscount();
        boolean accepted = paymentMethod.pay(totalAfterDiscount);
        if (!accepted) {
            throw new PaymentFailedException("Payment declined for booking " + bookingId);
        }

        booking.markPaid(totalAfterDiscount);
        repository.save(booking);
        notificationChannel.send(
                booking.getCustomer().getEmail(),
                "Booking " + bookingId + " paid successfully. Amount: " + String.format("%.2f", totalAfterDiscount)
        );
        return totalAfterDiscount;
    }

    public void cancel(String bookingId, Refundable refundMethod) {
        Booking booking = repository.findById(bookingId);
        if (!booking.isPaid()) {
            throw new IllegalStateException("Cannot cancel an unpaid booking: " + bookingId);
        }
        if (booking.isCancelled()) {
            throw new IllegalStateException("Booking " + bookingId + " is already cancelled.");
        }

        double refundAmount = refundPolicy.calculateRefund(booking.getAmountPaid());
        refundMethod.refund(refundAmount);
        booking.markCancelled();
        repository.save(booking);
        notificationChannel.send(
                booking.getCustomer().getEmail(),
                "Booking " + bookingId + " cancelled. Refund amount: " + String.format("%.2f", refundAmount)
        );
    }
}
