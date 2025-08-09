package com.demo.SpringBootProjectDemo.Repository;

import model.ecommerce.category.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface mysqlclass extends JpaRepository<Student,String> {

}
