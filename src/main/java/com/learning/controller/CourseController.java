package com.learning.controller;

import com.learning.model.Course;
import com.learning.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
public class CourseController {
    
    @Autowired
    private CourseService courseService;
    
    @GetMapping("/")
    public String home(Model model) {
        List<Course> featuredCourses = courseService.getAllCourses();
        if (featuredCourses.size() > 3) {
            featuredCourses = featuredCourses.subList(0, 3);
        }
        model.addAttribute("featuredCourses", featuredCourses);
        return "index";
    }
    
    @GetMapping("/courses")
    public String getAllCourses(@RequestParam(required = false) String search,
                                @RequestParam(required = false) String category,
                                Model model) {
        List<Course> courses;
        if (search != null && !search.isEmpty()) {
            courses = courseService.searchCourses(search);
            model.addAttribute("searchKeyword", search);
        } else if (category != null && !category.equals("all")) {
            courses = courseService.filterByCategory(category);
            model.addAttribute("selectedCategory", category);
        } else {
            courses = courseService.getAllCourses();
        }
        model.addAttribute("courses", courses);
        return "courses";
    }
    
    @GetMapping("/courses/{id}")
    public String getCourseDetails(@PathVariable Long id, Model model, HttpSession session) {
        Course course = courseService.getCourseById(id);
        model.addAttribute("course", course);
        
        Long userId = (Long) session.getAttribute("userId");
        if (userId != null) {
            model.addAttribute("isLoggedIn", true);
        }
        return "course-detail";
    }
}