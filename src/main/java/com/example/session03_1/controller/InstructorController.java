package com.example.session03_1.controller;

import com.example.session03_1.model.Instructor;
import com.example.session03_1.response.ApiResponse;
import com.example.session03_1.service.InstructorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/instructors")
public class InstructorController {

    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Instructor>>> getAllInstructors() {

        List<Instructor> instructors = instructorService.getAllInstructors();

        return ResponseEntity.ok(
                new ApiResponse<>(true,
                        "Get all instructors successfully",
                        instructors)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> getInstructorById(@PathVariable int id) {

        try {

            Instructor instructor =
                    instructorService.getInstructorById(id);

            return ResponseEntity.ok(
                    new ApiResponse<>(true,
                            "Instructor found",
                            instructor)
            );

        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false,
                            e.getMessage(),
                            null));
        }

    }

    @PostMapping
    public ResponseEntity<ApiResponse<Instructor>> createInstructor(
            @RequestBody Instructor instructor) {

        Instructor created =
                instructorService.createInstructor(instructor);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(true,
                        "Instructor created successfully",
                        created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> updateInstructor(
            @PathVariable int id,
            @RequestBody Instructor instructor) {

        try {

            Instructor updated =
                    instructorService.updateInstructor(id, instructor);

            return ResponseEntity.ok(
                    new ApiResponse<>(true,
                            "Instructor updated successfully",
                            updated)
            );

        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false,
                            e.getMessage(),
                            null));
        }

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> deleteInstructor(
            @PathVariable int id) {

        try {

            Instructor deleted =
                    instructorService.deleteInstructorById(id);

            return ResponseEntity.ok(
                    new ApiResponse<>(true,
                            "Instructor deleted successfully",
                            deleted)
            );

        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false,
                            e.getMessage(),
                            null));
        }

    }

}