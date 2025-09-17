package com.fitness.tracker.repository;

import com.fitness.tracker.model.ActivityLog;
import com.fitness.tracker.model.User;
import com.fitness.tracker.model.WorkoutPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ActivityLogRepository extends JpaRepository<ActivityLog, Long> {
    
    List<ActivityLog> findByUser(User user);
    
    List<ActivityLog> findByUserId(Long userId);
    
    List<ActivityLog> findByUserAndActivityDateBetween(User user, LocalDateTime startDate, LocalDateTime endDate);
    
    List<ActivityLog> findByUserIdAndActivityDateBetween(Long userId, LocalDateTime startDate, LocalDateTime endDate);
    
    List<ActivityLog> findByUserAndActivityType(User user, ActivityLog.ActivityType activityType);
    
    List<ActivityLog> findByUserIdAndActivityType(Long userId, ActivityLog.ActivityType activityType);
    
    List<ActivityLog> findByWorkoutPlan(WorkoutPlan workoutPlan);
    
    List<ActivityLog> findByWorkoutPlanId(Long workoutPlanId);
    
    @Query("SELECT al FROM ActivityLog al WHERE al.user.id = :userId AND al.activityDate >= :startDate ORDER BY al.activityDate DESC")
    List<ActivityLog> findRecentActivitiesByUserId(@Param("userId") Long userId, @Param("startDate") LocalDateTime startDate);
    
    @Query("SELECT SUM(al.caloriesBurned) FROM ActivityLog al WHERE al.user.id = :userId AND al.activityDate BETWEEN :startDate AND :endDate")
    Integer sumCaloriesBurnedByUserIdAndDateRange(@Param("userId") Long userId, @Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT SUM(al.durationMinutes) FROM ActivityLog al WHERE al.user.id = :userId AND al.activityDate BETWEEN :startDate AND :endDate")
    Integer sumDurationByUserIdAndDateRange(@Param("userId") Long userId, @Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
}
