package za.ca.cput.service.ticketService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import za.ca.cput.domain.*;
import za.ca.cput.repository.BookingRepository;
import za.ca.cput.repository.QRCodeRepository;
import za.ca.cput.repository.ShuttleRepository;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TicketServiceTest {

    @Autowired
    private TicketService ticketService;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private ShuttleRepository shuttleRepository;

    @Autowired
    private QRCodeRepository qrCodeRepository;

    private Booking booking;
    private QRCode qrCode;

    @BeforeEach
    void setUp() {
        // Save shuttle
        Shuttle shuttle = new Shuttle.Builder().setCapacity(20).build();
        shuttle = shuttleRepository.save(shuttle);

        // Save booking
        booking = new Booking.Builder()
                .setShuttle(shuttle)
                .setBookingTime(LocalDateTime.now())
                .build();
        booking = bookingRepository.save(booking);

        // Save QRCode
        qrCode = new QRCode.Builder()
                .setData("Sample QR Data")
                .setFormat("PNG")
                .build();
        qrCode = qrCodeRepository.save(qrCode);
    }

    @Test
    void testCreateAndReadTicket() {
        Ticket ticket = new Ticket.Builder()
                .setBooking(booking)
                .setQrCode(qrCode)
                .setIssuedDate(LocalDateTime.now())
                .setIsVerified(false)
                .build();

        Ticket savedTicket = ticketService.create(ticket);
        System.out.println("Saved ticket: " + savedTicket);

        assertNotNull(savedTicket.getTicketId());

        Ticket readTicket = ticketService.read(savedTicket.getTicketId());
        System.out.println("Read ticket: " + readTicket);

        assertEquals(savedTicket.getTicketId(), readTicket.getTicketId());
        assertEquals(booking.getBookingId(), readTicket.getBooking().getBookingId());
        assertEquals(qrCode.getId(), readTicket.getQrCode().getId());
    }

    @Test
    void testUpdateTicket() {
        Ticket ticket = new Ticket.Builder()
                .setBooking(booking)
                .setQrCode(qrCode)
                .setIssuedDate(LocalDateTime.now())
                .setIsVerified(false)
                .build();

        Ticket savedTicket = ticketService.create(ticket);

        // Update verification
        Ticket updatedTicket = new Ticket.Builder()
                .setTicketId(savedTicket.getTicketId())
                .setBooking(savedTicket.getBooking())
                .setQrCode(savedTicket.getQrCode())
                .setIssuedDate(savedTicket.getIssuedDate())
                .setIsVerified(true)
                .build();

        Ticket savedUpdatedTicket = ticketService.update(updatedTicket);
        System.out.println("Updated ticket: " + savedUpdatedTicket);

        assertTrue(savedUpdatedTicket.getVerified());
    }

    @Test
    void testDeleteTicket() {
        Ticket ticket = new Ticket.Builder()
                .setBooking(booking)
                .setQrCode(qrCode)
                .setIssuedDate(LocalDateTime.now())
                .setIsVerified(false)
                .build();

        Ticket savedTicket = ticketService.create(ticket);

        boolean deleted = ticketService.delete(savedTicket.getTicketId());
        System.out.println("Deleted: " + deleted);

        assertTrue(deleted);
        assertNull(ticketService.read(savedTicket.getTicketId()));
    }

    @Test
    void testGetAllTickets() {

        List<Ticket> tickets = ticketService.getAll();
        tickets.forEach(System.out::println);

    }
}
