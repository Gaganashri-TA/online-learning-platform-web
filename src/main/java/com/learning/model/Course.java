package com.learning.model;

public class Course {
    private Long id;
    private String title;
    private String description;
    private String instructor;
    private int duration;
    private String level;
    private String category;
    private String imageUrl;
    private int price;
    
    public Course() {}
    
    public Course(Long id, String title, String description, String instructor, 
                  int duration, String level, String category, String imageUrl, int price) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.instructor = instructor;
        this.duration = duration;
        this.level = level;
        this.category = category;
        this.imageUrl = imageUrl;
        this.price = price;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getInstructor() { return instructor; }
    public void setInstructor(String instructor) { this.instructor = instructor; }
    
    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }
    
    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    
    public int getPrice() { return price; }
    public void setPrice(int price) { this.price = price; }
}