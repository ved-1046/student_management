package student_management.stdb.repository;

import jakarta.persistence.criteria.CriteriaBuilder;
import org.apache.catalina.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import student_management.stdb.model.Student;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student ,Integer>{
List<Student> findByNameContainingIgnoreCase(String name);
List<Student> findByGender(String gender);
}
