package com.example.Services;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Model.Student;
import com.example.repo.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // PUT - Replace whole resource
    public Student replaceStudent(Long id, Student newStudent) {
        Student student = studentRepository.findById(id).orElseThrow();
        student.setName(newStudent.getName());
        student.setAge(newStudent.getAge());
        student.setUpdateCount(student.getUpdateCount() + 1);
        return studentRepository.save(student);
    }

    // PATCH - Partial update (may not be idempotent)
    public Student patchStudent(Long id, Map<String, Object> updates) {
        Student student = studentRepository.findById(id).orElseThrow();

        if (updates.containsKey("age")) {
            // Not idempotent example: increment age instead of replacing
            student.setAge(student.getAge() + 1);
        }
        if (updates.containsKey("name")) {
            student.setName((String) updates.get("name"));
        }

        student.setUpdateCount(student.getUpdateCount() + 1);
        return studentRepository.save(student);
    }

    public Student save(Student student) {
        return studentRepository.save(student);
    }

    public Student getById(Long id) {
        return studentRepository.findById(id).orElseThrow();
    }
}
