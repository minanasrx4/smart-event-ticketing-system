package model;

public abstract class Event {
    protected final String eventCode;
    protected final String title;
    protected final double basePrice;

    public Event(String eventCode, String title, double basePrice) {
        if (eventCode == null || eventCode.trim().isEmpty()) {
            throw new IllegalArgumentException("Event code cannot be empty.");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Event title cannot be empty.");
        }
        if (basePrice < 0) {
            throw new IllegalArgumentException("Base price cannot be negative.");
        }
        this.eventCode = eventCode.trim();
        this.title = title.trim();
        this.basePrice = basePrice;
    }

    public String getEventCode() {
        return eventCode;
    }

    public String getTitle() {
        return title;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public abstract double calculateTicketPrice();
}
