package com.fitness.tracker.repository;

import com.fitness.tracker.model.User;
import com.fitness.tracker.model.WorkoutPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WorkoutPlanRepository extends JpaRepository<WorkoutPlan, Long> {
    
    List<WorkoutPlan> findByUser(User user);
    
    List<WorkoutPlan> findByUserId(Long userId);
    
    List<WorkoutPlan> findByUserAndIsActive(User user, Boolean isActive);
    
    List<WorkoutPlan> findByUserIdAndIsActive(Long userId, Boolean isActive);
    
    @Query("SELECT wp FROM WorkoutPlan wp WHERE wp.user.id = :userId AND wp.planName LIKE %:planName%")
    List<WorkoutPlan> findByUserIdAndPlanNameContaining(@Param("userId") Long userId, @Param("planName") String planName);
    
    @Query("SELECT wp FROM WorkoutPlan wp WHERE wp.user.id = :userId AND wp.difficultyLevel = :difficultyLevel")
    List<WorkoutPlan> findByUserIdAndDifficultyLevel(@Param("userId") Long userId, @Param("difficultyLevel") WorkoutPlan.DifficultyLevel difficultyLevel);
}
