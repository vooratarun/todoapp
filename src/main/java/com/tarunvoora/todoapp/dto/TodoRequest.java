package com.tarunvoora.todoapp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class TodoRequest {
    @NotBlank(message = "title is required")
    @Size(max = 200)
    private String title;

    @Size(max = 2000)
    private String description;

    private Boolean completed;

    // getters and setters
    public String getTitle(){ return title; }
    public void setTitle(String title){ this.title = title; }
    public String getDescription(){ return description; }
    public void setDescription(String description){ this.description = description; }
    public Boolean getCompleted(){ return completed; }
    public void setCompleted(Boolean completed){ this.completed = completed; }
}
