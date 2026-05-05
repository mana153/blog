package com.example.blog;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String course;
    private Integer age;
    private Double cgpa;
    private Long phone;
    private String gender;
    private Boolean active;

    public Student() {}

    // GETTERS + SETTERS

    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    // EMAIL
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    // COURSE
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    // AGE
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    // CGPA
    public Double getCgpa() { return cgpa; }
    public void setCgpa(Double cgpa) { this.cgpa = cgpa; }

    // PHONE
    public Long getPhone() { return phone; }
    public void setPhone(Long phone) { this.phone = phone; }

    // GENDER
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    // ACTIVE
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
}