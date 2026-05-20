package com.learning.controller;

import com.learning.model.Course;
import com.learning.model.Enrollment;
import com.learning.service.CourseService;
import com.learning.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;

@Controller
public class EnrollmentController {
    
    @Autowired
    private EnrollmentService enrollmentService;
    
    @Autowired
    private CourseService courseService;
    
    @GetMapping("/my-courses")
    public String getMyCourses(Model model, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }
        
        List<Enrollment> enrollments = enrollmentService.getUserEnrollments(userId);
        List<Course> enrolledCourses = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            Course course = courseService.getCourseById(enrollment.getCourseId());
            if (course != null) {
                enrolledCourses.add(course);
            }
        }
        
        model.addAttribute("enrolledCourses", enrolledCourses);
        model.addAttribute("enrollments", enrollments);
        return "my-courses";
    }
    
    @PostMapping("/enroll")
    public String enrollCourse(@RequestParam Long courseId, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }
        
        enrollmentService.enrollCourse(userId, courseId);
        return "redirect:/my-courses";
    }
    
    @PostMapping("/remove-enrollment")
    public String removeEnrollment(@RequestParam Long enrollmentId) {
        enrollmentService.removeEnrollment(enrollmentId);
        return "redirect:/my-courses";
    }
    
    @PostMapping("/update-progress")
    @ResponseBody
    public String updateProgress(@RequestParam Long enrollmentId, 
                                 @RequestParam int progress, 
                                 @RequestParam String completedLessons) {
        enrollmentService.updateProgress(enrollmentId, progress, completedLessons);
        return "success";
    }
    
    @PostMapping("/complete-course")
    public String completeCourse(@RequestParam Long enrollmentId) {
        enrollmentService.completeCourse(enrollmentId);
        return "redirect:/my-courses";
    }
}