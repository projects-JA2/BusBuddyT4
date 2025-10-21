package za.ca.cput.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import za.ca.cput.domain.Student;
import za.ca.cput.service.studentService.StudentService;
import za.ca.cput.util.dto.SignupDTO;

import java.util.List;

@RestController
@RequestMapping("/student")
@CrossOrigin(origins = "http://localhost:5173")
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping("/create")
    public Student create(@RequestBody Student student) {
        return service.create(student);
    }

    @GetMapping("/read/{id}")
    public Student read(@PathVariable Long id) {
        return service.read(id);
    }

    @PostMapping("/update")
    public Student update(@RequestBody Student student) {
        return service.update(student);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        boolean deleted = service.delete(id);
        if (deleted) {
            return ResponseEntity.ok("Deleted successfully");
        }
        return ResponseEntity.badRequest().body("Student not found");
    }

    @GetMapping("/getAll")
    public List<Student> getAll() {
        return service.getAll();
    }

    // Signup and login endpoints
    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody SignupDTO dto) {
        return service.signup(dto);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestParam String email, @RequestParam String password) {
        boolean valid = service.validateCredentials(email, password);
        if (valid) {
            return ResponseEntity.ok("Login successful");
        }
        return ResponseEntity.badRequest().body("Invalid email or password");
    }
    @GetMapping("/findByEmail")
    public ResponseEntity<Student> findByEmail(@RequestParam String email) {
        Student student = service.findByEmail(email);
        if (student != null) {
            return ResponseEntity.ok(student);
        }
        return ResponseEntity.notFound().build();
    }

}

