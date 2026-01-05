package com.example.demo.entity;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    @Id
    @SequenceGenerator(name="student_seq",sequenceName="student_seq",allocationSize=1)
    @GeneratedValue(strategy=jakarta.persistence.GenerationType.SEQUENCE,generator="student_seq")
    private Long id;
    private String name;
    private String emailid;
    @Embedded
    private extraDetails details;
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmailid() {
        return emailid;
    }

    public void setEmailid(String emailid) {
        this.emailid = emailid;
    }


    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", emailid=" + emailid + ", details=" + details + "]";
    }
}
