package com.example.Runnersss;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.Model.Department;
import com.example.Model.Employee;
import com.example.Services.EmployeeOperation;

@Component
public class EmployeeTestRunner implements CommandLineRunner {

    @Autowired
    EmployeeOperation empserv;

    @Override
    public void run(String... args) throws Exception {
        // Fetch only selected fields from INNER JOIN
        List<Object[]> innerJoinSelectedFields = empserv.getInnerJoinSelectedFields();

        
        System.out.println("=== INNER JOIN FULL OBJECTS ===");
        innerJoinSelectedFields.forEach(row -> 
        {
        	
        	
            Department dept = (Department) row[0];
            Employee emp = (Employee) row[1];

            System.out.println("Dept: " + dept.getName() + " | Emp: " + emp.getName());
        });
        // Display the fields
       
    }
}
