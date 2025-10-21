package za.ca.cput.factory;

import org.junit.jupiter.api.Test;
import za.ca.cput.domain.Shuttle;
import za.ca.cput.domain.ShuttleOperator;

import static org.junit.jupiter.api.Assertions.*;

class ShuttleOperatorFactoryTest {

    @Test
    void createShuttleOperator_success() {
        Shuttle shuttle = new Shuttle.Builder().setCapacity(20).setLicensePlate("CA12345").build();

        ShuttleOperator operator = ShuttleOperatorFactory.createShuttleOperator(
                "John", "Doe", "john.doe@example.com",
                "password123", "LIC12345", shuttle
        );

        assertNotNull(operator);
        assertEquals("John", operator.getFirstName());
        assertEquals("Doe", operator.getLastName());
        assertEquals("john.doe@example.com", operator.getEmail());
        assertEquals("password123", operator.getPassword());
        assertEquals("LIC12345", operator.getLicenseNumber());
        assertEquals(shuttle, operator.getAssignedShuttle());
    }

    @Test
    void createShuttleOperator_nullInputs_returnsNull() {
        ShuttleOperator operator = ShuttleOperatorFactory.createShuttleOperator(
                null, null, null, null, null, null
        );
        assertNull(operator);
    }
}
