package com.keogpt.service;

import com.keogpt.dto.ChatRequest;
import com.keogpt.dto.ChatResponse;
import com.keogpt.model.Conversation;
import com.keogpt.model.Message;
import com.keogpt.repository.ConversationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ChatService {
    
    @Autowired(required = false)
    private ConversationRepository conversationRepository;
    
    @Value("${openai.api.key}")
    private String openaiApiKey;
    
    @Value("${openai.api.url}")
    private String openaiApiUrl;
    
    private final WebClient webClient;
    
    // In-memory storage for demo purposes
    private final Map<String, Conversation> conversations = new ConcurrentHashMap<>();
    private final Map<String, List<Conversation>> userConversations = new ConcurrentHashMap<>();
    
    public ChatService() {
        this.webClient = WebClient.builder().build();
    }
    
    public ChatResponse processMessage(ChatRequest request) {
        try {
            // Get or create conversation
            Conversation conversation = getOrCreateConversation(request.getConversationId(), "default-user");
            
            // Add user message
            Message userMessage = new Message(request.getMessage(), "user");
            userMessage.setId(UUID.randomUUID().toString());
            
            if (conversation.getMessages() == null) {
                conversation.setMessages(new ArrayList<>());
            }
            conversation.getMessages().add(userMessage);
            
            // Get AI response
            String aiResponse = getAIResponse(conversation.getMessages());
            
            // Add AI message
            Message aiMessage = new Message(aiResponse, "assistant");
            aiMessage.setId(UUID.randomUUID().toString());
            conversation.getMessages().add(aiMessage);
            
            // Save conversation
            if (conversationRepository != null) {
                conversationRepository.save(conversation);
            } else {
                // Use in-memory storage
                conversations.put(conversation.getId(), conversation);
                userConversations.computeIfAbsent("default-user", k -> new ArrayList<>()).add(conversation);
            }
            
            return new ChatResponse(aiResponse, conversation.getId());
            
        } catch (Exception e) {
            return new ChatResponse("Error processing message: " + e.getMessage());
        }
    }
    
    private Conversation getOrCreateConversation(String conversationId, String userId) {
        if (conversationId != null && !conversationId.isEmpty()) {
            if (conversationRepository != null) {
                Optional<Conversation> existing = conversationRepository.findByUserIdAndId(userId, conversationId);
                if (existing.isPresent()) {
                    return existing.get();
                }
            } else {
                // Use in-memory storage
                Conversation existing = conversations.get(conversationId);
                if (existing != null) {
                    return existing;
                }
            }
        }
        return createNewConversation(userId);
    }
    
    public Conversation createNewConversation(String userId) {
        Conversation conversation = new Conversation(userId, "New Chat");
        if (conversationRepository != null) {
            return conversationRepository.save(conversation);
        } else {
            // Use in-memory storage
            conversations.put(conversation.getId(), conversation);
            userConversations.computeIfAbsent(userId, k -> new ArrayList<>()).add(conversation);
            return conversation;
        }
    }
    
    private String getAIResponse(List<Message> messages) {
        try {
            // Prepare messages for OpenAI API
            List<OpenAIRequest.OpenAIMessage> openAIMessages = new ArrayList<>();
            for (Message message : messages) {
                openAIMessages.add(new OpenAIRequest.OpenAIMessage(message.getRole(), message.getContent()));
            }
            
            OpenAIRequest request = new OpenAIRequest();
            request.setModel("gpt-3.5-turbo");
            request.setMessages(openAIMessages);
            request.setMaxTokens(1000);
            request.setTemperature(0.7);
            
            OpenAIResponse response = webClient.post()
                    .uri(openaiApiUrl)
                    .header("Authorization", "Bearer " + openaiApiKey)
                    .header("Content-Type", "application/json")
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(OpenAIResponse.class)
                    .block();
            
            if (response != null && response.getChoices() != null && !response.getChoices().isEmpty()) {
                return response.getChoices().get(0).getMessage().getContent();
            }
            
            return "Sorry, I couldn't generate a response at the moment.";
            
        } catch (Exception e) {
            return "I'm having trouble connecting to the AI service. Please try again later.";
        }
    }
    
    public List<Conversation> getUserConversations(String userId) {
        if (conversationRepository != null) {
            return conversationRepository.findByUserIdOrderByUpdatedAtDesc(userId);
        } else {
            // Use in-memory storage
            return userConversations.getOrDefault(userId, new ArrayList<>());
        }
    }
    
    public Conversation getConversation(String conversationId, String userId) {
        if (conversationRepository != null) {
            Optional<Conversation> conversation = conversationRepository.findByUserIdAndId(userId, conversationId);
            return conversation.orElse(null);
        } else {
            // Use in-memory storage
            return conversations.get(conversationId);
        }
    }
}
