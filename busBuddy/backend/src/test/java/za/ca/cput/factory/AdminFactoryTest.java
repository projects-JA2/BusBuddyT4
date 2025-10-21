package za.ca.cput.factory;

import org.junit.jupiter.api.Test;
import za.ca.cput.domain.Admin;
import za.ca.cput.domain.Schedule;

import static org.junit.jupiter.api.Assertions.*;

class AdminFactoryTest {

    @Test
    void createAdmin() {
        // Sample data
        String firstName = "John";
        String lastName = "Doe";
        String email = "john.doe@example.com";
        String password = "securePassword123";
        Schedule schedule = new Schedule.Builder().build(); // assuming default constructor

        // Create Admin using factory
        Admin admin = AdminFactory.createAdmin(firstName, lastName, email, password, schedule);

        // Assertions
        assertNotNull(admin);
        assertEquals(firstName, admin.getFirstName());
        assertEquals(lastName, admin.getLastName());
        assertEquals(email, admin.getEmail());
        assertEquals(password, admin.getPassword());
        assertEquals(schedule, admin.getManagedSchedule());
    }
}
