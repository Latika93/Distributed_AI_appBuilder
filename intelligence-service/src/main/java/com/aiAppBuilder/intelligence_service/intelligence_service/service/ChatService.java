package com.aiAppBuilder.intelligence_service.intelligence_service.service;

import com.aiAppBuilder.intelligence_service.intelligence_service.dto.chat.ChatResponse;

import java.util.List;

public interface ChatService {

    List<ChatResponse> getProjectChatHistory(Long projectId);
}
