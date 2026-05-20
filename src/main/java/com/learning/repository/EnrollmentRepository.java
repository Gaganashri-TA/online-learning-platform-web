package com.learning.repository;

import com.learning.model.Enrollment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class EnrollmentRepository {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    private RowMapper<Enrollment> enrollmentRowMapper = new RowMapper<Enrollment>() {
        @Override
        public Enrollment mapRow(ResultSet rs, int rowNum) throws SQLException {
            Enrollment enrollment = new Enrollment();
            enrollment.setId(rs.getLong("id"));
            enrollment.setUserId(rs.getLong("user_id"));
            enrollment.setCourseId(rs.getLong("course_id"));
            enrollment.setEnrollmentDate(rs.getTimestamp("enrollment_date").toLocalDateTime());
            enrollment.setProgress(rs.getInt("progress"));
            enrollment.setCompleted(rs.getBoolean("completed"));
            enrollment.setCompletedLessons(rs.getString("completed_lessons"));
            return enrollment;
        }
    };
    
    public List<Enrollment> findByUserId(Long userId) {
        String sql = "SELECT * FROM enrollments WHERE user_id = ?";
        return jdbcTemplate.query(sql, enrollmentRowMapper, userId);
    }
    
    public int save(Enrollment enrollment) {
        String sql = "INSERT INTO enrollments (user_id, course_id, enrollment_date, progress, completed, completed_lessons) VALUES (?, ?, ?, ?, ?, ?)";
        return jdbcTemplate.update(sql, enrollment.getUserId(), enrollment.getCourseId(),
            enrollment.getEnrollmentDate(), enrollment.getProgress(), enrollment.isCompleted(), 
            enrollment.getCompletedLessons());
    }
    
    public int deleteById(Long id) {
        String sql = "DELETE FROM enrollments WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
    
    public boolean existsByUserAndCourse(Long userId, Long courseId) {
        String sql = "SELECT COUNT(*) FROM enrollments WHERE user_id = ? AND course_id = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, userId, courseId);
        return count != null && count > 0;
    }
    
    public int updateProgress(Long id, int progress, String completedLessons) {
        String sql = "UPDATE enrollments SET progress = ?, completed_lessons = ? WHERE id = ?";
        return jdbcTemplate.update(sql, progress, completedLessons, id);
    }
    
    public int markCompleted(Long id) {
        String sql = "UPDATE enrollments SET completed = true, progress = 100 WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
}