package za.ca.cput.controller;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import za.ca.cput.domain.ShuttleOperator;
import za.ca.cput.service.shuttleOperatorService.ShuttleOperatorService;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ShuttleOperatorControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ShuttleOperatorService operatorService;

    private final String BASE_URL = "http://localhost:8080/busBuddy/shuttle_operator";

    private ShuttleOperator operator;
    private ShuttleOperator savedOperator;

    @BeforeEach
    void setup() {
        operator = new ShuttleOperator.Builder()
                .setFirstName("John")
                .setLastName("Doe")
                .setEmail(System.currentTimeMillis() + "@cput.ac.za") // unique email each time
                .setPassword("pass123")
                .setLicenseNumber("LIC12345")
                .build();
        operator = operatorService.create(operator);
    }

    @Test
    @Order(1)
    void createOperator() {
        String url = BASE_URL + "/create";
        ResponseEntity<ShuttleOperator> response = restTemplate.postForEntity(url, operator, ShuttleOperator.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());

        savedOperator = response.getBody();
        System.out.println("✅ Created Operator: " + response.getBody());
    }

    @Test
    @Order(2)
    void readOperator() {
        String url = BASE_URL + "/read/" + operator.getOperatorId();
        ResponseEntity<ShuttleOperator> response = restTemplate.getForEntity(url, ShuttleOperator.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());

        System.out.println("✅ Read Operator: " + response.getBody());
    }

    @Test
    @Order(3)
    void getAllOperators() {
        String url = BASE_URL + "/getall";
        ResponseEntity<ShuttleOperator[]> response = restTemplate.getForEntity(url, ShuttleOperator[].class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().length > 0);

        System.out.println("✅ All Operators:");
        for (ShuttleOperator op : response.getBody()) {
            System.out.println(op);
        }
    }

    @Test
    @Order(4)
    void updateOperator() {
        assertNotNull(operator);

        ShuttleOperator updated = new ShuttleOperator.Builder()
                .copy(operator)
                .setLicenseNumber("LIC-99999")
                .build();

        System.out.println("Updating operator " + updated);

        ResponseEntity<ShuttleOperator> response =
                restTemplate.exchange(BASE_URL + "/update", HttpMethod.PUT,
                        new HttpEntity<>(updated), ShuttleOperator.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        System.out.println("✅ Updated Operator: " + response.getBody());
    }

    @Test
    @Order(5)
    void deleteOperator() {
        assertNotNull(operator);
        String url = BASE_URL + "/delete/" + operator.getOperatorId();

        ResponseEntity<String> response =
                restTemplate.exchange(url, HttpMethod.DELETE, null, String.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        System.out.println("✅ Operator deleted successfully");
    }
}
