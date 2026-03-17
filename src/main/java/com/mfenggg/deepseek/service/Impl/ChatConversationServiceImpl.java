package com.mfenggg.deepseek.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.mfenggg.deepseek.mapper.ChatConversationMapper;
import com.mfenggg.deepseek.model.dto.ChatDto;
import com.mfenggg.deepseek.model.po.ChatConversation;
import com.mfenggg.deepseek.model.vo.ChatConversationVo;
import com.mfenggg.deepseek.service.AiTitleService;
import com.mfenggg.deepseek.service.ChatConversationService;
import com.mfenggg.deepseek.utils.ChatUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatConversationServiceImpl implements ChatConversationService{

    private final ChatConversationMapper chatConversationMapper;
    private final AiTitleService aiTitleService;

    //创建会话接口
    @Override
    public ChatConversationVo createConversation(ChatDto chatDto) {
        ChatConversationVo chatConversationVo = new ChatConversationVo();

        //防止重复创建
        if(chatDto.getChatConversationId() != null){
            chatConversationVo.setChatConversationId(chatDto.getChatConversationId());
            return chatConversationVo;
        }
        // 1 插入会话
        ChatConversation conversation = new ChatConversation();
        conversation.setUserId(chatDto.getUserId());
        conversation.setTitle("新对话");

        chatConversationMapper.insert(conversation);

        // 2 设置返回值
        chatConversationVo.setChatConversationId(conversation.getId());

        // 2 异步生成标题
        aiTitleService.generateTitle(conversation.getId(), chatDto.getPrompt());
        return chatConversationVo;
    }

    // 验证是否存在会话
    @Override
    public Boolean hasConversation(Long conversationId) {
        return chatConversationMapper.selectById(conversationId) != null;
    }

    @Override
    public List<ChatConversationVo> listConversations(Long userId) {
        //查询该用户所有会话（按更新时间倒序）
        List<ChatConversation> list = chatConversationMapper.selectList(
                new LambdaQueryWrapper<ChatConversation>()
                        .eq(ChatConversation::getUserId, userId)
                        .orderByDesc(ChatConversation::getUpdateTime)
        );

        //判空
        if (list == null || list.isEmpty()) {
            return List.of();
        }

        //转 VO
        return list.stream().map(item -> {
            ChatConversationVo vo = new ChatConversationVo();
            vo.setId(item.getId());
            vo.setTitle(item.getTitle());
            vo.setUpdateTime(item.getUpdateTime());
            return vo;
        }).toList();
    }
}
