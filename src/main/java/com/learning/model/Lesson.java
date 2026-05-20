package com.learning.model;

public class Lesson {
    private Long id;
    private String title;
    private String content;
    private int orderNumber;
    private Long courseId;
    
    public Lesson() {}
    
    public Lesson(Long id, String title, String content, int orderNumber, Long courseId) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.orderNumber = orderNumber;
        this.courseId = courseId;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    
    public int getOrderNumber() { return orderNumber; }
    public void setOrderNumber(int orderNumber) { this.orderNumber = orderNumber; }
    
    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }
}