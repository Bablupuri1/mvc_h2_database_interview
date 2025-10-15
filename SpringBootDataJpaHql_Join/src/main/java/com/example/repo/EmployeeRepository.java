package com.example.repo;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.Model.Employee;


@Repository
public interface EmployeeRepository extends CrudRepository<Employee, Long> {

    // INNER JOIN
    @Query("SELECT e.name, d.name FROM Employee e JOIN e.department d")
    List<Object[]> getInnerJoinData();

    // LEFT JOIN
    @Query("SELECT e.name, d.name FROM Employee e LEFT JOIN e.department d")
    List<Object[]> getLeftJoinData();

    // RIGHT JOIN
    @Query("SELECT e.name, d.name FROM Employee e RIGHT JOIN e.department d")
    List<Object[]> getRightJoinData();

    // FULL JOIN is not supported directly in HQL — handled by union in native SQL (explained below)
    
    
    
    
}
