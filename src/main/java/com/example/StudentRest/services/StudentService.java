package com.example.StudentRest.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.StudentRest.model.Student;
import com.example.StudentRest.repository.StudentRepositroy;

import lombok.AllArgsConstructor;

@Service
//@AllArgsConstructor

public class StudentService {
	
	@Autowired
	private StudentRepositroy repo;
	
	
	
	public List<Student> getAllStudents(){
		return repo.findAll();
	}
	
	
	
	public Student getStudent(Long id) {
		return repo.findById(id).orElse(null);
	}
	
	public Student updateStudent(Student st, Long id) {
		return repo.findById(id).map((s) -> {
			s.setName(st.getName());
			s.setAge(st.getAge());
			s.setRollNo(st.getRollNo());
			return repo.save(s);
		}).orElse(null);
	}
	
	public Student createStudent(Student st){
		return repo.save(st);
	}
	
	public void deleteStudent(Long id) {
		repo.deleteById(id);
	}
	

}
