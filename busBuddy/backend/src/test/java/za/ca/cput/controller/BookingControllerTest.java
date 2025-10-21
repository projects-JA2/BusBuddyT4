package za.ca.cput.controller;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import za.ca.cput.domain.Booking;
import za.ca.cput.domain.Shuttle;
import za.ca.cput.service.bookingService.BookingService;
import za.ca.cput.service.shuttleService.IShuttleService;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class BookingControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private BookingService bookingService;

    @Autowired
    private IShuttleService shuttleService;

    private final String BASE_URL = "http://localhost:8080/busBuddy/booking";

    private Shuttle shuttle;
    private Booking booking;
    private Booking savedBooking;

    @BeforeEach
    void setup() {
        // Ensure a shuttle exists before creating booking
        shuttle = new Shuttle.Builder()
                .setCapacity(15)
                .setLicensePlate("CA" + System.currentTimeMillis())
                .build();
        shuttle = shuttleService.create(shuttle);

        booking = new Booking.Builder()
                .setShuttle(shuttle)
                .setBookingTime(LocalDateTime.now())
                .build();

        savedBooking = bookingService.create(booking);
        System.out.println("🔹 Setup saved booking: " + savedBooking);
    }

    @Test
    @Order(1)
    void createBooking() {
        String url = BASE_URL + "/create";
        ResponseEntity<Booking> response = restTemplate.postForEntity(url, booking, Booking.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        savedBooking = response.getBody();
        System.out.println("✅ Created booking: " + savedBooking);
    }

    @Test
    @Order(2)
    void readBooking() {
        String url = BASE_URL + "/read/" + savedBooking.getBookingId();
        ResponseEntity<Booking> response = restTemplate.getForEntity(url, Booking.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        System.out.println("✅ Read booking: " + response.getBody());
    }

    @Test
    @Order(3)
    void getAllBookings() {
        String url = BASE_URL + "/getAll";
        ResponseEntity<Booking[]> response = restTemplate.getForEntity(url, Booking[].class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().length > 0);
        System.out.println("✅ All bookings:");
        for (Booking b : response.getBody()) {
            System.out.println(b);
        }
    }

    @Test
    @Order(4)
    void updateBooking() {
        Booking updatedBooking = new Booking.Builder()
                .copy(savedBooking)
                .setBookingTime(LocalDateTime.now().plusDays(1))
                .build();

        System.out.println("🔹 Sending update for: " + updatedBooking);
        ResponseEntity<Booking> response = restTemplate.exchange(
                BASE_URL + "/update",
                HttpMethod.POST,
                new HttpEntity<>(updatedBooking),
                Booking.class
        );

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        System.out.println("✅ Updated booking: " + response.getBody());
    }

    @Test
    @Order(5)
    void deleteBooking() {
        String url = BASE_URL + "/delete/" + savedBooking.getBookingId();
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.DELETE, null, String.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        System.out.println("✅ Booking deleted successfully");
    }
}
