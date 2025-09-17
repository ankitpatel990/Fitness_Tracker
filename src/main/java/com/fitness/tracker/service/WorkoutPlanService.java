package com.fitness.tracker.service;

import com.fitness.tracker.exception.ResourceNotFoundException;
import com.fitness.tracker.model.User;
import com.fitness.tracker.model.WorkoutPlan;
import com.fitness.tracker.repository.UserRepository;
import com.fitness.tracker.repository.WorkoutPlanRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class WorkoutPlanService {
    
    private static final Logger logger = LoggerFactory.getLogger(WorkoutPlanService.class);
    
    @Autowired
    private WorkoutPlanRepository workoutPlanRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public WorkoutPlan createWorkoutPlan(WorkoutPlan workoutPlan, Long userId) {
        logger.info("Creating new workout plan for user ID: {}", userId);
        
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));
        
        workoutPlan.setUser(user);
        WorkoutPlan savedPlan = workoutPlanRepository.save(workoutPlan);
        logger.info("Workout plan created successfully with ID: {}", savedPlan.getId());
        return savedPlan;
    }
    
    @Transactional(readOnly = true)
    public List<WorkoutPlan> getAllWorkoutPlans() {
        logger.info("Retrieving all workout plans");
        return workoutPlanRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public List<WorkoutPlan> getWorkoutPlansByUserId(Long userId) {
        logger.info("Retrieving workout plans for user ID: {}", userId);
        return workoutPlanRepository.findByUserId(userId);
    }
    
    @Transactional(readOnly = true)
    public List<WorkoutPlan> getActiveWorkoutPlansByUserId(Long userId) {
        logger.info("Retrieving active workout plans for user ID: {}", userId);
        return workoutPlanRepository.findByUserIdAndIsActive(userId, true);
    }
    
    @Transactional(readOnly = true)
    public WorkoutPlan getWorkoutPlanById(Long id) {
        logger.info("Retrieving workout plan by ID: {}", id);
        return workoutPlanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Workout plan not found with ID: " + id));
    }
    
    @Transactional(readOnly = true)
    public WorkoutPlan getWorkoutPlanByIdAndUserId(Long id, Long userId) {
        logger.info("Retrieving workout plan by ID: {} for user ID: {}", id, userId);
        WorkoutPlan plan = getWorkoutPlanById(id);
        
        if (!plan.getUser().getId().equals(userId)) {
            throw new ResourceNotFoundException("Workout plan not found for user ID: " + userId);
        }
        
        return plan;
    }
    
    public WorkoutPlan updateWorkoutPlan(Long id, WorkoutPlan workoutPlanDetails, Long userId) {
        logger.info("Updating workout plan with ID: {} for user ID: {}", id, userId);
        
        WorkoutPlan workoutPlan = getWorkoutPlanByIdAndUserId(id, userId);
        
        workoutPlan.setPlanName(workoutPlanDetails.getPlanName());
        workoutPlan.setDescription(workoutPlanDetails.getDescription());
        workoutPlan.setDifficultyLevel(workoutPlanDetails.getDifficultyLevel());
        workoutPlan.setEstimatedDurationMinutes(workoutPlanDetails.getEstimatedDurationMinutes());
        workoutPlan.setIsActive(workoutPlanDetails.getIsActive());
        
        WorkoutPlan updatedPlan = workoutPlanRepository.save(workoutPlan);
        logger.info("Workout plan updated successfully with ID: {}", updatedPlan.getId());
        return updatedPlan;
    }
    
    public void deleteWorkoutPlan(Long id, Long userId) {
        logger.info("Deleting workout plan with ID: {} for user ID: {}", id, userId);
        
        WorkoutPlan workoutPlan = getWorkoutPlanByIdAndUserId(id, userId);
        workoutPlanRepository.delete(workoutPlan);
        logger.info("Workout plan deleted successfully with ID: {}", id);
    }
    
    @Transactional(readOnly = true)
    public List<WorkoutPlan> searchWorkoutPlansByUserIdAndName(Long userId, String planName) {
        logger.info("Searching workout plans for user ID: {} with name containing: {}", userId, planName);
        return workoutPlanRepository.findByUserIdAndPlanNameContaining(userId, planName);
    }
    
    @Transactional(readOnly = true)
    public List<WorkoutPlan> getWorkoutPlansByUserIdAndDifficulty(Long userId, WorkoutPlan.DifficultyLevel difficultyLevel) {
        logger.info("Retrieving workout plans for user ID: {} with difficulty: {}", userId, difficultyLevel);
        return workoutPlanRepository.findByUserIdAndDifficultyLevel(userId, difficultyLevel);
    }
    
    public WorkoutPlan toggleWorkoutPlanStatus(Long id, Long userId) {
        logger.info("Toggling workout plan status for ID: {} and user ID: {}", id, userId);
        
        WorkoutPlan workoutPlan = getWorkoutPlanByIdAndUserId(id, userId);
        workoutPlan.setIsActive(!workoutPlan.getIsActive());
        
        WorkoutPlan updatedPlan = workoutPlanRepository.save(workoutPlan);
        logger.info("Workout plan status toggled successfully. New status: {}", updatedPlan.getIsActive());
        return updatedPlan;
    }
}
