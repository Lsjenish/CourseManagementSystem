package com.example.CourseRegistrationSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.CourseRegistrationSystem.model.CourseRegistery;

@Repository
public interface CourseRegistryRepo extends JpaRepository<CourseRegistery, Integer> {

}
