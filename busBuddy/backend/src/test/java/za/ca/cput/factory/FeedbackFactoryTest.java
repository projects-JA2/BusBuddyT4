package za.ca.cput.factory;

import org.junit.jupiter.api.Test;
import za.ca.cput.domain.Feedback;
import za.ca.cput.domain.Booking;
import za.ca.cput.domain.Shuttle;
import za.ca.cput.domain.Student;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class FeedbackFactoryTest {

    @Test
    void createFeedback() {
        String comment = "Great shuttle service!";
        int rating = 5;
        LocalDateTime feedbackTime = LocalDateTime.of(2025, 10, 8, 15, 0);

        Student student = new Student.Builder().build();
        Shuttle shuttle = new Shuttle.Builder().build();
        Booking booking = new Booking.Builder()
                .setBookingTime(LocalDateTime.of(2025, 10, 8, 14, 0))
                .build();

        Feedback feedback = FeedbackFactory.createFeedback(comment, rating, feedbackTime, student, shuttle, booking);

        assertNotNull(feedback);
        assertEquals(comment, feedback.getComment());
        assertEquals(rating, feedback.getRating());
        assertEquals(feedbackTime, feedback.getFeedbackTime());
        assertEquals(student, feedback.getStudent());
        assertEquals(shuttle, feedback.getShuttle());
        assertEquals(booking, feedback.getBooking());
    }
}
