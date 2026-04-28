package student_management.stdb.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import student_management.stdb.model.User;

public interface UserRepository extends JpaRepository<User, Integer> {
    User findByUsername(String username);
}
