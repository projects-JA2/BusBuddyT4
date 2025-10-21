package za.ca.cput.service.adminService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import za.ca.cput.domain.Admin;
import za.ca.cput.domain.Student;
import za.ca.cput.repository.AdminRepository;
import za.ca.cput.util.dto.SignupDTO;

import java.util.List;

@Service
public class AdminService implements IAdminService {
    @Autowired
    AdminRepository adminRepository;


    @Override
    public Admin create(Admin admin) {
        return adminRepository.save(admin);

    }

    @Override
    public Admin read(Long aLong) {
        return adminRepository.findById(aLong).orElse(null);

    }

    @Override
    public Admin update(Admin admin) {
        return adminRepository.save(admin);

    }

    @Override
    public boolean delete(Long id) {
        if (adminRepository.existsById(id)) {
            adminRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public List<Admin> getAll() {
        return this.adminRepository.findAll();

    }

    public ResponseEntity<String> signup(SignupDTO dto) {
        // Email validation for Admin role
        if (!dto.getEmail().endsWith("@admin.cput.ac.za")) {
            return ResponseEntity.badRequest().body("Invalid admin email");
        }

        Admin admin = new Admin.Builder()
                .setFirstName(dto.getFirstName())
                .setLastName(dto.getLastName())
                .setEmail(dto.getEmail())
                .setPassword(dto.getPassword())
                .build();

        adminRepository.save(admin);
        return ResponseEntity.ok("Admin registered successfully");
    }
    public boolean validateCredentials(String email, String password) {
        Admin admin = adminRepository.findByEmail(email).orElse(null);
        return admin != null && admin.getPassword().equals(password);
    }

    public Admin findByEmail(String email) {
        return adminRepository.findByEmail(email).orElse(null);
    }}
