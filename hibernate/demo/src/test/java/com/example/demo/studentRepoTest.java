package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.demo.entity.Student;
import com.example.demo.entity.extraDetails;
import com.example.demo.repo.student_repo;
import java.util.List;


@SpringBootTest
public class studentRepoTest {
    @Autowired
    private student_repo studentrepo;
    @Test
    public void SaveStudentTest() {
        extraDetails details=new extraDetails("CSE","India","Hyderabad");
        Student st=new Student(
            null,                     // ID is generated
            "Snehitha",
            "abc@gmail.com",
            details
        );
        studentrepo.save(st);
        System.out.println("Student saved: " + studentrepo.findAll());
    }

    @Test
    public void findbycategorytest(){
        List<Student> sts=studentrepo.findByName("Snehitha");
        System.out.println("Students: " + sts.toString());
    }

}
