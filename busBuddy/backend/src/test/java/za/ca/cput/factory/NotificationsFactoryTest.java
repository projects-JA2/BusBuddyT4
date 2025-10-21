package za.ca.cput.factory;

import org.junit.jupiter.api.Test;
import za.ca.cput.domain.Notifications;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class NotificationsFactoryTest {

    @Test
    void createNotification_success() {
        // Sample data
        String title = "System Alert";
        String message = "Your booking has been confirmed.";
        LocalDateTime sentTime = LocalDateTime.of(2025, 10, 8, 17, 0);
        boolean isRead = false;
        Long recipientId = 101L;
        String recipientRole = "STUDENT";

        // Create notification
        Notifications notification = NotificationsFactory.createNotification(title, message, sentTime,
                isRead, recipientId, recipientRole);

        // Assertions
        assertNotNull(notification);
        assertEquals(title, notification.getTitle());
        assertEquals(message, notification.getMessage());
        assertEquals(sentTime, notification.getSentTime());
        assertEquals(isRead, notification.isRead());
        assertEquals(recipientId, notification.getRecipientId());
        assertEquals(recipientRole, notification.getRecipientRole());
    }

    @Test
    void createNotification_nullInputs_returnsNull() {
        Notifications notification = NotificationsFactory.createNotification(null, null, null,
                false, null, null);
        assertNull(notification);
    }
}
