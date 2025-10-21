package za.ca.cput.service.studentService;

import za.ca.cput.domain.Student;
import za.ca.cput.service.IService;

import java.util.List;

public interface IStudentService extends IService<Student, Long> {
    List<Student> getAll();
}
