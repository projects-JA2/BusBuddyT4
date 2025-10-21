package za.ca.cput.factory;

import za.ca.cput.domain.Notifications;
import za.ca.cput.domain.Student;

public class StudentFactory {

    public static Student createStudent(String firstName, String lastName, String email, String password, Notifications notifications) {
        // Basic validation
        if (firstName == null || firstName.isEmpty() ||
                lastName == null || lastName.isEmpty() ||
                email == null || email.isEmpty() ||
                password == null || password.isEmpty()) {
            return null;
        }

        return new Student.Builder()
                .setFirstName(firstName)
                .setLastName(lastName)
                .setEmail(email)
                .setPassword(password)
                .setNotifications(notifications)
                .build();
    }
}
