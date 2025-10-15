package com.example;

import com.fasterxml.jackson.databind.ObjectMapper;

class Student {
    private String name;
    private int age;

    // Constructors
    public Student() {}
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getters & Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + "}";
    }
}

public class Serilization_descrilization_in_Rest_Api {
    public static void main(String[] args) throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();

        // JSON string
        String json = "{\"name\":\"Bablu\",\"age\":22}";

        // Convert JSON → Java object
        Student student = objectMapper.readValue(json, Student.class);
        System.out.println("From JSON: " + student);

        // Convert Java object → JSON
        String jsonOutput = objectMapper.writeValueAsString(student);
        System.out.println("To JSON: " + jsonOutput);
    }
}
