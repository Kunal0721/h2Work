package com.h2.H2Work.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.h2.H2Work.model.Student;
import com.h2.H2Work.service.StudentService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/student")
@AllArgsConstructor
public class StudentController {

	private StudentService service;
	
	@GetMapping
	public List<Student> getAll(){
		return service.getAll();
	}
	
	@PostMapping
	public Student create(@RequestBody Student st) {
		return service.createStudent(st);
	}
	
	@GetMapping("/{id}")
	public Student getOne(@PathVariable Long id) {
		return service.getOne(id);
	}
}
