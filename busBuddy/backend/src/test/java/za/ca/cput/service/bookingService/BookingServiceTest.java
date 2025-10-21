package za.ca.cput.service.bookingService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import za.ca.cput.domain.Booking;
import za.ca.cput.domain.Shuttle;
import za.ca.cput.repository.ShuttleRepository;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BookingServiceTest {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private ShuttleRepository shuttleRepository;

    private Shuttle shuttle;

    @BeforeEach
    void setUp() {
        // Create and save a shuttle for the booking
        shuttle = new Shuttle.Builder()
                .setCapacity(20)
                .build();
        shuttle = shuttleRepository.save(shuttle);
    }

    @Test
    void testCreateAndReadBooking() {
        Booking booking = new Booking.Builder()
                .setShuttle(shuttle)
                .setBookingTime(LocalDateTime.now())
                .build();

        Booking savedBooking = bookingService.create(booking);
        System.out.println("Saved booking: " + savedBooking);

        assertNotNull(savedBooking.getBookingId());

        Booking readBooking = bookingService.read(savedBooking.getBookingId());
        System.out.println("Read booking: " + readBooking);

        assertEquals(savedBooking.getBookingId(), readBooking.getBookingId());
        assertEquals(shuttle.getShuttleId(), readBooking.getShuttle().getShuttleId());
    }

    @Test
    void testUpdateBooking() {
        Booking booking = new Booking.Builder()
                .setShuttle(shuttle)
                .setBookingTime(LocalDateTime.now())
                .build();

        Booking savedBooking = bookingService.create(booking);

        // Update booking time
        LocalDateTime newTime = LocalDateTime.now().plusHours(2);
        Booking updatedBooking = new Booking.Builder()
                .copy(savedBooking)
                .setBookingTime(newTime)
                .build();

        Booking savedUpdatedBooking = bookingService.update(updatedBooking);
        System.out.println("Updated booking: " + savedUpdatedBooking);

        assertEquals(newTime, savedUpdatedBooking.getBookingTime());
    }

    @Test
    void testDeleteBooking() {
        Booking booking = new Booking.Builder()
                .setShuttle(shuttle)
                .setBookingTime(LocalDateTime.now())
                .build();

        Booking savedBooking = bookingService.create(booking);

        boolean deleted = bookingService.delete(savedBooking.getBookingId());
        System.out.println("Deleted: " + deleted);

        assertTrue(deleted);
        assertNull(bookingService.read(savedBooking.getBookingId()));
    }

    @Test
    void testGetAllBookings() {
        Booking booking1 = new Booking.Builder()
                .setShuttle(shuttle)
                .setBookingTime(LocalDateTime.now())
                .build();

        Booking booking2 = new Booking.Builder()
                .setShuttle(shuttle)
                .setBookingTime(LocalDateTime.now().plusHours(1))
                .build();

        bookingService.create(booking1);
        bookingService.create(booking2);

        List<Booking> bookings = bookingService.getAll();
        bookings.forEach(System.out::println);

    }
}
