package za.ca.cput.factory;

import org.junit.jupiter.api.Test;
import za.ca.cput.domain.Notifications;
import za.ca.cput.domain.Student;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class StudentFactoryTest {

    @Test
    void createStudent_success() {
        Notifications notifications = new Notifications.Builder()
                .setTitle("Welcome")
                .setMessage("Welcome to the system!")
                .setSentTime(LocalDateTime.now())
                .setRead(false)
                .setRecipientId(1L)
                .setRecipientRole("STUDENT")
                .build();

        Student student = StudentFactory.createStudent(
                "Alice", "Smith", "alice.smith@example.com",
                "password123", notifications
        );

        assertNotNull(student);
        assertEquals("Alice", student.getFirstName());
        assertEquals("Smith", student.getLastName());
        assertEquals("alice.smith@example.com", student.getEmail());
        assertEquals("password123", student.getPassword());
    }

    @Test
    void createStudent_nullInputs_returnsNull() {
        Student student = StudentFactory.createStudent(null, null, null, null, null);
        assertNull(student);
    }
}
