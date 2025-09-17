package com.fitness.tracker.controller;

import com.fitness.tracker.dto.WorkoutPlanDTO;
import com.fitness.tracker.model.User;
import com.fitness.tracker.model.WorkoutPlan;
import com.fitness.tracker.service.UserService;
import com.fitness.tracker.service.WorkoutPlanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/workout-plans")
@Tag(name = "Workout Plan Management", description = "APIs for managing workout plans")
public class WorkoutPlanController {
    
    private static final Logger logger = LoggerFactory.getLogger(WorkoutPlanController.class);
    
    @Autowired
    private WorkoutPlanService workoutPlanService;
    
    @Autowired
    private UserService userService;
    
    @PostMapping("/user/{userId}")
    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")
    @Operation(summary = "Create a new workout plan", description = "Creates a new workout plan for a specific user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Workout plan created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "404", description = "User not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<WorkoutPlanDTO> createWorkoutPlan(
            @Parameter(description = "User ID") @PathVariable Long userId,
            @Valid @RequestBody WorkoutPlanDTO workoutPlanDTO,
            @AuthenticationPrincipal UserDetails userDetails) {
        logger.info("Creating new workout plan for user ID: {}", userId);
        
        // Verify user access
        if (!userDetails.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
            User currentUser = userService.getUserByUsername(userDetails.getUsername());
            if (!currentUser.getId().equals(userId)) {
                throw new org.springframework.security.access.AccessDeniedException("Access denied");
            }
        }
        
        WorkoutPlan workoutPlan = workoutPlanDTO.toWorkoutPlan();
        WorkoutPlan createdPlan = workoutPlanService.createWorkoutPlan(workoutPlan, userId);
        return new ResponseEntity<>(new WorkoutPlanDTO(createdPlan), HttpStatus.CREATED);
    }
    
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get all workout plans", description = "Retrieves all workout plans (Admin only)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Workout plans retrieved successfully"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<List<WorkoutPlanDTO>> getAllWorkoutPlans() {
        logger.info("Retrieving all workout plans");
        List<WorkoutPlan> workoutPlans = workoutPlanService.getAllWorkoutPlans();
        List<WorkoutPlanDTO> workoutPlanDTOs = workoutPlans.stream()
                .map(WorkoutPlanDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(workoutPlanDTOs);
    }
    
    @GetMapping("/user/{userId}")
    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")
    @Operation(summary = "Get workout plans by user ID", description = "Retrieves all workout plans for a specific user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Workout plans retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "User not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<List<WorkoutPlanDTO>> getWorkoutPlansByUserId(
            @Parameter(description = "User ID") @PathVariable Long userId,
            @AuthenticationPrincipal UserDetails userDetails) {
        logger.info("Retrieving workout plans for user ID: {}", userId);
        List<WorkoutPlan> workoutPlans = workoutPlanService.getWorkoutPlansByUserId(userId);
        List<WorkoutPlanDTO> workoutPlanDTOs = workoutPlans.stream()
                .map(WorkoutPlanDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(workoutPlanDTOs);
    }
    
    @GetMapping("/user/{userId}/active")
    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")
    @Operation(summary = "Get active workout plans by user ID", description = "Retrieves all active workout plans for a specific user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Active workout plans retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "User not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<List<WorkoutPlanDTO>> getActiveWorkoutPlansByUserId(
            @Parameter(description = "User ID") @PathVariable Long userId,
            @AuthenticationPrincipal UserDetails userDetails) {
        logger.info("Retrieving active workout plans for user ID: {}", userId);
        List<WorkoutPlan> workoutPlans = workoutPlanService.getActiveWorkoutPlansByUserId(userId);
        List<WorkoutPlanDTO> workoutPlanDTOs = workoutPlans.stream()
                .map(WorkoutPlanDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(workoutPlanDTOs);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get workout plan by ID", description = "Retrieves a specific workout plan by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Workout plan retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Workout plan not found")
    })
    public ResponseEntity<WorkoutPlanDTO> getWorkoutPlanById(
            @Parameter(description = "Workout plan ID") @PathVariable Long id) {
        logger.info("Retrieving workout plan with ID: {}", id);
        WorkoutPlan workoutPlan = workoutPlanService.getWorkoutPlanById(id);
        return ResponseEntity.ok(new WorkoutPlanDTO(workoutPlan));
    }
    
    @GetMapping("/{id}/user/{userId}")
    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")
    @Operation(summary = "Get workout plan by ID and user ID", description = "Retrieves a specific workout plan by ID for a specific user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Workout plan retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Workout plan not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<WorkoutPlanDTO> getWorkoutPlanByIdAndUserId(
            @Parameter(description = "Workout plan ID") @PathVariable Long id,
            @Parameter(description = "User ID") @PathVariable Long userId,
            @AuthenticationPrincipal UserDetails userDetails) {
        logger.info("Retrieving workout plan with ID: {} for user ID: {}", id, userId);
        WorkoutPlan workoutPlan = workoutPlanService.getWorkoutPlanByIdAndUserId(id, userId);
        return ResponseEntity.ok(new WorkoutPlanDTO(workoutPlan));
    }
    
    @PutMapping("/{id}/user/{userId}")
    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")
    @Operation(summary = "Update workout plan", description = "Updates an existing workout plan")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Workout plan updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "404", description = "Workout plan not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<WorkoutPlanDTO> updateWorkoutPlan(
            @Parameter(description = "Workout plan ID") @PathVariable Long id,
            @Parameter(description = "User ID") @PathVariable Long userId,
            @Valid @RequestBody WorkoutPlanDTO workoutPlanDTO,
            @AuthenticationPrincipal UserDetails userDetails) {
        logger.info("Updating workout plan with ID: {} for user ID: {}", id, userId);
        WorkoutPlan workoutPlanDetails = workoutPlanDTO.toWorkoutPlan();
        WorkoutPlan updatedPlan = workoutPlanService.updateWorkoutPlan(id, workoutPlanDetails, userId);
        return ResponseEntity.ok(new WorkoutPlanDTO(updatedPlan));
    }
    
    @DeleteMapping("/{id}/user/{userId}")
    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")
    @Operation(summary = "Delete workout plan", description = "Deletes a workout plan")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Workout plan deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Workout plan not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<Void> deleteWorkoutPlan(
            @Parameter(description = "Workout plan ID") @PathVariable Long id,
            @Parameter(description = "User ID") @PathVariable Long userId,
            @AuthenticationPrincipal UserDetails userDetails) {
        logger.info("Deleting workout plan with ID: {} for user ID: {}", id, userId);
        workoutPlanService.deleteWorkoutPlan(id, userId);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/user/{userId}/search")
    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")
    @Operation(summary = "Search workout plans by name", description = "Searches workout plans by name for a specific user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Workout plans retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "User not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<List<WorkoutPlanDTO>> searchWorkoutPlansByUserIdAndName(
            @Parameter(description = "User ID") @PathVariable Long userId,
            @Parameter(description = "Plan name to search") @RequestParam String planName,
            @AuthenticationPrincipal UserDetails userDetails) {
        logger.info("Searching workout plans for user ID: {} with name: {}", userId, planName);
        List<WorkoutPlan> workoutPlans = workoutPlanService.searchWorkoutPlansByUserIdAndName(userId, planName);
        List<WorkoutPlanDTO> workoutPlanDTOs = workoutPlans.stream()
                .map(WorkoutPlanDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(workoutPlanDTOs);
    }
    
    @GetMapping("/user/{userId}/difficulty/{difficultyLevel}")
    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")
    @Operation(summary = "Get workout plans by difficulty level", description = "Retrieves workout plans by difficulty level for a specific user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Workout plans retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "User not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<List<WorkoutPlanDTO>> getWorkoutPlansByUserIdAndDifficulty(
            @Parameter(description = "User ID") @PathVariable Long userId,
            @Parameter(description = "Difficulty level") @PathVariable WorkoutPlan.DifficultyLevel difficultyLevel,
            @AuthenticationPrincipal UserDetails userDetails) {
        logger.info("Retrieving workout plans for user ID: {} with difficulty: {}", userId, difficultyLevel);
        List<WorkoutPlan> workoutPlans = workoutPlanService.getWorkoutPlansByUserIdAndDifficulty(userId, difficultyLevel);
        List<WorkoutPlanDTO> workoutPlanDTOs = workoutPlans.stream()
                .map(WorkoutPlanDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(workoutPlanDTOs);
    }
    
    @PatchMapping("/{id}/user/{userId}/toggle-status")
    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")
    @Operation(summary = "Toggle workout plan status", description = "Toggles the active status of a workout plan")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Workout plan status toggled successfully"),
            @ApiResponse(responseCode = "404", description = "Workout plan not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<WorkoutPlanDTO> toggleWorkoutPlanStatus(
            @Parameter(description = "Workout plan ID") @PathVariable Long id,
            @Parameter(description = "User ID") @PathVariable Long userId,
            @AuthenticationPrincipal UserDetails userDetails) {
        logger.info("Toggling workout plan status for ID: {} and user ID: {}", id, userId);
        WorkoutPlan updatedPlan = workoutPlanService.toggleWorkoutPlanStatus(id, userId);
        return ResponseEntity.ok(new WorkoutPlanDTO(updatedPlan));
    }
}
