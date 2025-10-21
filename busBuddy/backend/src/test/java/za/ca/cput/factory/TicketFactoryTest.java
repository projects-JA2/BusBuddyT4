package za.ca.cput.factory;

import org.junit.jupiter.api.Test;
import za.ca.cput.domain.Booking;
import za.ca.cput.domain.QRCode;
import za.ca.cput.domain.Ticket;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class TicketFactoryTest {

    @Test
    void createTicket_success() {
        // Sample data
        LocalDateTime issuedDate = LocalDateTime.of(2025, 10, 8, 16, 0);
        Boolean isVerified = true;
        byte[] sampleImage = {0x01, 0x02, 0x03, 0x04};
        QRCode qrCode = new QRCode.Builder()
                .setData("https://example.com")
                .setFormat("PNG")
                .setImage(sampleImage)
                .build();
        Booking booking = new Booking.Builder()
                .setBookingId(1L)
                .setBookingTime(LocalDateTime.of(2025, 10, 8, 14, 0))
                .build();

        // Create Ticket using factory
        Ticket ticket = TicketFactory.createTicket(issuedDate, isVerified, qrCode, booking);

        // Assertions
        assertNotNull(ticket);
        assertEquals(issuedDate, ticket.getIssuedDate());
        assertEquals(isVerified, ticket.getVerified());
        assertEquals(qrCode, ticket.getQrCode());
        assertEquals(booking, ticket.getBooking());
    }

    @Test
    void createTicket_nullInputs_returnsNull() {
        Ticket ticket = TicketFactory.createTicket(null, null, null, null);
        assertNull(ticket);
    }
}
