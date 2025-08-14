package com.example.CourseRegistrationSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.CourseRegistrationSystem.model.Course;
import com.example.CourseRegistrationSystem.model.CourseRegistery;
import com.example.CourseRegistrationSystem.service.CourseService;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500/")
public class CourseController {
	
	@Autowired
	CourseService cs;
	
	@GetMapping("courses")
	public List<Course> availableCourse(){
		return cs.availabeCouse();
	}
	
	@GetMapping("courses/enrolled")
	public List<CourseRegistery> enrolledStudents(){
		return cs.enrolledStudents();
	}
	
	@PostMapping("courses/register")
	
	public String registerCourse(@RequestParam("name") String name , @RequestParam("email") String email ,@RequestParam("courseName") String cname) {
		cs.registerCourse(name , email , cname);
		return "Congratulations "+ name + "Enrollment successfull for " + cname;  	
				}
}
