package za.ca.cput.factory;

import org.junit.jupiter.api.Test;
import za.ca.cput.domain.Shuttle;
import za.ca.cput.domain.ShuttleOperator;

import static org.junit.jupiter.api.Assertions.*;

class ShuttleFactoryTest {

    @Test
    void createShuttle_success() {
        // Sample data
        int capacity = 15;
        String licensePlate = "CA12345";
        ShuttleOperator operator = new ShuttleOperator.Builder().build(); // assuming default constructor

        // Create Shuttle using factory
        Shuttle shuttle = ShuttleFactory.createShuttle(capacity, licensePlate, operator);

        // Assertions
        assertNotNull(shuttle);
        assertEquals(capacity, shuttle.getCapacity());
        assertEquals(licensePlate, shuttle.getLicensePlate());
        assertEquals(operator, shuttle.getOperator());
    }

    @Test
    void createShuttle_invalidCapacity_returnsNull() {
        ShuttleOperator operator = new ShuttleOperator.Builder().build();
        Shuttle shuttle = ShuttleFactory.createShuttle(0, "CA12345", operator);
        assertNull(shuttle);
    }

    @Test
    void createShuttle_nullLicensePlate_returnsNull() {
        ShuttleOperator operator = new ShuttleOperator.Builder().build();
        Shuttle shuttle = ShuttleFactory.createShuttle(10, null, operator);
        assertNull(shuttle);
    }

    @Test
    void createShuttle_nullOperator_returnsNull() {
        Shuttle shuttle = ShuttleFactory.createShuttle(10, "CA12345", null);
        assertNull(shuttle);
    }
}
