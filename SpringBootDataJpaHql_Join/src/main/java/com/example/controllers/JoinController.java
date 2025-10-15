package com.example.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.repo.EmployeeRepository;

@RestController
public class JoinController {

    @Autowired
    EmployeeRepository employeeRepository;

    @GetMapping("/inner")
    public List<Object[]> getInnerJoin() {
        return employeeRepository.getInnerJoinData();
    }

    @GetMapping("/left")
    public List<Object[]> getLeftJoin() {
        return employeeRepository.getLeftJoinData();
    }

    @GetMapping("/right")
    public List<Object[]> getRightJoin() {
        return employeeRepository.getRightJoinData();
    }
}
