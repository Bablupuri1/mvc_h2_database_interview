package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.JpaRepository;

@SpringBootApplication
public class SpringBootH2DataBaseInMemeory1Application {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootH2DataBaseInMemeory1Application.class, args);
		
		
//		JpaRepository<T, ID>
	}

}
