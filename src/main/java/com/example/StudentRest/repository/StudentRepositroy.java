package com.example.StudentRest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.StudentRest.model.Student;

@Repository
public interface StudentRepositroy extends JpaRepository<Student, Long>{

}
