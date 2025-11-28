package com.example.spring_practice;


import com.example.spring_practice.controller.StudentController;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringPracticeApplication {

	public static void main(String[] args) {
		ApplicationContext context= SpringApplication.run(SpringPracticeApplication.class, args);
		StudentController st = context.getBean(StudentController.class);


	}

}
