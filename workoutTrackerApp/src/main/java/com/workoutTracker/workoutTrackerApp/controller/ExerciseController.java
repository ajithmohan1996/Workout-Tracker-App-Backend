package com.workoutTracker.workoutTrackerApp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.workoutTracker.workoutTrackerApp.dto.ExerciseDTO;
import com.workoutTracker.workoutTrackerApp.model.Exercise;
import com.workoutTracker.workoutTrackerApp.service.ExerciseService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/exercises")
@CrossOrigin(origins = "http://localhost:5173")
public class ExerciseController {

    private final ExerciseService service;

    public ExerciseController(ExerciseService service) {
        this.service = service;
    }

    @PostMapping
    public Exercise createExercise(@Valid @RequestBody ExerciseDTO dto) {
        return service.saveExercise(dto);
    }

    @GetMapping
    public List<Exercise> getAllExercises() {
        return service.getAllExercises();
    }

    @DeleteMapping("/{id}")
    public void deleteExercise(@PathVariable Long id) {
        service.deleteExercise(id);
    }

    @PutMapping("/{id}")
    public Exercise updateExercise(@PathVariable Long id,
                                   @RequestBody ExerciseDTO dto) {
        return service.updateExercise(id, dto);
    }
}
