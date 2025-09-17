
-- ===================================================
-- FITNESS TRACKER DATABASE SETUP SCRIPT
-- ===================================================
-- This script creates the fitness_tracker database and all required tables
-- along with sample data for testing the application
-- ===================================================

-- ===================================================
-- DATABASE USER CREATION
-- ===================================================
-- Create MySQL user for the application
-- Note: Run this as MySQL root user or a user with sufficient privileges

-- Drop user if exists (MySQL 5.7+)
DROP USER IF EXISTS 'admin'@'localhost';

-- Create the application user
CREATE USER 'admin'@'localhost' IDENTIFIED BY 'pass@123';

-- Grant privileges for the fitness_tracker database
GRANT ALL PRIVILEGES ON fitness_tracker.* TO 'admin'@'localhost';

-- Grant additional privileges needed for application operations
GRANT CREATE, ALTER, DROP, INSERT, UPDATE, DELETE, SELECT, REFERENCES, RELOAD on *.* TO 'admin'@'localhost';

-- Apply the privilege changes
FLUSH PRIVILEGES;

-- ===================================================
-- DATABASE CREATION
-- ===================================================
-- Drop database if exists and create new one
DROP DATABASE IF EXISTS fitness_tracker;
CREATE DATABASE fitness_tracker CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE fitness_tracker;

-- Users table
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    role ENUM('USER', 'ADMIN') NOT NULL DEFAULT 'USER',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    INDEX idx_username (username),
    INDEX idx_email (email),
    INDEX idx_role (role)
) ENGINE=InnoDB;

-- Workout Plans table
CREATE TABLE workout_plans (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    plan_name VARCHAR(100) NOT NULL,
    description VARCHAR(500),
    user_id BIGINT NOT NULL,
    difficulty_level ENUM('BEGINNER', 'INTERMEDIATE', 'ADVANCED') NOT NULL,
    estimated_duration_minutes INT,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id),
    INDEX idx_difficulty_level (difficulty_level),
    INDEX idx_is_active (is_active)
) ENGINE=InnoDB;

-- Activity Logs table
CREATE TABLE activity_logs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    activity_name VARCHAR(100) NOT NULL,
    notes VARCHAR(500),
    user_id BIGINT NOT NULL,
    workout_plan_id BIGINT,
    activity_date TIMESTAMP NOT NULL,
    duration_minutes INT,
    calories_burned INT,
    activity_type ENUM('CARDIO', 'STRENGTH', 'FLEXIBILITY', 'SPORTS', 'OTHER') NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (workout_plan_id) REFERENCES workout_plans(id) ON DELETE SET NULL,
    INDEX idx_user_id (user_id),
    INDEX idx_workout_plan_id (workout_plan_id),
    INDEX idx_activity_date (activity_date),
    INDEX idx_activity_type (activity_type)
) ENGINE=InnoDB;


-- Insert sample users (passwords are BCrypt encoded for 'password123')
INSERT INTO users (username, email, password, first_name, last_name, role) VALUES
('admin', 'admin@fitnesstrack.com', '$2b$12$lftPjggkbxpjuiN.o6oFwucEGuOc7dwbEUVMJFn635SBW3v0Ik0JG', 'Admin', 'User', 'ADMIN'),
('john_doe', 'john.doe@email.com', '$2b$12$mbTSmGSmfnDyvzohFgNpMeELdXSKa1Bh9Dn0ApnoBFz06LaHqH.Ru', 'John', 'Doe', 'USER'),
('jane_smith', 'jane.smith@email.com', '$2b$12$mbTSmGSmfnDyvzohFgNpMeELdXSKa1Bh9Dn0ApnoBFz06LaHqH.Ru', 'Jane', 'Smith', 'USER'),
('mike_wilson', 'mike.wilson@email.com', '$2b$12$mbTSmGSmfnDyvzohFgNpMeELdXSKa1Bh9Dn0ApnoBFz06LaHqH.Ru', 'Mike', 'Wilson', 'USER'),
('sarah_johnson', 'sarah.johnson@email.com', '$2b$12$mbTSmGSmfnDyvzohFgNpMeELdXSKa1Bh9Dn0ApnoBFz06LaHqH.Ru', 'Sarah', 'Johnson', 'USER');

-- Insert sample workout plans
INSERT INTO workout_plans (plan_name, description, user_id, difficulty_level, estimated_duration_minutes, is_active) VALUES
('Morning Cardio Routine', 'A high-energy cardio workout to start your day', 2, 'BEGINNER', 30, TRUE),
('Strength Training Basics', 'Introduction to weight training for beginners', 2, 'BEGINNER', 45, TRUE),
('Advanced HIIT', 'High-intensity interval training for experienced athletes', 3, 'ADVANCED', 25, TRUE),
('Yoga Flow', 'Relaxing yoga sequence for flexibility and mindfulness', 3, 'INTERMEDIATE', 60, TRUE),
('Full Body Strength', 'Comprehensive strength training covering all muscle groups', 4, 'INTERMEDIATE', 75, TRUE),
('Running Program', 'Progressive running plan for building endurance', 4, 'BEGINNER', 40, TRUE),
('Core Blast', 'Intensive core strengthening workout', 5, 'INTERMEDIATE', 20, TRUE),
('Powerlifting Prep', 'Advanced powerlifting preparation routine', 5, 'ADVANCED', 90, TRUE);

-- Insert sample activity logs
INSERT INTO activity_logs (activity_name, notes, user_id, workout_plan_id, activity_date, duration_minutes, calories_burned, activity_type) VALUES
-- John Doe's activities
('Morning Run', 'Felt great! Perfect weather for running.', 2, 6, '2024-01-15 07:00:00', 35, 320, 'CARDIO'),
('Push-ups and Squats', 'Completed 3 sets of each exercise', 2, 2, '2024-01-16 18:30:00', 25, 180, 'STRENGTH'),
('Treadmill Walking', 'Light cardio session after work', 2, 1, '2024-01-17 19:00:00', 40, 250, 'CARDIO'),
('Weight Training', 'Focus on upper body exercises', 2, 2, '2024-01-18 17:00:00', 50, 320, 'STRENGTH'),

-- Jane Smith's activities
('HIIT Session', 'Intense workout with burpees and mountain climbers', 3, 3, '2024-01-15 06:30:00', 28, 350, 'CARDIO'),
('Yoga Practice', 'Morning yoga flow session', 3, 4, '2024-01-16 08:00:00', 65, 180, 'FLEXIBILITY'),
('Cycling', 'Outdoor cycling in the park', 3, NULL, '2024-01-17 16:00:00', 45, 380, 'CARDIO'),
('Vinyasa Flow', 'Evening yoga session for relaxation', 3, 4, '2024-01-18 20:00:00', 55, 160, 'FLEXIBILITY'),

-- Mike Wilson's activities
('Bench Press', 'Heavy bench press session - new PR!', 4, 5, '2024-01-15 19:00:00', 60, 420, 'STRENGTH'),
('5K Run', 'Steady pace run around the neighborhood', 4, 6, '2024-01-16 07:30:00', 28, 310, 'CARDIO'),
('Deadlifts', 'Working on form and technique', 4, 5, '2024-01-17 18:00:00', 45, 380, 'STRENGTH'),
('Basketball', 'Pickup game at the local court', 4, NULL, '2024-01-18 20:30:00', 90, 540, 'SPORTS'),

-- Sarah Johnson's activities
('Plank Challenge', 'Attempted 5-minute plank hold', 5, 7, '2024-01-15 12:00:00', 15, 120, 'STRENGTH'),
('Squats', 'High-intensity squat session', 5, 8, '2024-01-16 17:30:00', 30, 250, 'STRENGTH'),
('Ab Workout', 'Focus on core strengthening exercises', 5, 7, '2024-01-17 19:30:00', 25, 180, 'STRENGTH'),
('Powerlifting', 'Heavy compound movements', 5, 8, '2024-01-18 18:00:00', 85, 520, 'STRENGTH'),

-- Additional varied activities for better data diversity
('Swimming', 'Lap swimming at the community pool', 2, NULL, '2024-01-19 15:00:00', 60, 480, 'CARDIO'),
('Rock Climbing', 'Indoor rock climbing session', 3, NULL, '2024-01-19 14:00:00', 75, 450, 'STRENGTH'),
('Tennis', 'Singles match with a friend', 4, NULL, '2024-01-19 10:00:00', 90, 520, 'SPORTS'),
('Pilates', 'Core-focused pilates class', 5, NULL, '2024-01-19 11:00:00', 50, 220, 'FLEXIBILITY'),
('Boxing', 'Heavy bag training session', 2, NULL, '2024-01-20 18:00:00', 45, 400, 'CARDIO'),
('Stretching', 'Post-workout stretching routine', 3, 4, '2024-01-20 21:00:00', 20, 80, 'FLEXIBILITY');



-- Composite indexes for common query patterns
CREATE INDEX idx_users_role_created_at ON users(role, created_at);
CREATE INDEX idx_workout_plans_user_active ON workout_plans(user_id, is_active);
CREATE INDEX idx_activity_logs_user_date ON activity_logs(user_id, activity_date);
CREATE INDEX idx_activity_logs_type_date ON activity_logs(activity_type, activity_date);



-- Display table creation summary
SELECT 'Database Setup Complete!' as Status;

-- Show table counts
SELECT 
    'users' as table_name, 
    COUNT(*) as record_count 
FROM users
UNION ALL
SELECT 
    'workout_plans' as table_name, 
    COUNT(*) as record_count 
FROM workout_plans
UNION ALL
SELECT 
    'activity_logs' as table_name, 
    COUNT(*) as record_count 
FROM activity_logs;

-- Show sample data overview
SELECT 
    u.username,
    u.first_name,
    u.last_name,
    u.role,
    COUNT(DISTINCT wp.id) as workout_plans_count,
    COUNT(DISTINCT al.id) as activity_logs_count
FROM users u
LEFT JOIN workout_plans wp ON u.id = wp.user_id
LEFT JOIN activity_logs al ON u.id = al.user_id
GROUP BY u.id, u.username, u.first_name, u.last_name, u.role
ORDER BY u.role DESC, u.username;

-- ===================================================
-- SETUP INSTRUCTIONS
-- ===================================================
/*
COMPLETE DATABASE SETUP INSTRUCTIONS:

1. PREREQUISITES:
   - MySQL 8.0+ installed and running
   - MySQL root access or user with sufficient privileges

2. SETUP STEPS:
   a) Run this entire script as MySQL root user:
      mysql -u root -p < fitness_tracker_db_setup.sql
   
   b) OR connect as root and run the script:
      mysql -u root -p
      source /path/to/fitness_tracker_db_setup.sql

3. WHAT THIS SCRIPT DOES:
   - Creates MySQL user: admin / pass@123
   - Creates database: fitness_tracker
   - Creates all tables with proper indexes
   - Inserts sample data for testing
   - Sets up proper permissions

4. APPLICATION CONFIGURATION:
   No changes needed in application.properties - already configured for:
   - spring.datasource.username=admin
   - spring.datasource.password=pass@123
   - spring.datasource.url=jdbc:mysql://localhost:3306/fitness_tracker

-- ===================================================
-- AVAILABLE TEST ACCOUNTS
-- ===================================================

Database: fitness_tracker
MySQL User: admin / pass@123

Application Users (all password: password123):
- admin / password123 (ADMIN) - admin@fitnesstrack.com
- john_doe / password123 (USER) - john.doe@email.com
- jane_smith / password123 (USER) - jane.smith@email.com
- mike_wilson / password123 (USER) - mike.wilson@email.com
- sarah_johnson / password123 (USER) - sarah.johnson@email.com

-- ===================================================
-- VERIFICATION
-- ===================================================

To verify setup worked:
1. Connect to database:
   mysql -u admin -p
   Enter password: pass@123

2. Check tables:
   USE fitness_tracker;
   SHOW TABLES;
   SELECT COUNT(*) FROM users;

3. Test application login:
   Start the Spring Boot application and visit:
   http://localhost:8080/swagger-ui.html
*/