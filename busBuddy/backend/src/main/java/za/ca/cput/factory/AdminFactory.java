package za.ca.cput.factory;

import za.ca.cput.domain.Admin;
import za.ca.cput.domain.Schedule;

public class AdminFactory {

    public static Admin createAdmin(String firstName, String lastName, String email, String password, Schedule managedSchedule) {
        return new Admin.Builder()
                .setFirstName(firstName)
                .setLastName(lastName)
                .setEmail(email)
                .setPassword(password)
                .setManagedSchedule(managedSchedule)
                .build();
    }
}
