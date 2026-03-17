package com.mfenggg.deepseek.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.mfenggg.deepseek.common.BaseResponse;
import com.mfenggg.deepseek.mapper.ChatMemoryMapper;
import com.mfenggg.deepseek.model.dto.ChatDto;
import com.mfenggg.deepseek.model.po.ChatMemory;
import com.mfenggg.deepseek.model.vo.ChatVo;
import com.mfenggg.deepseek.service.ChatMemoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@RequiredArgsConstructor
public class ChatMemoryServiceImpl implements ChatMemoryService {

    private final ChatMemoryMapper chatMemoryMapper;

    @Override
    public void createMemory(ChatDto chatDto,int totalToken,String content) {
        ChatMemory memory = new ChatMemory();

        memory.setConversationId(chatDto.getChatConversationId());
        memory.setPrompt(chatDto.getPrompt());
        memory.setContent(content);
        memory.setTotalToken(totalToken);

        chatMemoryMapper.insert(memory);
    }

    @Override
    public List<ChatMemory> getConversationHistory(Long conversationId) {
        return chatMemoryMapper.selectList(
                new LambdaQueryWrapper<ChatMemory>()
                        .eq(ChatMemory::getConversationId, conversationId)
                        .orderByAsc(ChatMemory::getCreateTime)
                        .last("limit 10")
        );
    }

    @Override
    public BaseResponse<List<ChatVo>> returnHistorys(Long conversationId) {
        // 1️⃣ 参数校验
        if (conversationId == null) {
            return BaseResponse.error("会话ID不能为空");
        }

        // 2️⃣ 查询聊天记录（按时间正序，保证对话顺序）
        List<ChatMemory> list = chatMemoryMapper.selectList(
                new LambdaQueryWrapper<ChatMemory>()
                        .eq(ChatMemory::getConversationId, conversationId)
                        .orderByAsc(ChatMemory::getCreateTime)
        );

        // 3️⃣ 判空
        if (list == null || list.isEmpty()) {
            return BaseResponse.success(List.of());
        }

        // 4️⃣ 转 VO
        List<ChatVo> result = list.stream().map(item -> {
            ChatVo vo = new ChatVo();
            vo.setMemoryId(item.getId());
            vo.setConversationId(item.getConversationId());
            vo.setPrompt(item.getPrompt());
            vo.setContent(item.getContent());
            vo.setCreateTime(item.getCreateTime());
            return vo;
        }).toList();

        // 5️⃣ 返回
        return BaseResponse.success(result);
    }
}
