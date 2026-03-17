package com.mfenggg.deepseek.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mfenggg.deepseek.model.po.ChatConversation;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ChatConversationMapper extends BaseMapper<ChatConversation> {
}
