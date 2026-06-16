package com.aiAppBuilder.intelligence_service.intelligence_service.dto.chat;


import com.aiAppBuilder.common_lib.common_lib.enums.ChatEventType;

public record ChatEventResponse(
        Long id,
        ChatEventType type,
        Integer sequenceOrder,
        String content,
        String filePath,
        String metadata
) {
}