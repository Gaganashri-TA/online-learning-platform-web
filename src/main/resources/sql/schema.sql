-- Create database
CREATE DATABASE IF NOT EXISTS learning_platform;
USE learning_platform;

-- Courses table
CREATE TABLE IF NOT EXISTS courses (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    description TEXT,
    instructor VARCHAR(100),
    duration INT,
    level VARCHAR(50),
    category VARCHAR(100),
    image_url VARCHAR(500),
    price INT DEFAULT 0
);

-- Enrollments table
CREATE TABLE IF NOT EXISTS enrollments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    course_id BIGINT NOT NULL,
    enrollment_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    progress INT DEFAULT 0,
    completed BOOLEAN DEFAULT FALSE,
    completed_lessons TEXT,
    FOREIGN KEY (course_id) REFERENCES courses(id)
);

-- Insert sample courses
INSERT INTO courses (title, description, instructor, duration, level, category, image_url, price) VALUES
('Java Masterclass: From Beginner to Expert', 'Complete Java programming course covering OOP, Collections, Multithreading, and more. Build real-world applications.', 'Dr. Rajesh Kumar', 40, 'Beginner', 'Programming', 'https://via.placeholder.com/400x250/6366f1/white?text=Java+Course', 0),
('Spring Boot & Microservices', 'Learn Spring Boot, Spring MVC, REST APIs, and microservices architecture with hands-on projects.', 'Priya Sharma', 35, 'Intermediate', 'Web Development', 'https://via.placeholder.com/400x250/10b981/white?text=Spring+Course', 49),
('Python for Data Science', 'Master Python, Pandas, NumPy, and Matplotlib for data analysis and visualization.', 'Dr. Anjali Mehta', 30, 'Beginner', 'Data Science', 'https://via.placeholder.com/400x250/6366f1/white?text=Python+Course', 0),
('React - The Complete Guide', 'Build modern web applications with React, Hooks, Redux, and Next.js.', 'Vikram Singh', 45, 'Intermediate', 'Web Development', 'https://via.placeholder.com/400x250/10b981/white?text=React+Course', 59),
('DevOps with Docker & Kubernetes', 'Learn containerization, orchestration, and CI/CD pipelines.', 'Neha Gupta', 28, 'Advanced', 'DevOps', 'https://via.placeholder.com/400x250/6366f1/white?text=DevOps+Course', 79),
('SQL and Database Design', 'Master SQL queries, joins, indexing, and database normalization.', 'Rahul Verma', 25, 'Beginner', 'Programming', 'https://via.placeholder.com/400x250/10b981/white?text=SQL+Course', 0);