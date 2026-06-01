package com.example.StudentRest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.StudentRest.model.Student;
import com.example.StudentRest.repository.StudentRepositroy;
import com.example.StudentRest.services.StudentService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/student")
public class StudentController {
	@Autowired
	private StudentService service;

	@GetMapping
	public List<Student> getStudents() {
		return service.getAllStudents();
	}
	
	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		service.deleteStudent(id);
		return "Delete Siccessfully";
	}

	@GetMapping("/{id}")
	public Student getStudent(@PathVariable Long id) {
		return service.getStudent(id);

	}
	
	@PutMapping("/{id}")
	public Student updateStudent(@PathVariable Long id, @RequestBody Student st) {
		return service.createStudent(st);
	}

	@PostMapping
	public Student save(@RequestBody Student st) {
		return service.createStudent(st);

	}

}
