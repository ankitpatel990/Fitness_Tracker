package com.fitness.tracker.dto;

import com.fitness.tracker.model.WorkoutPlan;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public class WorkoutPlanDTO {
    
    private Long id;
    
    @NotBlank(message = "Plan name is required")
    @Size(max = 100, message = "Plan name must not exceed 100 characters")
    private String planName;
    
    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;
    
    private Long userId;
    private String userUsername;
    
    @NotNull(message = "Difficulty level is required")
    private WorkoutPlan.DifficultyLevel difficultyLevel;
    
    private Integer estimatedDurationMinutes;
    private Boolean isActive = true;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Constructors
    public WorkoutPlanDTO() {}
    
    public WorkoutPlanDTO(WorkoutPlan workoutPlan) {
        this.id = workoutPlan.getId();
        this.planName = workoutPlan.getPlanName();
        this.description = workoutPlan.getDescription();
        this.userId = workoutPlan.getUser().getId();
        this.userUsername = workoutPlan.getUser().getUsername();
        this.difficultyLevel = workoutPlan.getDifficultyLevel();
        this.estimatedDurationMinutes = workoutPlan.getEstimatedDurationMinutes();
        this.isActive = workoutPlan.getIsActive();
        this.createdAt = workoutPlan.getCreatedAt();
        this.updatedAt = workoutPlan.getUpdatedAt();
    }
    
    // Convert to WorkoutPlan entity
    public WorkoutPlan toWorkoutPlan() {
        WorkoutPlan workoutPlan = new WorkoutPlan();
        workoutPlan.setId(this.id);
        workoutPlan.setPlanName(this.planName);
        workoutPlan.setDescription(this.description);
        workoutPlan.setDifficultyLevel(this.difficultyLevel);
        workoutPlan.setEstimatedDurationMinutes(this.estimatedDurationMinutes);
        workoutPlan.setIsActive(this.isActive);
        return workoutPlan;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getPlanName() {
        return planName;
    }
    
    public void setPlanName(String planName) {
        this.planName = planName;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
    public String getUserUsername() {
        return userUsername;
    }
    
    public void setUserUsername(String userUsername) {
        this.userUsername = userUsername;
    }
    
    public WorkoutPlan.DifficultyLevel getDifficultyLevel() {
        return difficultyLevel;
    }
    
    public void setDifficultyLevel(WorkoutPlan.DifficultyLevel difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
    }
    
    public Integer getEstimatedDurationMinutes() {
        return estimatedDurationMinutes;
    }
    
    public void setEstimatedDurationMinutes(Integer estimatedDurationMinutes) {
        this.estimatedDurationMinutes = estimatedDurationMinutes;
    }
    
    public Boolean getIsActive() {
        return isActive;
    }
    
    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
} 