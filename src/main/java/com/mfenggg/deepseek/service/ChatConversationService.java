package com.mfenggg.deepseek.service;

import com.mfenggg.deepseek.model.dto.ChatDto;
import com.mfenggg.deepseek.model.vo.ChatConversationVo;

import java.util.List;

public interface ChatConversationService {
    public ChatConversationVo createConversation(ChatDto chatDto);

    public Boolean hasConversation(Long conversationId);

    List<ChatConversationVo> listConversations(Long userId);
}
