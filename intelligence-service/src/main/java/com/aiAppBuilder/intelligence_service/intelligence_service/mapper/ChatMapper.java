package com.aiAppBuilder.intelligence_service.intelligence_service.mapper;

import com.aiAppBuilder.intelligence_service.intelligence_service.dto.chat.ChatResponse;
import com.aiAppBuilder.intelligence_service.intelligence_service.entity.ChatMessage;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ChatMapper {

    List<ChatResponse> fromListOfChatMessage(List<ChatMessage> chatMessageList);
}
