package com.learning.service;

import com.learning.model.Course;
import com.learning.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CourseService {
    
    @Autowired
    private CourseRepository courseRepository;
    
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }
    
    public Course getCourseById(Long id) {
        return courseRepository.findById(id);
    }
    
    public List<Course> searchCourses(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllCourses();
        }
        return courseRepository.searchByTitle(keyword);
    }
    
    public List<Course> filterByCategory(String category) {
        if (category == null || category.equals("all")) {
            return getAllCourses();
        }
        return courseRepository.findByCategory(category);
    }
}