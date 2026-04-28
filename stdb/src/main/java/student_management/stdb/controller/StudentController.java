package student_management.stdb.controller;

import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import student_management.stdb.model.Student;
import student_management.stdb.service.StudentService;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    private StudentService service;

    @PostMapping("/add")
    public Student addStudent(@RequestBody  Student s) {
        return service.saveStudent(s);
    }


    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    @DeleteMapping("/delete/{id}")
    public void deleteStudent(@PathVariable int id) {
        service.deleteById(id);
    }

    @PutMapping("/update/{id}")
    public Student updateStudent(@PathVariable int id, @RequestBody Student s){
       s.setId(id);
       return service.updateStudent(s);
    }




}




