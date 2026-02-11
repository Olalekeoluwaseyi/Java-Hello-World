package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.bean.Student;

@RestController
public class HelloWorldController {
	
	@GetMapping("/students")
	public List<Student> getStudents(){
		
		List<Student> students = new ArrayList<Student>();
		students.add(new Student("Oluwaseyi", "Olaleke", 1));
		students.add(new Student("Oluwadamilare", "Abidoye", 2));
		students.add(new Student("Omolade", "Olaleke", 3));
		students.add(new Student("Ayobami", "Sanusi", 4));
		
		return students;
	}

}
