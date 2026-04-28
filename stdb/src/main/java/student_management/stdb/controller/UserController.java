package student_management.stdb.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import student_management.stdb.service.UserService;
import student_management.stdb.model.User;

@RestController
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public String login(@RequestBody User user){
        User u = userService.login(user.getUsername(), user.getPassword());
        if(u!= null){
            return "success";
        }
        return "invalid credentials";
    }
}
