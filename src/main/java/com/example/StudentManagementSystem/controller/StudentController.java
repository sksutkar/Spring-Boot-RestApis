package com.example.StudentManagementSystem.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.StudentManagementSystem.entity.Student;
import com.example.StudentManagementSystem.service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {

	private final StudentService studentService;
	
	
	 // Constructor Injection
	public StudentController(StudentService studentService) {
		// TODO Auto-generated constructor stub
		this.studentService=studentService;
	}
	
	 // 1. Create Student API
	@PostMapping
	public Student saveStudent(@RequestBody Student student) {
		return  studentService.saveStudent(student);
	}
	
	// 2. Get All Students API
    @GetMapping
    public List<Student> getAllStudents() {
    	return studentService.getAllStudents();
    	
    }
	
    // 3. Get Student By ID API
    @GetMapping("/{id}")
    public Optional<Student>getStudentById(@PathVariable Long id){
    	return studentService.getStudentById(id);
    }
	
    
 // 4. Update Student API
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id,@RequestBody Student student) {
        return studentService.updateStudent(id, student);
    }
	
    
 // 5. Delete Student API
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
       studentService.deleteStudent(id);
       
       return "Student deleted successfully!";
    }
	
	
	
}
