package com.fitness.tracker.controller;

import com.fitness.tracker.dto.ActivityLogDTO;
import com.fitness.tracker.model.ActivityLog;
import com.fitness.tracker.service.ActivityLogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/activity-logs")
@Tag(name = "Activity Log Management", description = "APIs for managing activity logs")
public class ActivityLogController {
    
    private static final Logger logger = LoggerFactory.getLogger(ActivityLogController.class);
    
    @Autowired
    private ActivityLogService activityLogService;
    
    @PostMapping("/user/{userId}")
    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")
    @Operation(summary = "Create a new activity log", description = "Creates a new activity log for a specific user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Activity log created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "404", description = "User not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<ActivityLogDTO> createActivityLog(
            @Parameter(description = "User ID") @PathVariable Long userId,
            @Valid @RequestBody ActivityLogDTO activityLogDTO,
            @AuthenticationPrincipal UserDetails userDetails) {
        logger.info("Creating new activity log for user ID: {}", userId);
        ActivityLog activityLog = activityLogDTO.toActivityLog();
        ActivityLog createdLog = activityLogService.createActivityLog(activityLog, userId);
        return new ResponseEntity<>(new ActivityLogDTO(createdLog), HttpStatus.CREATED);
    }
    
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get all activity logs", description = "Retrieves all activity logs (Admin only)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Activity logs retrieved successfully"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<List<ActivityLogDTO>> getAllActivityLogs() {
        logger.info("Retrieving all activity logs");
        List<ActivityLog> activityLogs = activityLogService.getAllActivityLogs();
        List<ActivityLogDTO> activityLogDTOs = activityLogs.stream()
                .map(ActivityLogDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(activityLogDTOs);
    }
    
    @GetMapping("/user/{userId}")
    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")
    @Operation(summary = "Get activity logs by user ID", description = "Retrieves all activity logs for a specific user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Activity logs retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "User not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<List<ActivityLogDTO>> getActivityLogsByUserId(
            @Parameter(description = "User ID") @PathVariable Long userId,
            @AuthenticationPrincipal UserDetails userDetails) {
        logger.info("Retrieving activity logs for user ID: {}", userId);
        List<ActivityLog> activityLogs = activityLogService.getActivityLogsByUserId(userId);
        List<ActivityLogDTO> activityLogDTOs = activityLogs.stream()
                .map(ActivityLogDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(activityLogDTOs);
    }
    
    @GetMapping("/user/{userId}/date-range")
    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")
    @Operation(summary = "Get activity logs by date range", description = "Retrieves activity logs for a specific user within a date range")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Activity logs retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "User not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<List<ActivityLogDTO>> getActivityLogsByUserIdAndDateRange(
            @Parameter(description = "User ID") @PathVariable Long userId,
            @Parameter(description = "Start date") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @Parameter(description = "End date") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate,
            @AuthenticationPrincipal UserDetails userDetails) {
        logger.info("Retrieving activity logs for user ID: {} between {} and {}", userId, startDate, endDate);
        List<ActivityLog> activityLogs = activityLogService.getActivityLogsByUserIdAndDateRange(userId, startDate, endDate);
        List<ActivityLogDTO> activityLogDTOs = activityLogs.stream()
                .map(ActivityLogDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(activityLogDTOs);
    }
    
    @GetMapping("/user/{userId}/type/{activityType}")
    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")
    @Operation(summary = "Get activity logs by type", description = "Retrieves activity logs for a specific user by activity type")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Activity logs retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "User not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<List<ActivityLogDTO>> getActivityLogsByUserIdAndType(
            @Parameter(description = "User ID") @PathVariable Long userId,
            @Parameter(description = "Activity type") @PathVariable ActivityLog.ActivityType activityType,
            @AuthenticationPrincipal UserDetails userDetails) {
        logger.info("Retrieving activity logs for user ID: {} with type: {}", userId, activityType);
        List<ActivityLog> activityLogs = activityLogService.getActivityLogsByUserIdAndType(userId, activityType);
        List<ActivityLogDTO> activityLogDTOs = activityLogs.stream()
                .map(ActivityLogDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(activityLogDTOs);
    }
    
    @GetMapping("/workout-plan/{workoutPlanId}")
    @Operation(summary = "Get activity logs by workout plan ID", description = "Retrieves all activity logs for a specific workout plan")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Activity logs retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Workout plan not found")
    })
    public ResponseEntity<List<ActivityLogDTO>> getActivityLogsByWorkoutPlanId(
            @Parameter(description = "Workout plan ID") @PathVariable Long workoutPlanId) {
        logger.info("Retrieving activity logs for workout plan ID: {}", workoutPlanId);
        List<ActivityLog> activityLogs = activityLogService.getActivityLogsByWorkoutPlanId(workoutPlanId);
        List<ActivityLogDTO> activityLogDTOs = activityLogs.stream()
                .map(ActivityLogDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(activityLogDTOs);
    }
    
    @GetMapping("/user/{userId}/recent")
    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")
    @Operation(summary = "Get recent activity logs", description = "Retrieves recent activity logs for a specific user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Recent activity logs retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "User not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<List<ActivityLogDTO>> getRecentActivityLogsByUserId(
            @Parameter(description = "User ID") @PathVariable Long userId,
            @Parameter(description = "Number of days") @RequestParam(defaultValue = "7") int days,
            @AuthenticationPrincipal UserDetails userDetails) {
        logger.info("Retrieving recent activity logs for user ID: {} for last {} days", userId, days);
        List<ActivityLog> activityLogs = activityLogService.getRecentActivityLogsByUserId(userId, days);
        List<ActivityLogDTO> activityLogDTOs = activityLogs.stream()
                .map(ActivityLogDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(activityLogDTOs);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get activity log by ID", description = "Retrieves a specific activity log by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Activity log retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Activity log not found")
    })
    public ResponseEntity<ActivityLogDTO> getActivityLogById(
            @Parameter(description = "Activity log ID") @PathVariable Long id) {
        logger.info("Retrieving activity log with ID: {}", id);
        ActivityLog activityLog = activityLogService.getActivityLogById(id);
        return ResponseEntity.ok(new ActivityLogDTO(activityLog));
    }
    
    @GetMapping("/{id}/user/{userId}")
    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")
    @Operation(summary = "Get activity log by ID and user ID", description = "Retrieves a specific activity log by ID for a specific user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Activity log retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Activity log not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<ActivityLogDTO> getActivityLogByIdAndUserId(
            @Parameter(description = "Activity log ID") @PathVariable Long id,
            @Parameter(description = "User ID") @PathVariable Long userId,
            @AuthenticationPrincipal UserDetails userDetails) {
        logger.info("Retrieving activity log with ID: {} for user ID: {}", id, userId);
        ActivityLog activityLog = activityLogService.getActivityLogByIdAndUserId(id, userId);
        return ResponseEntity.ok(new ActivityLogDTO(activityLog));
    }
    
    @PutMapping("/{id}/user/{userId}")
    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")
    @Operation(summary = "Update activity log", description = "Updates an existing activity log")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Activity log updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "404", description = "Activity log not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<ActivityLogDTO> updateActivityLog(
            @Parameter(description = "Activity log ID") @PathVariable Long id,
            @Parameter(description = "User ID") @PathVariable Long userId,
            @Valid @RequestBody ActivityLogDTO activityLogDTO,
            @AuthenticationPrincipal UserDetails userDetails) {
        logger.info("Updating activity log with ID: {} for user ID: {}", id, userId);
        ActivityLog activityLogDetails = activityLogDTO.toActivityLog();
        ActivityLog updatedLog = activityLogService.updateActivityLog(id, activityLogDetails, userId);
        return ResponseEntity.ok(new ActivityLogDTO(updatedLog));
    }
    
    @DeleteMapping("/{id}/user/{userId}")
    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")
    @Operation(summary = "Delete activity log", description = "Deletes an activity log")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Activity log deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Activity log not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<Void> deleteActivityLog(
            @Parameter(description = "Activity log ID") @PathVariable Long id,
            @Parameter(description = "User ID") @PathVariable Long userId,
            @AuthenticationPrincipal UserDetails userDetails) {
        logger.info("Deleting activity log with ID: {} for user ID: {}", id, userId);
        activityLogService.deleteActivityLog(id, userId);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/user/{userId}/stats/calories")
    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")
    @Operation(summary = "Get total calories burned", description = "Gets total calories burned for a user within a date range")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Total calories retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "User not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<Integer> getTotalCaloriesBurnedByUserIdAndDateRange(
            @Parameter(description = "User ID") @PathVariable Long userId,
            @Parameter(description = "Start date") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @Parameter(description = "End date") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate,
            @AuthenticationPrincipal UserDetails userDetails) {
        logger.info("Calculating total calories burned for user ID: {} between {} and {}", userId, startDate, endDate);
        Integer totalCalories = activityLogService.getTotalCaloriesBurnedByUserIdAndDateRange(userId, startDate, endDate);
        return ResponseEntity.ok(totalCalories);
    }
    
    @GetMapping("/user/{userId}/stats/duration")
    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")
    @Operation(summary = "Get total duration", description = "Gets total duration for a user within a date range")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Total duration retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "User not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<Integer> getTotalDurationByUserIdAndDateRange(
            @Parameter(description = "User ID") @PathVariable Long userId,
            @Parameter(description = "Start date") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @Parameter(description = "End date") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate,
            @AuthenticationPrincipal UserDetails userDetails) {
        logger.info("Calculating total duration for user ID: {} between {} and {}", userId, startDate, endDate);
        Integer totalDuration = activityLogService.getTotalDurationByUserIdAndDateRange(userId, startDate, endDate);
        return ResponseEntity.ok(totalDuration);
    }
}
