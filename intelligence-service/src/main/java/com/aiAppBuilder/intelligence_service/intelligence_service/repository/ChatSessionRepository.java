package com.aiAppBuilder.intelligence_service.intelligence_service.repository;

import com.aiAppBuilder.intelligence_service.intelligence_service.entity.ChatSession;
import com.aiAppBuilder.intelligence_service.intelligence_service.entity.ChatSessionId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatSessionRepository extends JpaRepository<ChatSession, ChatSessionId> {
}
