package com.example.session03_1.controller;

import com.example.session03_1.model.Enrollment;
import com.example.session03_1.response.ApiResponse;
import com.example.session03_1.service.EnrollmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Enrollment>>> getAllEnrollments() {

        return ResponseEntity.ok(
                new ApiResponse<>(true,
                        "Get all enrollments successfully",
                        enrollmentService.getAllEnrollments())
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> getEnrollmentById(
            @PathVariable int id) {

        try {

            return ResponseEntity.ok(
                    new ApiResponse<>(true,
                            "Enrollment found",
                            enrollmentService.getEnrollmentById(id))
            );

        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false,
                            e.getMessage(),
                            null));
        }
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Enrollment>> createEnrollment(
            @RequestBody Enrollment enrollment) {

        Enrollment created =
                enrollmentService.createEnrollment(enrollment);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(true,
                        "Enrollment created successfully",
                        created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> updateEnrollment(
            @PathVariable int id,
            @RequestBody Enrollment enrollment) {

        try {

            return ResponseEntity.ok(
                    new ApiResponse<>(true,
                            "Enrollment updated successfully",
                            enrollmentService.updateEnrollment(id, enrollment))
            );

        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false,
                            e.getMessage(),
                            null));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> deleteEnrollment(
            @PathVariable int id) {

        try {

            return ResponseEntity.ok(
                    new ApiResponse<>(true,
                            "Enrollment deleted successfully",
                            enrollmentService.deleteEnrollmentById(id))
            );

        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false,
                            e.getMessage(),
                            null));
        }
    }

}