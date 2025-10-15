package com.keogpt.service;

import java.util.List;

public class OpenAIResponse {
    private List<Choice> choices;
    private String error;
    
    // Constructors
    public OpenAIResponse() {}
    
    // Getters and Setters
    public List<Choice> getChoices() {
        return choices;
    }
    
    public void setChoices(List<Choice> choices) {
        this.choices = choices;
    }
    
    public String getError() {
        return error;
    }
    
    public void setError(String error) {
        this.error = error;
    }
    
    public static class Choice {
        private Message message;
        
        public Message getMessage() {
            return message;
        }
        
        public void setMessage(Message message) {
            this.message = message;
        }
        
        public static class Message {
            private String content;
            
            public String getContent() {
                return content;
            }
            
            public void setContent(String content) {
                this.content = content;
            }
        }
    }
}
