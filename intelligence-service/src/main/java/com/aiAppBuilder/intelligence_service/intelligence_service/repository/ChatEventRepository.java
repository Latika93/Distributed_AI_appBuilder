package com.aiAppBuilder.intelligence_service.intelligence_service.repository;

import com.aiAppBuilder.intelligence_service.intelligence_service.entity.ChatEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatEventRepository extends JpaRepository<ChatEvent, Long> {
}
