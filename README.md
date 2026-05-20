# Online Learning Platform

## Full Stack Java Project using Spring MVC and JDBC

[Visit-site](https://gaganashri-ta.github.io/online-learning-platform-web/)

### Features Implemented

#### Beginner Scope ✅
- Homepage with featured courses
- Course listing page with search and filter
- Individual course detail page
- Enroll button to add courses to "My Courses"

#### Intermediate Scope ✅
- "My Courses" dashboard showing enrolled courses
- Progress tracking with percentage completion
- Lesson completion simulation with checkboxes
- Responsive design for mobile and desktop
- LocalStorage to persist lesson progress

#### Advanced Enhancements ✅
- User login/signup (mock authentication)
- Certificate generation after course completion
- Form validation on registration

### API Endpoints

| Method | Endpoint | Purpose |
|--------|----------|---------|
| GET | `/courses` | Fetch all courses |
| GET | `/courses/{id}` | Fetch course details |
| POST | `/enroll` | Add course to cart |
| GET | `/my-courses` | Get user's enrolled courses |
| POST | `/remove-enrollment` | Remove course from cart |
| POST | `/update-progress` | Update lesson progress |

### Tech Stack

| Layer | Technology |
|-------|------------|
| Frontend | HTML, CSS, JavaScript |
| Backend | Java, Spring MVC |
| Database | JDBC with MySQL |
| Templating | Thymeleaf |
| Build Tool | Maven |

### Setup Instructions

#### 1. Prerequisites
- Java 11 or higher
- MySQL Server
- Maven

#### 2. Database Setup
```bash
mysql -u root -p < src/main/resources/sql/schema.sql
```

#### 3. Update Database Credentials
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/learning_platform
spring.datasource.username=root
spring.datasource.password=yourpassword
```

#### 4. Run the Application
```bash
mvn spring-boot:run
```

#### 5. Access
Open browser and go to: `http://localhost:8080`

### Default Users
Register a new account or use any credentials (mock authentication)

### Project Structure
```
online-learning-platform/
├── src/main/java/com/learning/
│   ├── controller/
│   ├── model/
│   ├── service/
│   └── repository/
├── src/main/resources/
│   ├── static/css/
│   ├── static/js/
│   ├── templates/
│   └── sql/
└── pom.xml
```

### License
MIT
