# Fitness Tracker RESTful API

A comprehensive RESTful API for managing fitness tracking, workout plans, and activity logs built with Spring Boot.

## 🚀 Features

- **User Management**: Complete CRUD operations for user accounts with role-based access
- **Workout Plan Management**: Create, update, and manage workout plans with difficulty levels
- **Activity Logging**: Track daily activities with detailed metrics and progress monitoring
- **Security**: Basic authentication with Spring Security and role-based authorization
- **Validation**: Comprehensive input validation using Bean Validation
- **Documentation**: Interactive API documentation with Swagger/OpenAPI
- **Testing**: Unit tests with Mockito and integration tests
- **Database**: MySQL integration with JPA/Hibernate

## 🛠️ Technology Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **Spring Security**
- **MySQL 8.0**
- **Maven**
- **Swagger/OpenAPI 3**
- **JUnit 5**
- **Mockito**

## 📋 Prerequisites

Before running the application, ensure you have the following installed:

- Java 17 or higher
- Maven 3.6 or higher
- MySQL 8.0 or higher
- Git

## 🗄️ Database Setup

1. **Install MySQL** and ensure it's running on your system.

2. **Run the database setup script** as MySQL root user:
   ```bash
   mysql -u root -p < fitness_tracker_db_setup.sql
   ```
   
   **OR** connect to MySQL and run the script:
   ```bash
   mysql -u root -p
   source fitness_tracker_db_setup.sql
   ```

3. **That's it!** The script automatically:
   - Creates MySQL user `admin` with password `pass@123`
   - Creates the `fitness_tracker` database
   - Creates all tables with proper structure and indexes
   - Inserts sample test data
   - Sets up proper permissions

4. **No code changes needed** - `application.properties` is already configured correctly.

## 🚀 Getting Started

### 1. Clone the Repository
```bash
git clone <repository-url>
cd Fitness_Tracker
```

### 2. Build the Application
```bash
mvn clean install
```

### 3. Run the Application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 4. Access Swagger Documentation
Visit `http://localhost:8080/swagger-ui.html` to explore the API documentation.

## 📚 API Endpoints

### Authentication
The API uses Basic Authentication. 

#### Available Test Users:
| Username | Password | Role | Email |
|----------|----------|------|-------|
| `admin` | `password123` | ADMIN | admin@fitnesstrack.com |
| `john_doe` | `password123` | USER | john.doe@email.com |
| `jane_smith` | `password123` | USER | jane.smith@email.com |
| `mike_wilson` | `password123` | USER | mike.wilson@email.com |
| `sarah_johnson` | `password123` | USER | sarah.johnson@email.com |

**Note**: All users use the same password `password123` for testing convenience.

### User Management
| Method | Endpoint | Description | Access |
|--------|----------|-------------|---------|
| POST | `/api/users` | Create a new user | Public |
| GET | `/api/users` | Get all users | Admin |
| GET | `/api/users/{id}` | Get user by ID | Public |
| GET | `/api/users/username/{username}` | Get user by username | Public |
| GET | `/api/users/email/{email}` | Get user by email | Public |
| PUT | `/api/users/{id}` | Update user | Public |
| DELETE | `/api/users/{id}` | Delete user | Admin |
| GET | `/api/users/exists/username/{username}` | Check username availability | Public |
| GET | `/api/users/exists/email/{email}` | Check email availability | Public |

### Workout Plan Management
| Method | Endpoint | Description | Access |
|--------|----------|-------------|---------|
| POST | `/api/workout-plans/user/{userId}` | Create workout plan | Authenticated |
| GET | `/api/workout-plans` | Get all workout plans | Admin |
| GET | `/api/workout-plans/user/{userId}` | Get user's workout plans | Authenticated |
| GET | `/api/workout-plans/user/{userId}/active` | Get active workout plans | Authenticated |
| GET | `/api/workout-plans/{id}` | Get workout plan by ID | Authenticated |
| GET | `/api/workout-plans/{id}/user/{userId}` | Get user's workout plan | Authenticated |
| PUT | `/api/workout-plans/{id}/user/{userId}` | Update workout plan | Authenticated |
| DELETE | `/api/workout-plans/{id}/user/{userId}` | Delete workout plan | Authenticated |
| GET | `/api/workout-plans/user/{userId}/search` | Search workout plans | Authenticated |
| GET | `/api/workout-plans/user/{userId}/difficulty/{level}` | Get by difficulty | Authenticated |
| PATCH | `/api/workout-plans/{id}/user/{userId}/toggle-status` | Toggle status | Authenticated |

### Activity Log Management
| Method | Endpoint | Description | Access |
|--------|----------|-------------|---------|
| POST | `/api/activity-logs/user/{userId}` | Create activity log | Authenticated |
| GET | `/api/activity-logs` | Get all activity logs | Admin |
| GET | `/api/activity-logs/user/{userId}` | Get user's activity logs | Authenticated |
| GET | `/api/activity-logs/user/{userId}/date-range` | Get by date range | Authenticated |
| GET | `/api/activity-logs/user/{userId}/type/{type}` | Get by activity type | Authenticated |
| GET | `/api/activity-logs/workout-plan/{planId}` | Get by workout plan | Authenticated |
| GET | `/api/activity-logs/user/{userId}/recent` | Get recent activities | Authenticated |
| GET | `/api/activity-logs/{id}` | Get activity log by ID | Authenticated |
| GET | `/api/activity-logs/{id}/user/{userId}` | Get user's activity log | Authenticated |
| PUT | `/api/activity-logs/{id}/user/{userId}` | Update activity log | Authenticated |
| DELETE | `/api/activity-logs/{id}/user/{userId}` | Delete activity log | Authenticated |
| GET | `/api/activity-logs/user/{userId}/stats/calories` | Get total calories | Authenticated |
| GET | `/api/activity-logs/user/{userId}/stats/duration` | Get total duration | Authenticated |

## 📝 Data Models

### User
```json
{
  "id": 1,
  "username": "john_doe",
  "email": "john@example.com",
  "firstName": "John",
  "lastName": "Doe",
  "role": "USER",
  "createdAt": "2024-01-01T10:00:00",
  "updatedAt": "2024-01-01T10:00:00"
}
```

### Workout Plan
```json
{
  "id": 1,
  "planName": "Beginner Cardio",
  "description": "A beginner-friendly cardio workout plan",
  "difficultyLevel": "BEGINNER",
  "estimatedDurationMinutes": 30,
  "isActive": true,
  "createdAt": "2024-01-01T10:00:00",
  "updatedAt": "2024-01-01T10:00:00"
}
```

### Activity Log
```json
{
  "id": 1,
  "activityName": "Morning Run",
  "notes": "5K run in the park",
  "activityDate": "2024-01-01T07:00:00",
  "durationMinutes": 30,
  "caloriesBurned": 300,
  "activityType": "CARDIO",
  "createdAt": "2024-01-01T10:00:00",
  "updatedAt": "2024-01-01T10:00:00"
}
```

## 🧪 Testing

### Run Unit Tests
```bash
mvn test
```

### Run Tests with Coverage
```bash
mvn test jacoco:report
```

### Test Coverage Report
After running tests with coverage, view the report at:
`target/site/jacoco/index.html`

## 🔧 Configuration

### Application Properties
Key configuration options in `src/main/resources/application.properties`:

```properties
# Server Configuration
server.port=8080

# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/fitness_tracker
spring.datasource.username=admin
spring.datasource.password=pass@123

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# Security Configuration (removed - using database authentication)
```

## 🚀 Deployment

### Build for Production
```bash
mvn clean package -Pprod
```

### Run JAR File
```bash
java -jar target/fitness-tracker-0.0.1-SNAPSHOT.jar
```

## 📊 API Usage Examples

### 1. Create a User
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "username": "john_doe",
    "email": "john@example.com",
    "password": "password123",
    "firstName": "John",
    "lastName": "Doe"
  }'
```

### 2. Create a Workout Plan
```bash
curl -X POST http://localhost:8080/api/workout-plans/user/1 \
  -H "Content-Type: application/json" \
  -u admin:password123 \
  -d '{
    "planName": "Morning Cardio",
    "description": "30-minute cardio workout",
    "difficultyLevel": "BEGINNER",
    "estimatedDurationMinutes": 30
  }'
```

### 3. Log an Activity
```bash
curl -X POST http://localhost:8080/api/activity-logs/user/1 \
  -H "Content-Type: application/json" \
  -u admin:password123 \
  -d '{
    "activityName": "Morning Run",
    "notes": "5K run in the park",
    "activityDate": "2024-01-01T07:00:00",
    "durationMinutes": 30,
    "caloriesBurned": 300,
    "activityType": "CARDIO"
  }'
```

## 🔒 Security

- **Authentication**: Basic Authentication
- **Authorization**: Role-based access control (USER, ADMIN)
- **Password Encryption**: BCrypt password encoding
- **CORS**: Configured for cross-origin requests
- **Input Validation**: Comprehensive validation using Bean Validation

## 📈 Monitoring and Logging

- **Logging**: SLF4J with Logback
- **Log Levels**: Configurable per package
- **Health Checks**: Spring Boot Actuator endpoints
- **Metrics**: Built-in Spring Boot metrics

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🆘 Support

For support and questions:
- Create an issue in the repository
- Contact the development team
- Check the API documentation at `/swagger-ui.html`

## 🎯 Future Enhancements

- [ ] JWT Token Authentication
- [ ] OAuth2 Integration
- [ ] Real-time notifications
- [ ] Mobile app integration
- [ ] Advanced analytics and reporting
- [ ] Social features (sharing workouts)
- [ ] Integration with fitness devices
- [ ] Machine learning for personalized recommendations

---

**Happy Fitness Tracking! 🏃‍♂️💪**
