package za.ca.cput.service.feedbackService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import za.ca.cput.domain.Booking;
import za.ca.cput.domain.Feedback;
import za.ca.cput.domain.Shuttle;
import za.ca.cput.domain.Student;
import za.ca.cput.service.bookingService.BookingService;
import za.ca.cput.service.shuttleService.ShuttleService;
import za.ca.cput.service.studentService.StudentService;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class FeedbackServiceTest {

    @Autowired
    private FeedbackService feedbackService;
    @Autowired
    private ShuttleService shuttleService;
    @Autowired
    private StudentService studentService;
    @Autowired
    private BookingService  bookingService;

    private Feedback feedback;
    private Shuttle shuttle;
    private Student student;
    private Booking booking;

    @BeforeEach
    void setUp() {
        // 1️⃣ Create and save Shuttle
        shuttle = new Shuttle.Builder()
                .setCapacity(20)
                .setLicensePlate("TEST123")
                .build();
        shuttle = shuttleService.create(shuttle);

        // 2️⃣ Create and save Student
        student = new Student.Builder()
                .setFirstName("John")
                .setLastName("Doe")
                .setEmail("john.doe+" + System.nanoTime() + "@example.com")
                .build();
        student = studentService.create(student);


        // 3️⃣ Create and save Booking
        booking = new Booking.Builder()
                .setShuttle(shuttle)
                .setBookingTime(LocalDateTime.now())
                .build();
        booking = bookingService.create(booking);

        // 4️⃣ Now create Feedback with all required fields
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
    void createFeedback_success() {
        Feedback newFeedback = new Feedback.Builder()
                .setComment("Average service")
                .setRating(3)
                .setShuttle(shuttle)
                .setBooking(booking)
                .setStudent(student)
                .build();

        Feedback saved = feedbackService.create(newFeedback);
        System.out.println("Created Feedback: " + saved);

        assertNotNull(saved.getFeedbackId());
        assertEquals("Average service", saved.getComment());
        assertEquals(shuttle.getLicensePlate(), saved.getShuttle().getLicensePlate());
    }

    @Test
    void readFeedback_success() {
        Feedback result = feedbackService.read(feedback.getFeedbackId());
        System.out.println("Read Feedback: " + result);
        assertNotNull(result);
        assertEquals("Good service", result.getComment());
    }

    @Test
    void updateFeedback_success() {
        Feedback updatedData = new Feedback.Builder()
                .copy(feedback)
                .setComment("Excellent service")
                .setRating(5)
                .build();

        Feedback updated = feedbackService.update(updatedData);
        System.out.println("Updated Feedback: " + updated);
        assertEquals("Excellent service", updated.getComment());
        assertEquals(5, updated.getRating());
    }

    @Test
    void deleteFeedback_success() {
        boolean deleted = feedbackService.delete(feedback.getFeedbackId());
        System.out.println("Deleted Feedback ID " + feedback.getFeedbackId() + ": " + deleted);
        assertTrue(deleted);
        assertNull(feedbackService.read(feedback.getFeedbackId()));
    }

    @Test
    void getAllFeedback_success() {
        List<Feedback> allFeedback = feedbackService.getAll();
        System.out.println("All Feedback: " + allFeedback);
        assertFalse(allFeedback.isEmpty());
    }

    @Test
    void findByShuttleId_success() {
        List<Feedback> shuttleFeedback = feedbackService.findByShuttleId(shuttle);
        System.out.println("Feedback for Shuttle: " + shuttleFeedback);
        assertFalse(shuttleFeedback.isEmpty());
        assertEquals(shuttle.getLicensePlate(), shuttleFeedback.get(0).getShuttle().getLicensePlate());
    }
}
