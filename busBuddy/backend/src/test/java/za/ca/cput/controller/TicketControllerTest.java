package za.ca.cput.controller;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import za.ca.cput.domain.Booking;
import za.ca.cput.domain.QRCode;
import za.ca.cput.domain.Shuttle;
import za.ca.cput.domain.Ticket;
import za.ca.cput.service.bookingService.BookingService;
import za.ca.cput.service.qRCodeService.QRCodeService;
import za.ca.cput.service.shuttleService.ShuttleService;
import za.ca.cput.service.ticketService.TicketService;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class TicketControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private TicketService ticketService;

    @Autowired(required = false)
    private BookingService bookingService;

    @Autowired(required = false)
    private QRCodeService qrCodeService;

    private final String BASE_URL = "http://localhost:8080/busBuddy/ticket";

    private Ticket ticket;
    private Ticket savedTicket;
    @Autowired
    private ShuttleService shuttleService;

    @BeforeEach
    void setup() {
        // You can mock or create QRCode and Booking as needed for your test data
        QRCode qrCode = null;
        Booking booking = null;

        if (qrCodeService != null) {
            qrCode = new QRCode.Builder()
                    .setData("https://example.com")
                    .setFormat("QR_CODE")
                    .setImage(new byte[]{1, 2, 3, 4})
                    .build();
            qrCode = qrCodeService.create(qrCode);
        }
        Shuttle shuttle = new Shuttle.Builder()
                .setCapacity(20)
                .build();
        shuttle = shuttleService.create(shuttle);

        if (bookingService != null) {
            booking = new Booking.Builder()
                    .setBookingTime(LocalDateTime.now())
                    .setShuttle(shuttle)
                    .build();
            booking = bookingService.create(booking);
        }


        ticket = new Ticket.Builder()
                .setIssuedDate(LocalDateTime.now())
                .setIsVerified(false)
                .setQrCode(qrCode)
                .setBooking(booking)
                .build();

        ticket = ticketService.create(ticket);
    }

    @Test
    @Order(1)
    void createTicket() {
        String url = BASE_URL + "/create";
        ResponseEntity<Ticket> response = restTemplate.postForEntity(url, ticket, Ticket.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());

        savedTicket = response.getBody();
        System.out.println("✅ Created Ticket: " + response.getBody());
    }

    @Test
    @Order(2)
    void readTicket() {
        String url = BASE_URL + "/read/" + ticket.getTicketId();
        ResponseEntity<Ticket> response = restTemplate.getForEntity(url, Ticket.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());

        System.out.println("✅ Read Ticket: " + response.getBody());
    }

    @Test
    @Order(3)
    void getAllTickets() {
        String url = BASE_URL + "/getAll";
        ResponseEntity<Ticket[]> response = restTemplate.getForEntity(url, Ticket[].class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().length > 0);

        System.out.println("✅ All Tickets:");
        for (Ticket t : response.getBody()) {
            System.out.println(t);
        }
    }

    @Test
    @Order(4)
    void updateTicket() {
        assertNotNull(ticket);

        Ticket updated = new Ticket.Builder()
                .setTicketId(ticket.getTicketId())
                .setIssuedDate(ticket.getIssuedDate())
                .setIsVerified(true)
                .setQrCode(ticket.getQrCode())
                .setBooking(ticket.getBooking())
                .build();

        System.out.println("Updating ticket " + updated);

        ResponseEntity<Ticket> response =
                restTemplate.exchange(BASE_URL + "/update", HttpMethod.POST,
                        new HttpEntity<>(updated), Ticket.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        System.out.println("✅ Updated Ticket: " + response.getBody());
    }

    @Test
    @Order(5)
    void deleteTicket() {
        assertNotNull(ticket);
        String url = BASE_URL + "/delete/" + ticket.getTicketId();

        ResponseEntity<Void> response =
                restTemplate.exchange(url, HttpMethod.DELETE, null, Void.class);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        System.out.println("✅ Ticket deleted successfully");
    }
}
