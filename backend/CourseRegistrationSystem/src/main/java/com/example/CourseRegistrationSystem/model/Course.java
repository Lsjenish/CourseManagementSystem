package com.example.CourseRegistrationSystem.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Course {
	@Id
	private String courseId;
	private String courseName;
	private String trainer;
	private int durationInWeaks;
	public String getCourseId() {
		return courseId;
	}
	public void setCourseId(String courseId) {
		this.courseId = courseId;
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public String getTrainer() {
		return trainer;
	}
	public void setTrainer(String trainer) {
		this.trainer = trainer;
	}
	public int getDurationInWeaks() {
		return durationInWeaks;
	}
	public void setDurationInWeaks(int durationInWeaks) {
		this.durationInWeaks = durationInWeaks;
	}
	public Course(String courseId, String courseName, String trainer, int durationInWeaks) {
		super();
		this.courseId = courseId;
		this.courseName = courseName;
		this.trainer = trainer;
		this.durationInWeaks = durationInWeaks;
	}
	public Course() {
		super();
	}
	
	
	
}
