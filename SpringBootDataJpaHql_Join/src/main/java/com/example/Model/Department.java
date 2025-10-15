package com.example.Model;

import java.util.List;

import jakarta.persistence.*;

@Entity
public class Department {

	
	public Department() {
		// TODO Auto-generated constructor stub
	}
    @Id
    @SequenceGenerator(
        name = "seq1",
        sequenceName = "dept_seq_id",  // DB-level sequence name
        initialValue = 1000,
        allocationSize = 10
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq1")

    private Long id;

    private String name;

    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Employee> employees;

    // Getters & Setters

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

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

	
    
}
