package com.example.Model;

import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;

@Entity
@SQLDelete(sql = "UPDATE student SET status='inactive' WHERE id=?")
@SQLRestriction("status <> 'inactive'")  //  Hibernate 6+ recommended
public class Student {

    @Id
    @SequenceGenerator(
        name = "seq1",
        sequenceName = "student_seq",
        initialValue = 1000,
        allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq1")
    private long id;

    private String name;
    private String course;
    private String status = "active";

    public Student() {}

    public Student(long id, String name, String course) {
        this.id = id;
        this.name = name;
        this.course = course;
    }

    // Getters and Setters...

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
