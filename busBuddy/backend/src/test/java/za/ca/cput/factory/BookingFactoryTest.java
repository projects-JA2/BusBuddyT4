package za.ca.cput.factory;

import org.junit.jupiter.api.Test;
import za.ca.cput.domain.Booking;
import za.ca.cput.domain.Shuttle;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class BookingFactoryTest {

    @Test
    void createBooking() {
        // Sample data
        Long bookingId = 1L;
        LocalDateTime bookingTime = LocalDateTime.of(2025, 10, 8, 14, 30);
        Shuttle shuttle = new Shuttle.Builder().build();

        Booking booking = BookingFactory.createBooking(bookingTime, shuttle);

        assertNotNull(booking);
        assertEquals(bookingTime, booking.getBookingTime());
    }
}
