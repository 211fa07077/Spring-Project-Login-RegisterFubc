package com.demo.SpringBootProjectDemo.Services;
import com.demo.SpringBootProjectDemo.Repository.mysqlclass;
import model.ecommerce.category.Student;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class LoginServices {

    @Autowired
    mysqlclass mysqlclass;

    public List<Student> getUsers() {
       return mysqlclass.findAll();
//        return new ArrayList<>(Arrays.asList(new Student("vamsi","vamshi@gmail",12345566,13243535)));
    }

    public void registerStudent(Student student) {
        if (student != null && student.getName() != null && student.getEmail() != null) {
            mysqlclass.save(student);
        } else {
            throw new IllegalArgumentException("Invalid student data");
        }
    }

    public Student getById(String name) {
      return  mysqlclass.findById(name).orElseThrow(() -> new IllegalArgumentException("Student not found"));
    }
}
