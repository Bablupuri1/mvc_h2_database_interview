package com.example.Services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Model.Department;
import com.example.Model.Employee;
import com.example.repo.DepartmentRepo;
import com.example.repo.EmployeeRepository;

@Service
public class EmployeeOperation implements EmployeeManagementService {

	@Autowired
	EmployeeRepository emprepo;

	@Autowired
	DepartmentRepo deptrepo;

//	@Override
//	public String ParenttoChildInsert() {
//
//		// first of all we need to create object of department
//
//		Department dep1 = new Department();
//		dep1.setName("IT");
//
//		// now we need ready with Child Model means Associated
//
//		Employee e = new Employee();
//		e.setName("Bablu Kumar");
//
//		Employee e1 = new Employee();
//		e.setName("Kundan Kumar");
//
//		Employee e2 = new Employee();
//		e.setName("Ranjan Kumar");
//
//		// set child into parent
//		e.setDepartment(dep1);
//		e1.setDepartment(dep1);
//		e2.setDepartment(dep1);
//		List<Employee> list = new ArrayList<Employee>();
//		list.add(e);
//		list.add(e1);
//		list.add(e2);
//
//		dep1.setEmployees(list);
//
//		Department save = deptrepo.save(dep1);
//
//		return "Department And Employee inserted:" + save.getId();
//	}
	
	
	
	
	
	
	
	
	
	// this is genrated by chatgpt
	
	@Override
	public String ParenttoChildInsert() {

	    List<Department> departments = new ArrayList<>();

	    Department d1 = new Department();
	    d1.setName("IT");
	    d1.setEmployees(List.of(
	            new Employee("Bablu Kumar", d1),
	            new Employee("Kundan Kumar", d1)
	    ));

	    Department d2 = new Department();
	    d2.setName("HR");
	    d2.setEmployees(List.of(
	            new Employee("Ravi Kumar", d2),
	            new Employee("Priya Singh", d2)
	    ));

	    Department d3 = new Department();
	    d3.setName("Finance");
	    d3.setEmployees(List.of(
	            new Employee("Ramesh Yadav", d3),
	            new Employee("Suresh Tiwari", d3)
	    ));

	    Department d4 = new Department();
	    d4.setName("Marketing");
	    d4.setEmployees(List.of(
	            new Employee("Pooja Kumari", d4),
	            new Employee("Rajeev Mehta", d4)
	    ));

	    Department d5 = new Department();
	    d5.setName("Operations");
	    d5.setEmployees(List.of(
	            new Employee("Amit Verma", d5),
	            new Employee("Deepak Sinha", d5)
	    ));

	    // Add all departments to list
	    departments.addAll(List.of(d1, d2, d3, d4, d5));

	    // Save all departments (cascading will save employees too)
	    deptrepo.saveAll(departments);

	    return "✅ 5 Departments and 10+ Employees inserted successfully.";
	}

	
	
	@Override
	public List<Object[]> getInnerJoinSelectedFields() {
		
		return deptrepo.getInnerJoinFullObjects();
	}
	
	
	
	
	
	
	
}
