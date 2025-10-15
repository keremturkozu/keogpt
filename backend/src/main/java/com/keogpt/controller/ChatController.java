package com.keogpt.controller;

import com.keogpt.dto.ChatRequest;
import com.keogpt.dto.ChatResponse;
import com.keogpt.model.Conversation;
import com.keogpt.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "http://localhost:3000")
public class ChatController {
    
    @Autowired
    private ChatService chatService;
    
    @PostMapping("/send")
    public ResponseEntity<ChatResponse> sendMessage(@RequestBody ChatRequest request) {
        ChatResponse response = chatService.processMessage(request);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/conversations")
    public ResponseEntity<List<Conversation>> getConversations(@RequestParam String userId) {
        List<Conversation> conversations = chatService.getUserConversations(userId);
        return ResponseEntity.ok(conversations);
    }
    
    @GetMapping("/conversation/{conversationId}")
    public ResponseEntity<Conversation> getConversation(
            @PathVariable String conversationId,
            @RequestParam String userId) {
        Conversation conversation = chatService.getConversation(conversationId, userId);
        if (conversation != null) {
            return ResponseEntity.ok(conversation);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PostMapping("/new")
    public ResponseEntity<Conversation> createNewConversation(@RequestParam String userId) {
        Conversation conversation = chatService.createNewConversation(userId);
        return ResponseEntity.ok(conversation);
    }
}
