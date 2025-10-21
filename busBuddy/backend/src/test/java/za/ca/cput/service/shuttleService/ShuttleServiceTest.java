package za.ca.cput.service.shuttleService;

import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import za.ca.cput.domain.Shuttle;
import za.ca.cput.domain.ShuttleOperator;
import za.ca.cput.service.shuttleOperatorService.ShuttleOperatorService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ShuttleServiceTest {

    @Autowired
    private ShuttleService shuttleService;

    @Autowired
    private ShuttleOperatorService operatorService;

    private Shuttle shuttle;
    private ShuttleOperator operator;
//
//    @BeforeEach
//    void setUp() {
//        // Create operator first
//        operator = new ShuttleOperator.Builder()
//                .setFirstName("Sam")
//                .setLastName("Driver")
//                .setEmail(System.currentTimeMillis() + "@cput.ac.za")
//                .setPassword("pass123")
//                .setLicenseNumber("LIC12345")
//                .build();
//        operatorService.create(operator);
//
//        // Create shuttle
//        shuttle = new Shuttle.Builder()
//                .setCapacity(20)
//                .setLicensePlate("ABC123")
//                .setOperator(operator)
//                .build();
//        shuttleService.create(shuttle);
//    }
@BeforeEach
void setUp() {
    // Persist operator first
    operator = new ShuttleOperator.Builder()
            .setFirstName("Sam")
            .setLastName("Driver")
            .setEmail(System.currentTimeMillis() + "@cput.ac.za")
            .setPassword("pass123")
            .setLicenseNumber("LIC12345")
            .build();
    operator = operatorService.create(operator); // save operator first

    // Persist shuttle next
    shuttle = new Shuttle.Builder()
            .setCapacity(20)
            .setLicensePlate("ABC123")
            .setOperator(operator) // assign managed operator
            .build();
    shuttle = shuttleService.create(shuttle); // save shuttle

    // Link back to operator
    operator.setAssignedShuttle(shuttle);
    operatorService.update(operator); // update operator with shuttle
}


    @Test
    void createShuttle_success() {

        ShuttleOperator operator = new ShuttleOperator.Builder()
                .setFirstName("Sam")
                .setLastName("Driver")
                .setEmail(System.currentTimeMillis() + "@cput.ac.za")
                .setPassword("pass123")
                .setLicenseNumber("LIC12345")
                .build();
        operator = operatorService.create(operator);

        Shuttle newShuttle = new Shuttle.Builder()
                .setCapacity(15)
                .setLicensePlate("XYZ789")
                .setOperator(operator)
                .build();
        Shuttle saved = shuttleService.create(newShuttle);
        System.out.println("Created Shuttle: " + saved);

        assertNotNull(saved.getShuttleId());
        assertEquals("XYZ789", saved.getLicensePlate());
        assertEquals(operator.getOperatorId(), saved.getOperator().getOperatorId());
    }

    @Test
    void readShuttle_success() {
        Shuttle result = shuttleService.read(shuttle.getShuttleId());
        System.out.println("Read Shuttle: " + result);
        assertNotNull(result);
        assertEquals("ABC123", result.getLicensePlate());
    }

    @Test
    void updateShuttle_success() {
        Shuttle result = shuttleService.read(15L);
        shuttle = new Shuttle.Builder()
                .copy(result)
                .setLicensePlate("XYZ123")
                .setCapacity(60)
                .build();
        Shuttle updated = shuttleService.update(shuttle);
        System.out.println("Updated Shuttle: " + updated);
        assertEquals(60, updated.getCapacity());
    }

    @Test
    @Transactional
    void deleteShuttle_success() {
        Long idToDelete = 14L;
        System.out.println(shuttleService.read(idToDelete));

        boolean deleted = shuttleService.delete(idToDelete);
        assertTrue(deleted);

        // Read with a new transaction / new EntityManager
        Shuttle deletedShuttle = shuttleService.read(idToDelete);
        assertNull(deletedShuttle);
    }

    @Test
    void getAllShuttles_success() {
        List<Shuttle> shuttles = shuttleService.getAll();
        System.out.println("All Shuttles: " + shuttles);
        assertFalse(shuttles.isEmpty());
        assertTrue(shuttles.size() >= 1);
    }
}
