package com.workoutTracker.workoutTrackerApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.workoutTracker.workoutTrackerApp.model.Exercise;

public interface ExerciseRepository extends JpaRepository<Exercise, Long> {
}
