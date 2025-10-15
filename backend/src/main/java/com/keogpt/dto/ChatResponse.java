package com.keogpt.dto;

import java.util.List;

public class ChatResponse {
    private String response;
    private String conversationId;
    private List<MessageDto> messages;
    private boolean success;
    private String error;
    
    // Constructors
    public ChatResponse() {}
    
    public ChatResponse(String response, String conversationId) {
        this.response = response;
        this.conversationId = conversationId;
        this.success = true;
    }
    
    public ChatResponse(String error) {
        this.error = error;
        this.success = false;
    }
    
    // Getters and Setters
    public String getResponse() {
        return response;
    }
    
    public void setResponse(String response) {
        this.response = response;
    }
    
    public String getConversationId() {
        return conversationId;
    }
    
    public void setConversationId(String conversationId) {
        this.conversationId = conversationId;
    }
    
    public List<MessageDto> getMessages() {
        return messages;
    }
    
    public void setMessages(List<MessageDto> messages) {
        this.messages = messages;
    }
    
    public boolean isSuccess() {
        return success;
    }
    
    public void setSuccess(boolean success) {
        this.success = success;
    }
    
    public String getError() {
        return error;
    }
    
    public void setError(String error) {
        this.error = error;
    }
}
