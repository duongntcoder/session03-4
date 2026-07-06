package com.example.session03_1.service;

import com.example.session03_1.model.Course;
import com.example.session03_1.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseById(int id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
    }

    public Course createCourse(Course course) {
        return courseRepository.create(course);
    }

    public Course updateCourse(int id, Course course) {
        return courseRepository.update(id, course);
    }

    public Course deleteCourseById(int id) {
        return courseRepository.deleteById(id);
    }
}