package com.example.CourseRegistrationSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.CourseRegistrationSystem.model.Course;

@Repository
public interface CourseRepo extends JpaRepository<Course, String>{

}
