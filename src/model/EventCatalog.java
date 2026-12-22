package model;

import java.util.ArrayList;

public class EventCatalog {
    private final ArrayList<Event> events = new ArrayList<Event>();

    public void addEvent(Event event) {
        if (event == null) {
            throw new IllegalArgumentException("Event cannot be null.");
        }
        if (findByCode(event.getEventCode()) != null) {
            throw new IllegalArgumentException("Duplicate event code: " + event.getEventCode());
        }
        events.add(event);
    }

    public Event findByCode(String eventCode) {
        if (eventCode == null) {
            return null;
        }
        for (Event event : events) {
            if (event.getEventCode().equals(eventCode)) {
                return event;
            }
        }
        return null;
    }

    public ArrayList<Event> getAllEvents() {
        return new ArrayList<Event>(events);
    }
}
