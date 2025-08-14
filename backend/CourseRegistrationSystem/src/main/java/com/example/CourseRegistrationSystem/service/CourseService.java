package com.example.CourseRegistrationSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.CourseRegistrationSystem.model.Course;
import com.example.CourseRegistrationSystem.model.CourseRegistery;
import com.example.CourseRegistrationSystem.repository.CourseRegistryRepo;
import com.example.CourseRegistrationSystem.repository.CourseRepo;

@Service
public class CourseService {
	
	@Autowired
	CourseRepo cr;
	
	@Autowired
	CourseRegistryRepo crr;
	
	public List<Course> availabeCouse() {
		return cr.findAll();
	}

	public List<CourseRegistery> enrolledStudents() {
		return crr.findAll();
	}

	public void registerCourse(String name, String email, String cname) {
		crr.save(new CourseRegistery(name , email , cname));
		
	}

}
