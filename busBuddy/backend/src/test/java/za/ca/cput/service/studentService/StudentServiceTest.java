package za.ca.cput.service.studentService;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import za.ca.cput.domain.Student;
import za.ca.cput.repository.StudentRepository;
import za.ca.cput.util.dto.SignupDTO;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class StudentServiceTest {

    @Autowired
    private StudentService studentService;

    @Autowired
    private StudentRepository studentRepository;

    private Student student;

    @BeforeEach
    void setUp() {
        student = new Student.Builder()
                .setFirstName("John")
                .setLastName("Doe")
                .setEmail(System.currentTimeMillis() + "@cput.ac.za")
                .setPassword("12345")
                .build();
    }

    @Test
    @Order(1)
    void createStudent_success() {
        Student saved = studentService.create(student);

        System.out.println("\n Created Student: " + saved);

        assertNotNull(saved.getStudentId());
        assertEquals("John", saved.getFirstName());
    }

    @Test
    @Order(2)
    void readStudent_success() {
        Student saved = studentService.create(student);

        Student found = studentService.read(saved.getStudentId());

        System.out.println("\n Found Student: " + found);

        assertNotNull(found);
        assertEquals("Doe", found.getLastName());
    }

    @Test
    @Order(3)
    void updateStudent_success() {
        Student saved = studentService.create(student);

        Student updated = new Student.Builder()
                .copy(saved)
                .setLastName("Smith")
                .build();

        Student result = studentService.update(updated);

        System.out.println("\n Updated Student: " + result);

        assertEquals("Smith", result.getLastName());
    }

    @Test
    @Order(4)
    void getAllStudents_success() {
        studentService.create(student);
        List<Student> students = studentService.getAll();

        System.out.println("\n All Students in DB:");
        students.forEach(System.out::println);

        assertFalse(students.isEmpty());
    }

    @Test
    @Order(5)
    void deleteStudent_success() {
        Student saved = studentService.create(student);

        boolean deleted = studentService.delete(saved.getStudentId());

        System.out.println("\n Deleted Student ID: " + saved.getStudentId());
        System.out.println("Remaining Students: " + studentService.getAll());

        assertTrue(deleted);
        assertNull(studentService.read(saved.getStudentId()));
    }

    @Test
    @Order(6)
    void signup_success() {
        SignupDTO dto = new SignupDTO();
        dto.setFirstName("Jane");
        dto.setLastName("Smith");
        dto.setEmail(System.currentTimeMillis() + "@mycput.ac.za");
        dto.setPassword("abc123");

        ResponseEntity<String> response = studentService.signup(dto);

        System.out.println("\n Signup Response: " + response.getBody());
        System.out.println("Students after signup: " + studentRepository.findAll());

        assertEquals(200, response.getStatusCode().value());
        assertEquals("Student registered successfully", response.getBody());
    }

    @Test
    @Order(7)
    void signup_invalidEmail_fails() {
        SignupDTO dto = new SignupDTO();
        dto.setFirstName("Invalid");
        dto.setEmail("invalid@gmail.com");
        dto.setPassword("111");

        ResponseEntity<String> response = studentService.signup(dto);

        System.out.println("\n Signup Failed (Invalid Email): " + response.getBody());

        assertEquals(400, response.getStatusCode().value());
        assertEquals("Invalid student email", response.getBody());
    }

    @Test
    @Order(8)
    void validateCredentials_success() {
        Student saved = studentService.create(student);

        boolean valid = studentService.validateCredentials("john@mycput.ac.za", "12345");

        System.out.println("\n Credentials Valid: " + valid);

        assertTrue(valid);
    }

    @Test
    @Order(9)
    void validateCredentials_fail() {
        Student saved = studentService.create(student);

        boolean valid = studentService.validateCredentials("john@mycput.ac.za", "wrong");

        System.out.println("\n Credentials Valid: " + valid);

        assertFalse(valid);
    }
}
