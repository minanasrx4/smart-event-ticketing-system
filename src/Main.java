import discount.PercentageDiscount;
import exception.PaymentFailedException;
import model.Booking;
import model.Concert;
import model.Conference;
import model.Customer;
import model.EventCatalog;
import model.SportsMatch;
import notification.EmailNotification;
import notification.NotificationChannel;
import notification.SmsNotification;
import payment.CreditCardPayment;
import payment.WalletPayment;
import refund.FullRefundPolicy;
import refund.HalfRefundPolicy;
import refund.RefundPolicy;
import repository.BookingRepository;
import repository.InMemoryBookingRepository;
import service.BookingService;

public class Main {
    public static void main(String[] args) {
        EventCatalog catalog = new EventCatalog();
        Concert concert = new Concert("CNC-01", "Cairo Summer Concert", 400.00, "Amr Diab", 100.00);
        Conference conference = new Conference("CNF-01", "Tech Summit", 300.00, 2, 50.00);
        SportsMatch match = new SportsMatch("SPT-01", "Derby Match", 200.00, "Al Ahly", "Zamalek", 75.00);
        catalog.addEvent(concert);
        catalog.addEvent(conference);
        catalog.addEvent(match);

        Customer customer = new Customer("Demo Customer", "customer@example.com", "0000000000");

        // =========================================================
        // Test 1: Normal booking
        // =========================================================
        System.out.println("=== Test 1: Normal Booking ===");
        BookingRepository repo1 = new InMemoryBookingRepository();
        RefundPolicy fullRefund = new FullRefundPolicy();
        NotificationChannel emailChannel = new EmailNotification();
        BookingService service1 = new BookingService(repo1, fullRefund, emailChannel);

        Booking booking1 = service1.createBooking(customer);
        service1.addItem(booking1.getBookingId(), catalog.findByCode("CNC-01"), 2);
        service1.applyDiscount(booking1.getBookingId(), new PercentageDiscount(10));

        System.out.printf("Ticket price: %.2f%n", concert.calculateTicketPrice());
        System.out.printf("Original total: %.2f%n", booking1.calculateOriginalTotal());
        System.out.printf("Total after discount: %.2f%n", booking1.calculateTotalAfterDiscount());

        CreditCardPayment card = new CreditCardPayment("1234567812345678");
        double paid1 = service1.checkout(booking1.getBookingId(), card);
        System.out.printf("Checkout completed. Paid: %.2f | isPaid: %s%n", paid1, booking1.isPaid());

        service1.cancel(booking1.getBookingId(), card);
        System.out.println("Booking cancelled. isCancelled: " + booking1.isCancelled());

        try {
            service1.cancel(booking1.getBookingId(), card);
        } catch (IllegalStateException e) {
            System.out.println("Expected exception on second cancel: " + e.getMessage());
        }

        // =========================================================
        // Test 2: Swap test
        // =========================================================
        System.out.println("\n=== Test 2: Swap Test ===");
        BookingRepository repo2 = new InMemoryBookingRepository();
        RefundPolicy halfRefund = new HalfRefundPolicy();
        NotificationChannel smsChannel = new SmsNotification();
        BookingService service2 = new BookingService(repo2, halfRefund, smsChannel);

        Booking booking2 = service2.createBooking(customer);
        service2.addItem(booking2.getBookingId(), catalog.findByCode("CNC-01"), 2);
        service2.applyDiscount(booking2.getBookingId(), new PercentageDiscount(10));

        System.out.printf("Ticket price: %.2f%n", concert.calculateTicketPrice());
        System.out.printf("Original total: %.2f%n", booking2.calculateOriginalTotal());
        System.out.printf("Total after discount: %.2f%n", booking2.calculateTotalAfterDiscount());

        WalletPayment wallet2 = new WalletPayment(2000.00);
        double paid2 = service2.checkout(booking2.getBookingId(), wallet2);
        System.out.printf("Checkout completed. Paid: %.2f | isPaid: %s%n", paid2, booking2.isPaid());

        service2.cancel(booking2.getBookingId(), wallet2);
        System.out.println("Booking cancelled. isCancelled: " + booking2.isCancelled());

        try {
            service2.cancel(booking2.getBookingId(), wallet2);
        } catch (IllegalStateException e) {
            System.out.println("Expected exception on second cancel: " + e.getMessage());
        }

        // =========================================================
        // Test 3: Failed payment
        // =========================================================
        System.out.println("\n=== Test 3: Failed Payment ===");
        BookingRepository repo3 = new InMemoryBookingRepository();
        BookingService service3 = new BookingService(repo3, fullRefund, emailChannel);

        Booking booking3 = service3.createBooking(customer);
        service3.addItem(booking3.getBookingId(), catalog.findByCode("CNC-01"), 2);
        service3.applyDiscount(booking3.getBookingId(), new PercentageDiscount(10));

        WalletPayment lowBalanceWallet = new WalletPayment(100.00);
        try {
            service3.checkout(booking3.getBookingId(), lowBalanceWallet);
        } catch (PaymentFailedException e) {
            System.out.println("Expected PaymentFailedException: " + e.getMessage());
        }
        System.out.println("Booking isPaid after failed payment: " + booking3.isPaid());
    }
}
