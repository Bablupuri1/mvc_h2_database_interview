package com.example.Model;

import jakarta.persistence.*;

@Entity

public class Employee {

	public Employee() {
		// TODO Auto-generated constructor stub
	}
	
	
    @Id
    @SequenceGenerator(
        name = "emp_seq",
        sequenceName = "employee_seq_id",
        initialValue = 5000,
        allocationSize = 5
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "emp_seq")
    private Long id;

    private String name;

    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "dept_id")  // Foreign key to Department
    private Department department;
    
    
    

    // Getters & Setters

    public Employee(String name, Department department) {
    	this.name=name;
    	this.department=department;
		// TODO Auto-generated constructor stub
	}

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

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

	
    
}
