package com.example.blog.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "blogs")
public class Blog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String content;

    private String author;

    private Instant createdAt;
    private Instant updatedAt;

    public Blog() {
    	
    }

    public Blog(String title, String content, String author) {
        this.title = title;
        this.content = content;
        this.author = author;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = Instant.now();
        this.updatedAt = this.createdAt;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = Instant.now();
    }

    
    public Long getId() {
    	return id;
    	}
    public void setId(Long id) {
    	this.id = id;
    	}

    public String getTitle() {
    	return title; 
    	}
    public void setTitle(String title) {
    	this.title = title;
    	}

    public String getContent() { 
    	return content;
    	}
    public void setContent(String content) {
    	this.content = content; 
    	}

    public String getAuthor() { 
    	return author;
    	}
    public void setAuthor(String author) {
    	this.author = author;
    	}
    public Instant getCreatedAt() {
    	return createdAt; 
    	}
    public void setCreatedAt(Instant createdAt) { 
    	this.createdAt = createdAt;
    	}
    public Instant getUpdatedAt() { 
    	return updatedAt;
    	}
    public void setUpdatedAt(Instant updatedAt) {
    	this.updatedAt = updatedAt;
    	}
}
