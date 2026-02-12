package com.workoutTracker.workoutTrackerApp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.workoutTracker.workoutTrackerApp.model.Exercise;
import com.workoutTracker.workoutTrackerApp.dto.ExerciseDTO;
import com.workoutTracker.workoutTrackerApp.repository.ExerciseRepository;

@Service
public class ExerciseService {

    private final ExerciseRepository exerciseRepository;

    public ExerciseService(ExerciseRepository exerciseRepository) {
        this.exerciseRepository = exerciseRepository;
    }

    public Exercise saveExercise(ExerciseDTO dto) {
        Exercise exercise = new Exercise();
        exercise.setExercise(dto.getExercise());
        exercise.setRepetitions(dto.getRepetitions());
        exercise.setSets(dto.getSets());

        return exerciseRepository.save(exercise);
    }

    public List<Exercise> getAllExercises() {
        return exerciseRepository.findAll();
    }

    public Exercise updateExercise(Long id, ExerciseDTO dto) {

        Exercise exercise = exerciseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Exercise not found"));

        exercise.setExercise(dto.getExercise());
        exercise.setRepetitions(dto.getRepetitions());
        exercise.setSets(dto.getSets());

        return exerciseRepository.save(exercise);
    }


    public void deleteExercise(Long id) {
        exerciseRepository.deleteById(id);  // ✅ correct variable name
    }
}
