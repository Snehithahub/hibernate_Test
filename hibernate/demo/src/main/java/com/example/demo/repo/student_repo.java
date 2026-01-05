package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Student;
import java.util.*;
public interface student_repo extends JpaRepository<Student, Long>{
    publiStudentStudent> findByName(String name);
}
