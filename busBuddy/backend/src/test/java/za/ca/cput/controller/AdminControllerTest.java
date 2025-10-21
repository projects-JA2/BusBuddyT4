package za.ca.cput.controller;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import za.ca.cput.domain.Admin;
import za.ca.cput.util.dto.SignupDTO;
import za.ca.cput.service.adminService.AdminService;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class AdminControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private AdminService adminService;

    private final String BASE_URL = "http://localhost:8080/busBuddy/admin";

    private static SignupDTO signupDTO;
    private static Admin savedAdmin;

    @BeforeAll
    static void setup() {
        signupDTO = new SignupDTO();
        signupDTO.setFirstName("Alice");
        signupDTO.setLastName("Johnson");
        signupDTO.setEmail("jane.doe@admin.cput.ac.za");
        signupDTO.setPassword("Password123!");
    }

    @Test
    @Order(1)
    void signup() {
        String url = BASE_URL + "/signup";
        ResponseEntity<String> response = restTemplate.postForEntity(url, signupDTO, String.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().contains("success") || response.getBody().contains("registered"));
        System.out.println("✅ Signup Response: " + response.getBody());

        // confirm it saved
        List<Admin> admins = adminService.getAll();
        assertFalse(admins.isEmpty());
        savedAdmin = admins.get(0);
        System.out.println("✅ Saved Admin: " + savedAdmin);
    }

    @Test
    @Order(2)
    void getAll() {
        String url = BASE_URL + "/getAll";
        HttpHeaders headers = new HttpHeaders();
        HttpEntity<String> httpEntity = new HttpEntity<>(null, headers);
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, httpEntity, String.class);
        System.out.println("All Admins:");
        System.out.println(response.getBody());
    }

    @Test
    @Order(3)
    void getAdminById() {
        String url = BASE_URL + "/read/" + 3L;
        ResponseEntity<Admin> response = restTemplate.getForEntity(url, Admin.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        System.out.println("✅ Read Admin: " + response.getBody());
    }

    @Test
    @Order(4)
    void updateAdmin() {
        // Step 1: Create a new admin to update
        SignupDTO dto = new SignupDTO();
        dto.setFirstName("Update");
        dto.setLastName("Test");
        dto.setEmail("update.test@admin.cput.ac.za");
        dto.setPassword("InitialPass123!");

        ResponseEntity<String> signupResponse = restTemplate.postForEntity(BASE_URL + "/signup", dto, String.class);
        assertEquals(HttpStatus.OK, signupResponse.getStatusCode());

        // Fetch the admin to get its ID
        List<Admin> admins = adminService.getAll();
        Admin adminToUpdate = admins.stream()
                .filter(a -> a.getEmail().equals(dto.getEmail()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        // Step 2: Update the password
        Admin updatedAdmin = new Admin.Builder()
                .copy(adminToUpdate)
                .setPassword("UpdatedPass123!")
                .build();

        ResponseEntity<Admin> response = restTemplate.postForEntity(BASE_URL + "/update", updatedAdmin, Admin.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("UpdatedPass123!", response.getBody().getPassword());

        System.out.println("✅ Updated Admin: " + response.getBody());
    }


    @Test
    @Order(5)
    void deleteAdmin() {

        String url = BASE_URL + "/delete/" + 2L;
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.DELETE, null, String.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
    }
}
