package com.example.session03_1.controller;

import com.example.session03_1.model.Course;
import com.example.session03_1.response.ApiResponse;
import com.example.session03_1.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Course>>> getAllCourses() {

        return ResponseEntity.ok(
                new ApiResponse<>(true,
                        "Get all courses successfully",
                        courseService.getAllCourses())
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> getCourseById(@PathVariable int id) {

        try {

            return ResponseEntity.ok(
                    new ApiResponse<>(true,
                            "Course found",
                            courseService.getCourseById(id))
            );

        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false,
                            e.getMessage(),
                            null));
        }
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Course>> createCourse(
            @RequestBody Course course) {

        Course created = courseService.createCourse(course);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(true,
                        "Course created successfully",
                        created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> updateCourse(
            @PathVariable int id,
            @RequestBody Course course) {

        try {

            return ResponseEntity.ok(
                    new ApiResponse<>(true,
                            "Course updated successfully",
                            courseService.updateCourse(id, course))
            );

        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false,
                            e.getMessage(),
                            null));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> deleteCourse(
            @PathVariable int id) {

        try {

            return ResponseEntity.ok(
                    new ApiResponse<>(true,
                            "Course deleted successfully",
                            courseService.deleteCourseById(id))
            );

        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false,
                            e.getMessage(),
                            null));
        }
    }

}