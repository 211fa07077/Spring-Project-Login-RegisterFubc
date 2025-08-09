package com.demo.SpringBootProjectDemo.Controllers;

import com.demo.SpringBootProjectDemo.Services.LoginServices;
import model.ecommerce.category.LoginDetails;
import model.ecommerce.category.Student;
import org.apache.catalina.User;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = {"http://127.0.0.1:5500", "http://localhost:5500"})
@RestController
public class LoginController {

    @Autowired
    LoginServices loginServices;

    @GetMapping("/users")
    public List<Student> getUserDetails() {
        return loginServices.getUsers();
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerStudent(@RequestBody Student student) {
        if (student == null || student.getName() == null || student.getEmail() == null) {
            return ResponseEntity.badRequest().body("Invalid student data");
        }
        loginServices.registerStudent(student);
        return ResponseEntity.ok("Student registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginDetails student) {
        if (student == null || student.getName() == null) {
            return ResponseEntity.badRequest().body("Invalid login data");
        }
       /* List<Student> users = loginServices.getUsers();
        for (Student user : users) {
            if (user.getName().equals(student.getName()) && user.getPassword()==student.getPassword()) {
                return ResponseEntity.ok("Login successful");
            }
        }*/
        Student stu1 = loginServices.getById(student.getName());
        if (stu1 != null && stu1.getPassword() == student.getPassword()) {
            return ResponseEntity.ok("Login successful");
        }
        return ResponseEntity.status(401).body("Invalid credentials");
    }
}
