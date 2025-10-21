package za.ca.cput.controller;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import za.ca.cput.util.dto.LoginDTO;
import za.ca.cput.util.dto.SignupDTO;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class AuthControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    private final String BASE_URL = "http://localhost:8080/busBuddy/auth";

    private static final String TEST_PASSWORD = "password123";

    // store the generated email to reuse in login test
    private static String registeredEmail;

    @Test
    @Order(1)
    void signupStudent() {
        registeredEmail = "john" + System.currentTimeMillis() + "@mycput.ac.za";

        SignupDTO signupDTO = new SignupDTO();
        signupDTO.setEmail(registeredEmail);
        signupDTO.setPassword(TEST_PASSWORD);
        signupDTO.setRole("student");
        signupDTO.setFirstName("John");
        signupDTO.setLastName("Doe");

        ResponseEntity<String> response = restTemplate.postForEntity(BASE_URL + "/signup", signupDTO, String.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().contains("success") || response.getBody().contains("created"));

        System.out.println("✅ Signup Response: " + response.getBody());
    }

    @Test
    @Order(2)
    void loginStudent() {
        LoginDTO loginDTO = new LoginDTO();
        loginDTO.setEmail(registeredEmail);  // use the email from signup
        loginDTO.setPassword(TEST_PASSWORD);
        loginDTO.setRole("student");

        ResponseEntity<Map> response = restTemplate.postForEntity(BASE_URL + "/login", loginDTO, Map.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue((Boolean) response.getBody().get("success"));
        assertEquals("student", response.getBody().get("role"));

        System.out.println("✅ Login Response: " + response.getBody());
    }

    @Test
    @Order(3)
    void loginWithWrongPassword() {
        LoginDTO loginDTO = new LoginDTO();
        loginDTO.setEmail(registeredEmail);  // use same registered email
        loginDTO.setPassword("wrongpass");
        loginDTO.setRole("student");

        ResponseEntity<Map> response = restTemplate.postForEntity(BASE_URL + "/login", loginDTO, Map.class);

        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
        assertFalse((Boolean) response.getBody().get("success"));

        System.out.println("✅ Wrong Password Response: " + response.getBody());
    }
}
