package student_management.stdb.service;
import org.apache.catalina.User;
import student_management.stdb.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import student_management.stdb.repository.StudentRepository;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository repository;

    public Student saveStudent(Student s) {
        return repository.save(s);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public void deleteById(int id) {
        repository.deleteById(id);
    }

    public Student updateStudent(Student s) {
        return repository.save(s);
    }
}

