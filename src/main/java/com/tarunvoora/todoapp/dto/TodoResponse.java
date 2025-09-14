package com.tarunvoora.todoapp.dto;

import java.time.OffsetDateTime;

public class TodoResponse {
    private Long id;
    private String title;
    private String description;
    private boolean completed;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    // getters and setters
    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }
    public String getTitle(){ return title; }
    public void setTitle(String title){ this.title = title; }
    public String getDescription(){ return description; }
    public void setDescription(String description){ this.description = description; }
    public boolean isCompleted(){ return completed; }
    public void setCompleted(boolean completed){ this.completed = completed; }
    public OffsetDateTime getCreatedAt(){ return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt){ this.createdAt = createdAt; }
    public OffsetDateTime getUpdatedAt(){ return updatedAt; }
    public void setUpdatedAt(OffsetDateTime updatedAt){ this.updatedAt = updatedAt; }
}
