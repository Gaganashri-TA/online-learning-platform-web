package com.learning.service;

import com.learning.model.Enrollment;
import com.learning.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EnrollmentService {
    
    @Autowired
    private EnrollmentRepository enrollmentRepository;
    
    public List<Enrollment> getUserEnrollments(Long userId) {
        return enrollmentRepository.findByUserId(userId);
    }
    
    public boolean enrollCourse(Long userId, Long courseId) {
        if (enrollmentRepository.existsByUserAndCourse(userId, courseId)) {
            return false;
        }
        Enrollment enrollment = new Enrollment(userId, courseId);
        enrollmentRepository.save(enrollment);
        return true;
    }
    
    public boolean removeEnrollment(Long enrollmentId) {
        return enrollmentRepository.deleteById(enrollmentId) > 0;
    }
    
    public void updateProgress(Long enrollmentId, int progress, String completedLessons) {
        enrollmentRepository.updateProgress(enrollmentId, progress, completedLessons);
    }
    
    public boolean completeCourse(Long enrollmentId) {
        return enrollmentRepository.markCompleted(enrollmentId) > 0;
    }
}