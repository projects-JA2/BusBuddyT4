package za.ca.cput.controller;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import za.ca.cput.domain.*;
import za.ca.cput.service.bookingService.BookingService;
import za.ca.cput.service.feedbackService.FeedbackService;
import za.ca.cput.service.shuttleService.ShuttleService;
import za.ca.cput.service.studentService.StudentService;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class FeedbackControllerTest {

    @Autowired
    private ShuttleService shuttleService;
    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private FeedbackService feedbackService;

    private final String BASE_URL =  "http://localhost:8080/busBuddy/feedback";

    private static Feedback testFeedback;


    @Autowired
    private  StudentService studentService;
    @Autowired
    private BookingService bookingService;

    private  Feedback feedback;
    private  Shuttle shuttle;
    private  Student student;
    private  Booking booking;

    @BeforeEach
    void setup() {
        shuttle = new Shuttle.Builder()
                .setCapacity(20)
                .setLicensePlate("TEST123")
                .build();
        shuttle = shuttleService.create(shuttle);

        student = new Student.Builder()
                .setFirstName("John")
                .setLastName("Doe")
                .setEmail("john.doe+" + System.nanoTime() + "@example.com")
                .build();
        student = studentService.create(student);

        booking = new Booking.Builder()
                .setShuttle(shuttle)
                .setBookingTime(LocalDateTime.now())
                .build();
        booking = bookingService.create(booking);

        feedback = new Feedback.Builder()
                .setComment("Good service")
                .setRating(5)
                .setShuttle(shuttle)
                .setStudent(student)
                .setBooking(booking)
                .build();
        feedback = feedbackService.create(feedback);
    }


    @Test
    @Order(1)
    void createFeedback() {
        Feedback newFeedback = new Feedback.Builder()
                .setComment("Average service")
                .setRating(3)
                .setShuttle(shuttle)
                .setBooking(booking)
                .setStudent(student)
                .build();

        ResponseEntity<Feedback> response = restTemplate.postForEntity(BASE_URL + "/create", newFeedback, Feedback.class);
        System.out.println(newFeedback);
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());

        Feedback created = response.getBody();
        assertNotNull(created);

        System.out.println("✅ Created Feedback: " + created);
        testFeedback = created; // save ID for later tests
    }

    @Test
    @Order(2)
    void readFeedback() {
        ResponseEntity<Feedback> response = restTemplate.getForEntity(BASE_URL + "/read/" + 1L, Feedback.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());

        System.out.println("✅ Read Feedback: " + response.getBody());
    }

    @Test
    @Order(3)
    void updateFeedback() {
        // Modify comment
        Feedback updatedFeedback = new Feedback.Builder()
                .copy(feedback)
                .setComment("Updated comment")
                .build();

        ResponseEntity<Feedback> response = restTemplate.postForEntity(BASE_URL + "/update", updatedFeedback, Feedback.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Updated comment", response.getBody().getComment());

        System.out.println("✅ Updated Feedback: " + response.getBody());
        testFeedback = response.getBody(); // save updated
    }

    @Test
    @Order(4)
    void getAll() {
        String url = BASE_URL + "/getAll";
        HttpHeaders headers = new HttpHeaders();
        HttpEntity<String> httpEntity = new HttpEntity<>(null, headers);
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, httpEntity, String.class);
        System.out.println("All Feedback:");
        System.out.println(response.getBody());
    }

    @Test
    @Order(5)
    void deleteAdmin() {

        String url = BASE_URL + "/delete/" + 1L;
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.DELETE, null, String.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
    }
}
