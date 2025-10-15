package com.example.Controllers;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Model.Student;
import com.example.Services.StudentService;


@RestController
@RequestMapping("/students")
public class StudentController {

	
	
	
	
    @Autowired
    private StudentService studentService;

    // Create initial student
//    
//    @PostMapping("/insert")
//    public Student createStudent(@RequestBody Student student) {
//    	System.out.println("StudentController.createStudent()");
//        return studentService.save(student);
//    }
    
    //by default post mapping  handler method expecting student object agar nhi mila to 
    //  execution me koi error nhi ayega response me bad request 400 milega and 
    // method execute nhi hoga
    
    
    //to mai yha required false kar dunga 
    
    
    
//    @ResponseBody//
    
//    @PostMapping("/insert")
//    public Student createStudent(@RequestBody(required = false) Student student) {
//        if(student == null) {
//            // Default Student object agar request body missing ho
//            student = new Student();
//            student.setName("Default Name");
//            student.setAge(18);
//            return studentService.save(student);
//        }
//        else
//        {
//            return studentService.save(student);
//
//        }
//        	
//        
//    }
    
    
//    @PostMapping("/students")
//    public String addStudent(Student student) {
//    	System.out.println("StudentController.addStudent()");
//        return "Student: " + student.getName() + ", Age: " + student.getAge();
//    }

    

    @PostMapping("/students")
    public String addStudent(Student student) {
    	System.out.println("StudentController.addStudent()");
        return "Student: " + student.getName() + ", Age: " + student.getAge();
    }

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

    // PUT - Full replacement
    @PutMapping("/{id}")
    public Student replaceStudent(@PathVariable Long id, @RequestBody Student newStudent) {
    	System.out.println("StudentController.replaceStudent()");
        return studentService.replaceStudent(id, newStudent);
    }

    // PATCH - Partial update
    @PatchMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Map<String, Object> updates) 
    {
    	System.out.println("StudentController.updateStudent()");
        return studentService.patchStudent(id, updates);
    }
//
//    @GetMapping("/{id}")
//    public Student getStudent(@PathVariable Long id) {
//        return studentService.getById(id);
//    }
//    
    
    
//    @GetMapping("product/{id}")
//    public String getMethodName(@PathVariable int id) {
//        return new String();
//    }
    

    
    
    
    @GetMapping("product/{id}")
    public String getMethodName1() {
    	System.out.println("StudentController.getMethodName1()");
        return new String();
    }
    
}
