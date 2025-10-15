package com.keogpt.service;

import java.util.List;

public class OpenAIRequest {
    private String model;
    private List<OpenAIMessage> messages;
    private int maxTokens;
    private double temperature;
    
    // Constructors
    public OpenAIRequest() {}
    
    // Getters and Setters
    public String getModel() {
        return model;
    }
    
    public void setModel(String model) {
        this.model = model;
    }
    
    public List<OpenAIMessage> getMessages() {
        return messages;
    }
    
    public void setMessages(List<OpenAIMessage> messages) {
        this.messages = messages;
    }
    
    public int getMaxTokens() {
        return maxTokens;
    }
    
    public void setMaxTokens(int maxTokens) {
        this.maxTokens = maxTokens;
    }
    
    public double getTemperature() {
        return temperature;
    }
    
    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }
    
    public static class OpenAIMessage {
        private String role;
        private String content;
        
        public OpenAIMessage() {}
        
        public OpenAIMessage(String role, String content) {
            this.role = role;
            this.content = content;
        }
        
        public String getRole() {
            return role;
        }
        
        public void setRole(String role) {
            this.role = role;
        }
        
        public String getContent() {
            return content;
        }
        
        public void setContent(String content) {
            this.content = content;
        }
    }
}
