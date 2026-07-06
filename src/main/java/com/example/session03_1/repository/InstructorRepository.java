package com.example.session03_1.repository;

import com.example.session03_1.model.Instructor;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.ArrayList;
import java.util.List;

@Repository
public class InstructorRepository {

    private final List<Instructor> instructors = new ArrayList<>();

    public InstructorRepository() {
        instructors.add(new Instructor(1, "Nguyen Van A", "a@gmail.com"));
        instructors.add(new Instructor(2, "Tran Thi B", "b@gmail.com"));
    }

    public List<Instructor> findAll() {
        return instructors;
    }

    public Optional<Instructor> findById(int id) {

        return instructors.stream()
                .filter(instructor -> instructor.getId() == id)
                .findFirst();

    }

    public Instructor create(Instructor instructor) {
        instructors.add(instructor);
        return instructor;
    }

    public Instructor update(int id, Instructor newInstructor) {

        Instructor instructor = findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Instructor not found"));

        instructor.setName(newInstructor.getName());
        instructor.setEmail(newInstructor.getEmail());

        return instructor;
    }

    public Instructor deleteById(int id) {

        Instructor instructor = findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Instructor not found"));

        instructors.remove(instructor);

        return instructor;
    }

}