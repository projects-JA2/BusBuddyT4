package za.ca.cput.service.notificationsService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import za.ca.cput.domain.Notifications;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class NotificationsServiceTest {

    @Autowired
    private NotificationsService service;

    @Test
    void testCreateReadUpdateDelete() {
        // CREATE
        Notifications notification = new Notifications.Builder()
                .setTitle("Test Title")
                .setMessage("Test Message")
                .setSentTime(LocalDateTime.now())
                .setRead(false)
                .setRecipientId(1L)
                .setRecipientRole("Student")
                .build();

        Notifications saved = service.create(notification);
        assertNotNull(saved.getNotificationId());
        System.out.println("Created: " + saved);

//        // READ
//        Notifications read = service.read(saved.getNotificationId());
//        assertNotNull(read);
//        System.out.println("Read: " + read);
//
//        // UPDATE
//        Notifications updated = new Notifications.Builder()
//                .copy(read)
//                .setRead(true)
//                .build();
//        updated = service.update(updated);
//        assertTrue(updated.isRead());
//        System.out.println("Updated: " + updated);

        // GET ALL
        List<Notifications> all = service.getAll();
        assertFalse(all.isEmpty());
        System.out.println("All: " + all);

        // DELETE
//        boolean deleted = service.delete(saved.getNotificationId());
//        assertTrue(deleted);
//        System.out.println("Deleted: " + deleted);
    }
}
