package com.keogpt.dto;

import java.util.List;

public class ChatRequest {
    private String message;
    private String conversationId;
    private List<MessageDto> history;
    
    // Constructors
    public ChatRequest() {}
    
    public ChatRequest(String message) {
        this.message = message;
    }
    
    // Getters and Setters
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public String getConversationId() {
        return conversationId;
    }
    
    public void setConversationId(String conversationId) {
        this.conversationId = conversationId;
    }
    
    public List<MessageDto> getHistory() {
        return history;
    }
    
    public void setHistory(List<MessageDto> history) {
        this.history = history;
    }
}
