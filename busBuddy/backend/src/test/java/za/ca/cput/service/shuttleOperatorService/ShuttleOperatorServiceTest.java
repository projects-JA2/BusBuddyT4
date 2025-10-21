package za.ca.cput.service.shuttleOperatorService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import za.ca.cput.domain.Shuttle;
import za.ca.cput.domain.ShuttleOperator;
import za.ca.cput.service.shuttleOperatorService.ShuttleOperatorService;
import za.ca.cput.service.shuttleService.ShuttleService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ShuttleOperatorServiceTest {

    @Autowired
    private ShuttleOperatorService operatorService;

    @Autowired
    private ShuttleService shuttleService;

    private ShuttleOperator operator;
    private Shuttle shuttle;

    @BeforeEach
    void setUp() {
        // Create a shuttle
        shuttle = new Shuttle.Builder()
                .setCapacity(20)
                .setLicensePlate("OPS123")
                .build();
        shuttleService.create(shuttle);

        // Create an operator
        operator = new ShuttleOperator.Builder()
                .setFirstName("Tom")
                .setLastName("Driver")
                .setEmail(System.currentTimeMillis() + "@cput.ac.za")
                .setPassword("pass123")
                .setLicenseNumber("LIC54321")
                .setAssignedShuttle(shuttle)
                .build();
        operatorService.create(operator);
    }


    @Test
    void createOperator_success() {
        ShuttleOperator newOperator = new ShuttleOperator.Builder()
                .setFirstName("Alice")
                .setLastName("Walker")
                .setEmail(System.currentTimeMillis() + "@cput.ac.za")
                .setPassword("pass456")
                .setLicenseNumber("LIC67890")
                .setAssignedShuttle(shuttle)
                .build();
        ShuttleOperator saved = operatorService.create(newOperator);
        System.out.println("Created Operator: " + saved);

        assertNotNull(saved.getOperatorId());
        assertEquals("Alice", saved.getFirstName());
        assertEquals(shuttle.getShuttleId(), saved.getAssignedShuttle().getShuttleId());
    }

    @Test
    void readOperator_success() {
        ShuttleOperator result = operatorService.read(operator.getOperatorId());
        System.out.println("Read Operator: " + result);
        assertNotNull(result);
        assertEquals("Tom", result.getFirstName());
    }

    @Test
    void updateOperator_success() {
        // Update a field
        ShuttleOperator updatedData = new ShuttleOperator.Builder()
                .copy(operator)
                .setFirstName("Thomas")
                .build();

        ShuttleOperator updated = operatorService.update(updatedData);

        System.out.println("Updated Operator: " + updated);
        assertEquals("Thomas", updated.getFirstName());
    }


    @Test
    void deleteOperator_success() {
        boolean deleted = operatorService.delete(operator.getOperatorId());
        System.out.println("Deleted Operator ID " + operator.getOperatorId() + ": " + deleted);
        assertTrue(deleted);
        assertNull(operatorService.read(operator.getOperatorId()));
    }

    @Test
    void getAllOperators_success() {
        List<ShuttleOperator> operators = operatorService.getAll();
        System.out.println("All Operators: " + operators);
        assertFalse(operators.isEmpty());
        assertTrue(operators.size() >= 1);
    }
}
