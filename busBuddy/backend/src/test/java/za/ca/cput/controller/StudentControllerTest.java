package za.ca.cput.controller;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import za.ca.cput.domain.Student;
import za.ca.cput.service.studentService.StudentService;
import za.ca.cput.util.dto.SignupDTO;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class StudentControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private StudentService studentService;

    private final String BASE_URL = "http://localhost:8080/busBuddy/student";

    private Student student;
    private Student savedStudent;

    @BeforeEach
    void setup() {
        student = new Student.Builder()
                .setFirstName("John")
                .setLastName("Doe")
                .setEmail(System.currentTimeMillis() + "@mycput.ac.za")
                .setPassword("pass123")
                .build();
        savedStudent = studentService.create(student);
    }

    @Test
    @Order(1)
    void createStudent() {
        String url = BASE_URL + "/create";
        Student student = new Student.Builder().copy(savedStudent)
                .setEmail(System.currentTimeMillis() + "mycput.ac.za")
                .build();
        ResponseEntity<Student> response = restTemplate.postForEntity(url, student, Student.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        System.out.println("✅ Created Student: " + response.getBody());

        savedStudent = response.getBody();
    }

    @Test
    @Order(2)
    void readStudent() {
        String url = BASE_URL + "/read/" + savedStudent.getStudentId();
        ResponseEntity<Student> response = restTemplate.getForEntity(url, Student.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        System.out.println("✅ Read Student: " + response.getBody());
    }

    @Test
    @Order(3)
    void getAllStudents() {
        String url = BASE_URL + "/getAll";
        ResponseEntity<Student[]> response = restTemplate.getForEntity(url, Student[].class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().length > 0);
        System.out.println("✅ All Students:");
        for (Student s : response.getBody()) {
            System.out.println(s);
        }
    }

    @Test
    @Order(4)
    void updateStudent() {
        Student updatedStudent = new Student.Builder()
                .copy(savedStudent)
                .setFirstName("Jane")
                .setEmail(System.currentTimeMillis() + "@mycput.ac.za")
                .build();
        ResponseEntity<Student> response = restTemplate.exchange(BASE_URL + "/update", HttpMethod.POST,
                new HttpEntity<>(updatedStudent), Student.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        System.out.println("✅ Updated Student: " + response.getBody());
    }

    @Test
    @Order(5)
    void deleteStudent() {
        String url = BASE_URL + "/delete/" + savedStudent.getStudentId();
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.DELETE, null, String.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        System.out.println("✅ Student deleted successfully");
    }

    @Test
    @Order(6)
    void signupStudent() {
        SignupDTO dto = new SignupDTO();
        dto.setFirstName("Alice");
        dto.setLastName("Smith");
        dto.setEmail(System.currentTimeMillis() + "@mycput.ac.za");
        dto.setPassword("mypassword");

        String url = BASE_URL + "/signup";
        ResponseEntity<String> response = restTemplate.postForEntity(url, dto, String.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        System.out.println("✅ Signup response: " + response.getBody());
    }

    @Test
    @Order(7)
    void loginStudent() {
        String url = BASE_URL + "/login?email=" + student.getEmail() + "&password=" + student.getPassword();
        ResponseEntity<String> response = restTemplate.postForEntity(url, null, String.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        System.out.println("✅ Login response: " + response.getBody());
    }

    @Test
    @Order(8)
    void findStudentByEmail() {
        String url = BASE_URL + "/findByEmail?email=" + savedStudent.getEmail();
        ResponseEntity<Student> response = restTemplate.getForEntity(url, Student.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(savedStudent.getEmail(), response.getBody().getEmail());

        System.out.println("✅ Found Student by Email: " + response.getBody());
    }

}
