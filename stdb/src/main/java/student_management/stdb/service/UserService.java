package student_management.stdb.service;

import student_management.stdb.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import student_management.stdb.repository.UserRepository;


@Service
public class UserService {
    @Autowired
    private UserRepository repository;
    public User login(String username , String password){
        User user = repository.findByUsername(username);
        if(user != null && user.getPassword().equals(password)){
            return user;
        }
        return null;
    }

}

