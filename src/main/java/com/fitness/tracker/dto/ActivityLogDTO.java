package com.fitness.tracker.dto;

import com.fitness.tracker.model.ActivityLog;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public class ActivityLogDTO {
    
    private Long id;
    
    @NotBlank(message = "Activity name is required")
    @Size(max = 100, message = "Activity name must not exceed 100 characters")
    private String activityName;
    
    @Size(max = 500, message = "Notes must not exceed 500 characters")
    private String notes;
    
    private Long userId;
    private String userUsername;
    
    private Long workoutPlanId;
    private String workoutPlanName;
    
    @NotNull(message = "Activity date is required")
    private LocalDateTime activityDate;
    
    @Positive(message = "Duration must be positive")
    private Integer durationMinutes;
    
    @Positive(message = "Calories burned must be positive")
    private Integer caloriesBurned;
    
    @NotNull(message = "Activity type is required")
    private ActivityLog.ActivityType activityType;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Constructors
    public ActivityLogDTO() {}
    
    public ActivityLogDTO(ActivityLog activityLog) {
        this.id = activityLog.getId();
        this.activityName = activityLog.getActivityName();
        this.notes = activityLog.getNotes();
        this.userId = activityLog.getUser().getId();
        this.userUsername = activityLog.getUser().getUsername();
        
        if (activityLog.getWorkoutPlan() != null) {
            this.workoutPlanId = activityLog.getWorkoutPlan().getId();
            this.workoutPlanName = activityLog.getWorkoutPlan().getPlanName();
        }
        
        this.activityDate = activityLog.getActivityDate();
        this.durationMinutes = activityLog.getDurationMinutes();
        this.caloriesBurned = activityLog.getCaloriesBurned();
        this.activityType = activityLog.getActivityType();
        this.createdAt = activityLog.getCreatedAt();
        this.updatedAt = activityLog.getUpdatedAt();
    }
    
    // Convert to ActivityLog entity
    public ActivityLog toActivityLog() {
        ActivityLog activityLog = new ActivityLog();
        activityLog.setId(this.id);
        activityLog.setActivityName(this.activityName);
        activityLog.setNotes(this.notes);
        activityLog.setActivityDate(this.activityDate);
        activityLog.setDurationMinutes(this.durationMinutes);
        activityLog.setCaloriesBurned(this.caloriesBurned);
        activityLog.setActivityType(this.activityType);
        return activityLog;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getActivityName() {
        return activityName;
    }
    
    public void setActivityName(String activityName) {
        this.activityName = activityName;
    }
    
    public String getNotes() {
        return notes;
    }
    
    public void setNotes(String notes) {
        this.notes = notes;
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
    
    public Long getWorkoutPlanId() {
        return workoutPlanId;
    }
    
    public void setWorkoutPlanId(Long workoutPlanId) {
        this.workoutPlanId = workoutPlanId;
    }
    
    public String getWorkoutPlanName() {
        return workoutPlanName;
    }
    
    public void setWorkoutPlanName(String workoutPlanName) {
        this.workoutPlanName = workoutPlanName;
    }
    
    public LocalDateTime getActivityDate() {
        return activityDate;
    }
    
    public void setActivityDate(LocalDateTime activityDate) {
        this.activityDate = activityDate;
    }
    
    public Integer getDurationMinutes() {
        return durationMinutes;
    }
    
    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }
    
    public Integer getCaloriesBurned() {
        return caloriesBurned;
    }
    
    public void setCaloriesBurned(Integer caloriesBurned) {
        this.caloriesBurned = caloriesBurned;
    }
    
    public ActivityLog.ActivityType getActivityType() {
        return activityType;
    }
    
    public void setActivityType(ActivityLog.ActivityType activityType) {
        this.activityType = activityType;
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