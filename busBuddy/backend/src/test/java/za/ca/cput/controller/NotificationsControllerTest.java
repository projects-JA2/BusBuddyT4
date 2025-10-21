package za.ca.cput.controller;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import za.ca.cput.domain.Notifications;
import za.ca.cput.service.notificationsService.NotificationsService;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class NotificationsControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private NotificationsService service;

    private final String BASE_URL = "http://localhost:8080/busBuddy/notifications";

    private Notifications notification;
    private Notifications savedNotification;

    @BeforeEach
    void setup() {
        notification = new Notifications.Builder()
                .setTitle("Test Notification")
                .setMessage("This is a test notification")
                .setSentTime(LocalDateTime.now())
                .setRead(false)
                .setRecipientId(1L)
                .setRecipientRole("STUDENT")
                .build();

        savedNotification = service.create(notification);
        System.out.println("🔹 Setup saved notification: " + savedNotification);
    }

    @Test
    @Order(1)
    void createNotification() {
        String url = BASE_URL + "/create";
        ResponseEntity<Notifications> response = restTemplate.postForEntity(url, notification, Notifications.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        savedNotification = response.getBody();
        System.out.println("✅ Created notification: " + savedNotification);
    }

    @Test
    @Order(2)
    void readNotification() {
        String url = BASE_URL + "/read/" + savedNotification.getNotificationId();
        ResponseEntity<Notifications> response = restTemplate.getForEntity(url, Notifications.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        System.out.println("✅ Read notification: " + response.getBody());
    }

    @Test
    @Order(3)
    void getAllNotifications() {
        String url = BASE_URL + "/getAll";
        ResponseEntity<Notifications[]> response = restTemplate.getForEntity(url, Notifications[].class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().length > 0);
        System.out.println("✅ All notifications:");
        for (Notifications n : response.getBody()) {
            System.out.println(n);
        }
    }

    @Test
    @Order(4)
    void updateNotification() {
        Notifications updated = new Notifications.Builder()
                .copy(savedNotification)
                .setRead(true)
                .build();

        System.out.println("🔹 Updating notification: " + updated);
        ResponseEntity<Notifications> response = restTemplate.exchange(
                BASE_URL + "/update",
                HttpMethod.POST,
                new HttpEntity<>(updated),
                Notifications.class
        );

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        System.out.println("✅ Updated notification: " + response.getBody());
    }

    @Test
    @Order(5)
    void deleteNotification() {
        String url = BASE_URL + "/delete/" + savedNotification.getNotificationId();
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.DELETE, null, String.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        System.out.println("✅ Notification deleted successfully");
    }
}
