package com.example.StudentManagementSystem.service;

import java.util.List;
import java.util.Optional;



import org.springframework.stereotype.Service;

import com.example.StudentManagementSystem.entity.Student;
import com.example.StudentManagementSystem.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

	
	  // Constructor Injection
	private final StudentRepository studentRepository;
	
	public StudentServiceImpl(StudentRepository studentRepository) {
		
		this.studentRepository = studentRepository;
	}
    // Create Student
	@Override
	public Student saveStudent(Student student) {
		// TODO Auto-generated method stub
		return studentRepository.save(student);
	}

    // Get All Students
	@Override
	public List<Student> getAllStudents() {
		// TODO Auto-generated method stub
		return studentRepository.findAll();
	}
	// Get Student By ID
	@Override
	public Optional<Student> getStudentById(Long id) {
		// TODO Auto-generated method stub
		return studentRepository.findById(id);
	}
	// Update Student
	@Override
	public Student updateStudent(Long id, Student student) {
		Student existingStudent =studentRepository.findById(id).orElseThrow(()->new RuntimeException("Student not found with ID: " + id));
		existingStudent.setName(student.getName());
		existingStudent.setEmail(student.getEmail());
        existingStudent.setCourse(student.getCourse());
        existingStudent.setFees(student.getFees());
        
		
		return studentRepository.save(existingStudent);
	}
	  // Delete Student
	@Override
	public void deleteStudent(Long id) {
		if(!studentRepository.existsById(id)) {
			throw new RuntimeException("Student not found with ID: " + id);
		}
		studentRepository.deleteById(id);
	}

}
