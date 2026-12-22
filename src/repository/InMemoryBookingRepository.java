package repository;

import exception.BookingNotFoundException;
import java.util.ArrayList;
import model.Booking;

public class InMemoryBookingRepository implements BookingRepository {
    private final ArrayList<Booking> bookings = new ArrayList<Booking>();

    @Override
    public void save(Booking booking) {
        if (booking == null) {
            throw new IllegalArgumentException("Booking cannot be null.");
        }
        for (int i = 0; i < bookings.size(); i++) {
            if (bookings.get(i).getBookingId().equals(booking.getBookingId())) {
                bookings.set(i, booking);
                return;
            }
        }
        bookings.add(booking);
    }

    @Override
    public Booking findById(String id) {
        if (id == null) {
            throw new BookingNotFoundException("Booking ID cannot be null.");
        }
        for (Booking booking : bookings) {
            if (booking.getBookingId().equals(id)) {
                return booking;
            }
        }
        throw new BookingNotFoundException("Booking not found: " + id);
    }

    @Override
    public ArrayList<Booking> findAll() {
        return new ArrayList<Booking>(bookings);
    }
}
