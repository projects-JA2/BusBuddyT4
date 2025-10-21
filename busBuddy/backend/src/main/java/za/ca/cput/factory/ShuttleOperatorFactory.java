package za.ca.cput.factory;

import za.ca.cput.domain.ShuttleOperator;

public class ShuttleOperatorFactory {

    public static ShuttleOperator createShuttleOperator(String firstName, String lastName, String email,
                                                        String password, String licenseNumber, Shuttle assignedShuttle) {
        // Basic validation
        if (firstName == null || firstName.isEmpty() || lastName == null || lastName.isEmpty() ||
                email == null || email.isEmpty() || password == null || password.isEmpty() ||
                licenseNumber == null || licenseNumber.isEmpty() || assignedShuttle == null) {
            return null;
        }

        return new ShuttleOperator.Builder()
                .setFirstName(firstName)
                .setLastName(lastName)
                .setEmail(email)
                .setPassword(password)
                .setLicenseNumber(licenseNumber)
                .setAssignedShuttle(assignedShuttle)
                .build();
    }
}
