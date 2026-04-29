package student_management.stdb.service;
import org.apache.catalina.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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

    public List<Student> searchByName(String name){
        return repository.findByNameContainingIgnoreCase(name);
    }

    public List<Student> searchByGender(String gender){
        return repository.findByGender(gender);
    }


    public Page<Student> getStudents(Pageable pageable){
        return repository.findAll(pageable);
    }
}

