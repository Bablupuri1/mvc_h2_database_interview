
package com.example.repo;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.Model.Department;

@Repository
public interface DepartmentRepo extends JpaRepository<Department, Long> {

    // INNER JOIN (full objects)
	
    @Query("SELECT d, e FROM Department d JOIN d.employees e")
    List<Object[]> getInnerJoinFullObjects();
    
    
    
    
    // SQL Equivalent:
    // SELECT * FROM department d INNER JOIN employee e ON d.id = e.department_id;

    // LEFT JOIN (full objects)
    @Query("SELECT d, e FROM Department d LEFT JOIN d.employees e")
    List<Object[]> getLeftJoinFullObjects();
    // SQL Equivalent:
    // SELECT * FROM department d LEFT JOIN employee e ON d.id = e.department_id;

    // RIGHT JOIN (full objects) – not supported in all DBs like H2
    @Query("SELECT d, e FROM Department d RIGHT JOIN d.employees e")
    List<Object[]> getRightJoinFullObjects();
    // SQL Equivalent:
    // SELECT * FROM department d RIGHT JOIN employee e ON d.id = e.department_id;

    // INNER JOIN (select specific fields)
//    @Query("SELECT d.id, d.name, e.name FROM Department d JOIN d.employees e")
//    List<Object[]> getInnerJoinSelectedFields();
    // SQL Equivalent:
    // SELECT d.id, d.name, e.name FROM department d INNER JOIN employee e ON d.id = e.department_id;

    
    @Query(
    	    value = "SELECT d.id, d.name, e.name FROM department d INNER JOIN employee e ON d.id = e.department_id",
    	    nativeQuery = true
    	)
    	List<Object[]> getInnerJoinSelectedFieldsNative();

    
    
    
    
    
    
    
    
    // LEFT JOIN (select specific fields)
    @Query("SELECT d.id, d.name, e.name FROM Department d LEFT JOIN d.employees e")
    List<Object[]> getLeftJoinSelectedFields();
    // SQL Equivalent:
    // SELECT d.id, d.name, e.name FROM department d LEFT JOIN employee e ON d.id = e.department_id;

    // RIGHT JOIN (select specific fields)
    @Query("SELECT d.id, d.name, e.name FROM Department d RIGHT JOIN d.employees e")
    List<Object[]> getRightJoinSelectedFields();
    // SQL Equivalent:
    // SELECT d.id, d.name, e.name FROM department d RIGHT JOIN employee e ON d.id = e.department_id;
    
    
    
    
    
    
    //by using hql
    @Query("SELECT d FROM Department d WHERE d.name = :name")
    List<Department> findDepartmentsByName(@Param("name") String departmentName);

    
    
    //by using sql
    
    @Query(
    	    value = "SELECT * FROM department WHERE name = :name",
    	    nativeQuery = true
    	)
    	List<Department> findDepartmentsByName1(@Param("name") String departmentName);

    
    
    
    
    
    
    
    
    
    
    

}
