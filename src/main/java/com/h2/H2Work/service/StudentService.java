package com.h2.H2Work.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.h2.H2Work.model.Student;
import com.h2.H2Work.repository.StudentRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class StudentService {

	private StudentRepository repo;
	
	
	public List<Student> getAll(){
		return repo.findAll();
	}
	
	public Student getOne(Long id) {
		return repo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
	}
	
	public Student createStudent(Student st) {
		return repo.save(st);
	}
}
