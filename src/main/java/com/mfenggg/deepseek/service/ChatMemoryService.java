package com.mfenggg.deepseek.service;

import com.mfenggg.deepseek.common.BaseResponse;
import com.mfenggg.deepseek.model.dto.ChatDto;
import com.mfenggg.deepseek.model.po.ChatMemory;
import com.mfenggg.deepseek.model.vo.ChatVo;

import java.util.List;

public interface ChatMemoryService {

    public void createMemory(ChatDto chatDto, int totalToken, String content);

    List<ChatMemory> getConversationHistory(Long conversationId);

    BaseResponse<List<ChatVo>> returnHistorys(Long conversationId);
}
