package za.ca.cput.service.adminService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import za.ca.cput.domain.Admin;
import za.ca.cput.util.dto.SignupDTO;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AdminServiceIntegrationTest {

    @Autowired
    private AdminService adminService;

    private Admin admin;

    @BeforeEach
    void setUp() {
        String unique = System.currentTimeMillis() + ""; // or UUID.randomUUID()
        admin = new Admin.Builder()
                .setFirstName("John")
                .setLastName("Doe")
                .setEmail("john.doe" + unique + "@admin.cput.ac.za") // unique email
                .setPassword("password123")
                .build();
        adminService.create(admin);
    }


    @Test
    void createAdmin_success() {
        Admin saved = adminService.create(
                new Admin.Builder()
                        .setFirstName("Alice")
                        .setLastName("Smith")
                        .setEmail("alice.smith@admin.cput.ac.za")
                        .setPassword("pass123")
                        .build()
        );

        System.out.println("Created Admin: " + saved);
        assertNotNull(saved.getAdminId());
        assertEquals("Alice", saved.getFirstName());
    }

    @Test
    void readAdmin_success() {
        Admin result = adminService.read(admin.getAdminId());
        System.out.println("Read Admin: " + result);
        assertNotNull(result);
        assertEquals("John", result.getFirstName());
    }

    @Test
    void updateAdmin_success() {
        admin.setFirstName("Johnny");
        Admin updated = adminService.update(admin);
        System.out.println("Updated Admin: " + updated);
        assertEquals("Johnny", updated.getFirstName());
    }

    @Test
    void deleteAdmin_success() {
        boolean deleted = adminService.delete(admin.getAdminId());
        System.out.println("Deleted Admin ID " + admin.getAdminId() + ": " + deleted);
        assertTrue(deleted);
        assertNull(adminService.read(admin.getAdminId()));
    }

    @Test
    void getAllAdmins_success() {
        List<Admin> admins = adminService.getAll();
        System.out.println("All Admins: " + admins);
        assertFalse(admins.isEmpty());
        assertTrue(admins.size() >= 1);
    }

    @Test
    void signup_validAdmin_success() {
        SignupDTO dto = new SignupDTO();
        dto.setFirstName("Jane");
        dto.setLastName("Doe");
        dto.setEmail("jane.doe@admin.cput.ac.za");
        dto.setPassword("secure123");

        ResponseEntity<String> response = adminService.signup(dto);
        System.out.println("Signup Response: " + response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Admin registered successfully", response.getBody());
    }

    @Test
    void signup_invalidEmail_returnsBadRequest() {
        SignupDTO dto = new SignupDTO();
        dto.setFirstName("Jane");
        dto.setLastName("Doe");
        dto.setEmail("jane.doe@gmail.com"); // invalid
        dto.setPassword("secure123");

        ResponseEntity<String> response = adminService.signup(dto);
        System.out.println("Signup Invalid Email Response: " + response);
        assertEquals(400, response.getStatusCodeValue());
        assertEquals("Invalid admin email", response.getBody());
    }

    @Test
    void validateCredentials_success() {
        boolean valid = adminService.validateCredentials("john.doe@admin.cput.ac.za", "password123");
        System.out.println("Validate Credentials (correct password): " + valid);
        assertTrue(valid);
    }

    @Test
    void validateCredentials_invalidPassword() {
        boolean valid = adminService.validateCredentials("john.doe@admin.cput.ac.za", "wrongpass");
        System.out.println("Validate Credentials (wrong password): " + valid);
        assertFalse(valid);
    }

    @Test
    void validateCredentials_userNotFound() {
        boolean valid = adminService.validateCredentials("nonexistent@admin.cput.ac.za", "password");
        System.out.println("Validate Credentials (user not found): " + valid);
        assertFalse(valid);
    }
}
