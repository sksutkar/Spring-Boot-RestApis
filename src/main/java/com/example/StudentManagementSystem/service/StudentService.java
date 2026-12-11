package com.example.StudentManagementSystem.service;

import java.util.List;
import java.util.Optional;

import com.example.StudentManagementSystem.entity.Student;

public interface StudentService {

	
	 // Create Student
    Student saveStudent(Student student);

    // Get All Students
    List<Student> getAllStudents();

    // Get Student By ID
    Optional<Student> getStudentById(Long id);

    // Update Student
    Student updateStudent(Long id, Student student);

    // Delete Student
    void deleteStudent(Long id);
	
}
