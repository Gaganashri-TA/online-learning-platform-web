package com.learning.repository;

import com.learning.model.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class CourseRepository {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    private RowMapper<Course> courseRowMapper = new RowMapper<Course>() {
        @Override
        public Course mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Course(
                rs.getLong("id"),
                rs.getString("title"),
                rs.getString("description"),
                rs.getString("instructor"),
                rs.getInt("duration"),
                rs.getString("level"),
                rs.getString("category"),
                rs.getString("image_url"),
                rs.getInt("price")
            );
        }
    };
    
    public List<Course> findAll() {
        String sql = "SELECT * FROM courses";
        return jdbcTemplate.query(sql, courseRowMapper);
    }
    
    public Course findById(Long id) {
        String sql = "SELECT * FROM courses WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, courseRowMapper, id);
    }
    
    public List<Course> searchByTitle(String keyword) {
        String sql = "SELECT * FROM courses WHERE title LIKE ?";
        return jdbcTemplate.query(sql, courseRowMapper, "%" + keyword + "%");
    }
    
    public List<Course> findByCategory(String category) {
        String sql = "SELECT * FROM courses WHERE category = ?";
        return jdbcTemplate.query(sql, courseRowMapper, category);
    }
}