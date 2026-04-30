package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.entity.Student;
import com.demo.repository.StudentRepo;

@RestController
@RequestMapping("/student")
@CrossOrigin(origins = "http://localhost:5173")
public class StudentController {
	
	@Autowired
	public StudentRepo srepo;
	
	@GetMapping("/students")
	public List<Student> SeeAllStudent(){
		List<Student> students = srepo.findAll();
		
		return students;
	}
	
	@GetMapping("/student/{rollNo}")
	public Student findById(@PathVariable ("rollNo") int stu_roll) {
		Student student = srepo.findById(stu_roll).get();
		return student;
		
	}
	
	@PostMapping("/student/add")
	public Student addStudent(@RequestBody Student student) {
		return srepo.save(student);
		
	}
	
	@PatchMapping("/student/{rollno}/{name}")
	public Student UpdateDetailsOfData(@PathVariable ("rollno") int stu_roll, @PathVariable ("name") String MyName) {
		Student myStudent =  srepo.findById(stu_roll).get();
		myStudent.setName(MyName);
		return srepo.save(myStudent);
		
	}
	
	@DeleteMapping("/student/delete/{rollno}")
	public String deleteStudentData(@PathVariable ("rollno") int Stu_roll) {
		 srepo.deleteById(Stu_roll);
		 return "Student Delete Sucessfully";
		
	}
	
	

	
	

}
