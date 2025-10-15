package com.keogpt.dto;

import java.time.LocalDateTime;

public class MessageDto {
    private String id;
    private String content;
    private String role;
    private LocalDateTime timestamp;
    
    // Constructors
    public MessageDto() {}
    
    public MessageDto(String content, String role) {
        this.content = content;
        this.role = role;
        this.timestamp = LocalDateTime.now();
    }
    
    // Getters and Setters
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
    }
    
    public String getRole() {
        return role;
    }
    
    public void setRole(String role) {
        this.role = role;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
