package za.ca.cput.controller;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import za.ca.cput.domain.Shuttle;
import za.ca.cput.domain.ShuttleOperator;
import za.ca.cput.service.shuttleOperatorService.ShuttleOperatorService;
import za.ca.cput.service.shuttleService.IShuttleService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ShuttleControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private IShuttleService shuttleService;
    @Autowired
    private ShuttleOperatorService operatorService;

    private final String BASE_URL = "http://localhost:8080/busBuddy/shuttles";

    private Shuttle shuttle;
    private Shuttle savedShuttle;

    @BeforeEach
    void setup() {
        ShuttleOperator operator = new ShuttleOperator.Builder()
                .setFirstName("Sam")
                .setLastName("Driver")
                .setEmail(System.currentTimeMillis() + "@cput.ac.za")
                .setPassword("pass123")
                .setLicenseNumber("LIC12345")
                .build();
        operator = operatorService.create(operator);  // adjust if your entity uses auto-gen IDs or relationships

        shuttle = new Shuttle.Builder()
                .setCapacity(15)
                .setLicensePlate("CA12345")
                .setOperator(operator)
                .build();
        shuttle = shuttleService.create(shuttle);
    }

    @Test
    @Order(1)
    void createShuttle() {
        String url = BASE_URL + "/create";
        ResponseEntity<Shuttle> response = restTemplate.postForEntity(url, shuttle, Shuttle.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        System.out.println("✅ Created Shuttle: " + response.getBody());

        savedShuttle = response.getBody();
    }

    @Test
    @Order(2)
    void readShuttle() {
        String url = BASE_URL + "/read/" + 1L;

        ResponseEntity<Shuttle> response = restTemplate.getForEntity(url, Shuttle.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());

        System.out.println("✅ Read Shuttle: " + response.getBody());
    }

    @Test
    @Order(3)
    void getAllShuttles() {
        String url = BASE_URL + "/getAll";
        ResponseEntity<Shuttle[]> response = restTemplate.getForEntity(url, Shuttle[].class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().length > 0);

        System.out.println("✅ All Shuttles: ");
        for (Shuttle s : response.getBody()) {
            System.out.println(s);
        }
    }

    @Test
    @Order(4)
    void updateShuttle() {
        assertNotNull(shuttle);
        Shuttle updatedShuttle = new Shuttle.Builder()
                .copy(shuttle)
                .setCapacity(20)
                .setOperator(shuttle.getOperator())
                .build();
        System.out.println("Updating shuttle" + updatedShuttle);
        ResponseEntity<Shuttle> response = restTemplate.postForEntity(BASE_URL + "/update", updatedShuttle, Shuttle.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        System.out.println("✅ Updated Shuttle: " + response.getBody());
    }

    @Test
    @Order(5)
    void deleteShuttle() {
        assertNotNull(shuttle);
        String url = BASE_URL + "/delete/" + 14L;

        ResponseEntity<Void> response = restTemplate.exchange(url, HttpMethod.DELETE, null, Void.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());

        System.out.println("✅ Shuttle deleted successfully");
    }
}
