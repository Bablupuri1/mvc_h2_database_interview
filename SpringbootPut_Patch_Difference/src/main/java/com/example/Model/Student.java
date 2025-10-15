package com.example.Model;

import jakarta.persistence.*;

@Entity
@Table(name="studentpatch")

public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int age;

    // For tracking updates
    private int updateCount;

    public Student() {}

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
        this.updateCount = 0;
    }

    // Getters & Setters
    public Long getId() { 
    	System.out.println("Student.getId()");
    	return id; }
    public void setId(Long id) {
    	this.id = id; 
    	System.out.println("Student.setId()");
    	}

    public String getName() {
    	System.out.println("Student.getName()");
    	return name; }
    public void setName(String name) { 
    	System.out.println("Student.setName()");
    	this.name = name; }

    public int getAge() { 
    	System.out.println("Student.getAge()");
    	return age; }
    public void setAge(int age) { 
    	System.out.println("Student.setAge()");
    	
    	this.age = age; }

    public int getUpdateCount() { 
    	System.out.println("Student.getUpdateCount()");
    	return updateCount; }
    public void setUpdateCount(int updateCount) {
    	System.out.println("Student.setUpdateCount()");
    	
    	this.updateCount = updateCount; }
}
