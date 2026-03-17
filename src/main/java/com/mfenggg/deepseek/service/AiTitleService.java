package com.mfenggg.deepseek.service;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.mfenggg.deepseek.mapper.ChatConversationMapper;
import com.mfenggg.deepseek.model.po.ChatConversation;
import com.mfenggg.deepseek.utils.ChatUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AiTitleService {
    private final ChatConversationMapper chatConversationMapper;
    private final ChatUtil chatUtil;

    @Async
    public void generateTitle(Long conversationId, String question){

        // 调用AI生成标题
        String title = chatUtil.generateTitle(question);

        // MyBatis-Plus 更新
        chatConversationMapper.update(
                null,
                new LambdaUpdateWrapper<ChatConversation>()
                        .eq(ChatConversation::getId, conversationId)
                        .set(ChatConversation::getTitle, title)
        );
    }

}
