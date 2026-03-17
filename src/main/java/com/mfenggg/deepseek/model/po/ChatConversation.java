package com.mfenggg.deepseek.model.po;

import com.baomidou.mybatisplus.annotation.TableName;
import com.mfenggg.deepseek.common.BaseEntity;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("chat_conversation")
//会话接口--存储会话
public class ChatConversation extends BaseEntity {
    private Long userId;
    private String title;
    private String model;
    private LocalDateTime lastMessageTime;
}
