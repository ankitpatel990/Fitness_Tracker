package com.fitness.tracker.service;

import com.fitness.tracker.exception.ResourceNotFoundException;
import com.fitness.tracker.model.ActivityLog;
import com.fitness.tracker.model.User;
import com.fitness.tracker.model.WorkoutPlan;
import com.fitness.tracker.repository.ActivityLogRepository;
import com.fitness.tracker.repository.UserRepository;
import com.fitness.tracker.repository.WorkoutPlanRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ActivityLogService {
    
    private static final Logger logger = LoggerFactory.getLogger(ActivityLogService.class);
    
    @Autowired
    private ActivityLogRepository activityLogRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private WorkoutPlanRepository workoutPlanRepository;
    
    public ActivityLog createActivityLog(ActivityLog activityLog, Long userId) {
        logger.info("Creating new activity log for user ID: {}", userId);
        
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));
        
        activityLog.setUser(user);
        
        // Set workout plan if provided
        if (activityLog.getWorkoutPlan() != null && activityLog.getWorkoutPlan().getId() != null) {
            WorkoutPlan workoutPlan = workoutPlanRepository.findById(activityLog.getWorkoutPlan().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Workout plan not found with ID: " + activityLog.getWorkoutPlan().getId()));
            activityLog.setWorkoutPlan(workoutPlan);
        }
        
        ActivityLog savedLog = activityLogRepository.save(activityLog);
        logger.info("Activity log created successfully with ID: {}", savedLog.getId());
        return savedLog;
    }
    
    @Transactional(readOnly = true)
    public List<ActivityLog> getAllActivityLogs() {
        logger.info("Retrieving all activity logs");
        return activityLogRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public List<ActivityLog> getActivityLogsByUserId(Long userId) {
        logger.info("Retrieving activity logs for user ID: {}", userId);
        return activityLogRepository.findByUserId(userId);
    }
    
    @Transactional(readOnly = true)
    public List<ActivityLog> getActivityLogsByUserIdAndDateRange(Long userId, LocalDateTime startDate, LocalDateTime endDate) {
        logger.info("Retrieving activity logs for user ID: {} between {} and {}", userId, startDate, endDate);
        return activityLogRepository.findByUserIdAndActivityDateBetween(userId, startDate, endDate);
    }
    
    @Transactional(readOnly = true)
    public List<ActivityLog> getActivityLogsByUserIdAndType(Long userId, ActivityLog.ActivityType activityType) {
        logger.info("Retrieving activity logs for user ID: {} with type: {}", userId, activityType);
        return activityLogRepository.findByUserIdAndActivityType(userId, activityType);
    }
    
    @Transactional(readOnly = true)
    public List<ActivityLog> getActivityLogsByWorkoutPlanId(Long workoutPlanId) {
        logger.info("Retrieving activity logs for workout plan ID: {}", workoutPlanId);
        return activityLogRepository.findByWorkoutPlanId(workoutPlanId);
    }
    
    @Transactional(readOnly = true)
    public List<ActivityLog> getRecentActivityLogsByUserId(Long userId, int days) {
        logger.info("Retrieving recent activity logs for user ID: {} for last {} days", userId, days);
        LocalDateTime startDate = LocalDateTime.now().minusDays(days);
        return activityLogRepository.findRecentActivitiesByUserId(userId, startDate);
    }
    
    @Transactional(readOnly = true)
    public ActivityLog getActivityLogById(Long id) {
        logger.info("Retrieving activity log by ID: {}", id);
        return activityLogRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Activity log not found with ID: " + id));
    }
    
    @Transactional(readOnly = true)
    public ActivityLog getActivityLogByIdAndUserId(Long id, Long userId) {
        logger.info("Retrieving activity log by ID: {} for user ID: {}", id, userId);
        ActivityLog activityLog = getActivityLogById(id);
        
        if (!activityLog.getUser().getId().equals(userId)) {
            throw new ResourceNotFoundException("Activity log not found for user ID: " + userId);
        }
        
        return activityLog;
    }
    
    public ActivityLog updateActivityLog(Long id, ActivityLog activityLogDetails, Long userId) {
        logger.info("Updating activity log with ID: {} for user ID: {}", id, userId);
        
        ActivityLog activityLog = getActivityLogByIdAndUserId(id, userId);
        
        activityLog.setActivityName(activityLogDetails.getActivityName());
        activityLog.setNotes(activityLogDetails.getNotes());
        activityLog.setActivityDate(activityLogDetails.getActivityDate());
        activityLog.setDurationMinutes(activityLogDetails.getDurationMinutes());
        activityLog.setCaloriesBurned(activityLogDetails.getCaloriesBurned());
        activityLog.setActivityType(activityLogDetails.getActivityType());
        
        // Update workout plan if provided
        if (activityLogDetails.getWorkoutPlan() != null && activityLogDetails.getWorkoutPlan().getId() != null) {
            WorkoutPlan workoutPlan = workoutPlanRepository.findById(activityLogDetails.getWorkoutPlan().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Workout plan not found with ID: " + activityLogDetails.getWorkoutPlan().getId()));
            activityLog.setWorkoutPlan(workoutPlan);
        } else {
            activityLog.setWorkoutPlan(null);
        }
        
        ActivityLog updatedLog = activityLogRepository.save(activityLog);
        logger.info("Activity log updated successfully with ID: {}", updatedLog.getId());
        return updatedLog;
    }
    
    public void deleteActivityLog(Long id, Long userId) {
        logger.info("Deleting activity log with ID: {} for user ID: {}", id, userId);
        
        ActivityLog activityLog = getActivityLogByIdAndUserId(id, userId);
        activityLogRepository.delete(activityLog);
        logger.info("Activity log deleted successfully with ID: {}", id);
    }
    
    @Transactional(readOnly = true)
    public Integer getTotalCaloriesBurnedByUserIdAndDateRange(Long userId, LocalDateTime startDate, LocalDateTime endDate) {
        logger.info("Calculating total calories burned for user ID: {} between {} and {}", userId, startDate, endDate);
        Integer totalCalories = activityLogRepository.sumCaloriesBurnedByUserIdAndDateRange(userId, startDate, endDate);
        return totalCalories != null ? totalCalories : 0;
    }
    
    @Transactional(readOnly = true)
    public Integer getTotalDurationByUserIdAndDateRange(Long userId, LocalDateTime startDate, LocalDateTime endDate) {
        logger.info("Calculating total duration for user ID: {} between {} and {}", userId, startDate, endDate);
        Integer totalDuration = activityLogRepository.sumDurationByUserIdAndDateRange(userId, startDate, endDate);
        return totalDuration != null ? totalDuration : 0;
    }
    
    @Transactional(readOnly = true)
    public List<ActivityLog> getActivityLogsByUserIdAndDateRangeAndType(Long userId, LocalDateTime startDate, LocalDateTime endDate, ActivityLog.ActivityType activityType) {
        logger.info("Retrieving activity logs for user ID: {} between {} and {} with type: {}", userId, startDate, endDate, activityType);
        List<ActivityLog> allLogs = getActivityLogsByUserIdAndDateRange(userId, startDate, endDate);
        return allLogs.stream()
                .filter(log -> log.getActivityType() == activityType)
                .toList();
    }
}
