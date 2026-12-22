package model;

import discount.DiscountStrategy;
import discount.NoDiscount;
import java.util.ArrayList;

public class Booking {
    private final String bookingId;
    private final Customer customer;
    private final ArrayList<BookingItem> items;
    private DiscountStrategy discount;
    private boolean paid;
    private boolean cancelled;
    private double amountPaid;

    public Booking(String bookingId, Customer customer) {
        if (bookingId == null || bookingId.trim().isEmpty()) {
            throw new IllegalArgumentException("Booking ID cannot be empty.");
        }
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null.");
        }
        this.bookingId = bookingId.trim();
        this.customer = customer;
        this.items = new ArrayList<BookingItem>();
        this.discount = new NoDiscount();
        this.paid = false;
        this.cancelled = false;
        this.amountPaid = 0.0;
    }

    public String getBookingId() {
        return bookingId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public ArrayList<BookingItem> getItems() {
        return new ArrayList<BookingItem>(items);
    }

    public DiscountStrategy getDiscount() {
        return discount;
    }

    public void setDiscount(DiscountStrategy discount) {
        if (discount == null) {
            throw new IllegalArgumentException("Discount strategy cannot be null.");
        }
        this.discount = discount;
    }

    public boolean isPaid() {
        return paid;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public void addItem(Event event, int quantity) {
        items.add(new BookingItem(event, quantity));
    }

    public double calculateOriginalTotal() {
        double total = 0.0;
        for (BookingItem item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    public double calculateTotalAfterDiscount() {
        return discount.apply(calculateOriginalTotal());
    }

    public void markPaid(double amount) {
        if (paid) {
            throw new IllegalStateException("Booking is already paid.");
        }
        if (cancelled) {
            throw new IllegalStateException("Cannot pay for a cancelled booking.");
        }
        this.paid = true;
        this.amountPaid = amount;
    }

    public void markCancelled() {
        if (!paid) {
            throw new IllegalStateException("Cannot cancel an unpaid booking.");
        }
        if (cancelled) {
            throw new IllegalStateException("Booking is already cancelled.");
        }
        this.cancelled = true;
    }
}
