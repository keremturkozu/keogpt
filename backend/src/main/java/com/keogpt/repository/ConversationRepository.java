package com.keogpt.repository;

import com.keogpt.model.Conversation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ConversationRepository extends MongoRepository<Conversation, String> {
    
    List<Conversation> findByUserIdOrderByUpdatedAtDesc(String userId);
    
    Optional<Conversation> findByUserIdAndId(String userId, String id);
}
