package model;

public class BookingItem {
    private final Event event;
    private final int quantity;

    public BookingItem(Event event, int quantity) {
        if (event == null) {
            throw new IllegalArgumentException("Event cannot be null.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }
        this.event = event;
        this.quantity = quantity;
    }

    public Event getEvent() {
        return event;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getSubtotal() {
        return event.calculateTicketPrice() * quantity;
    }
}
