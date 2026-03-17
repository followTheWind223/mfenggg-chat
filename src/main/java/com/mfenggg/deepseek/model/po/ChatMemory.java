package com.mfenggg.deepseek.model.po;

import com.baomidou.mybatisplus.annotation.TableName;
import com.mfenggg.deepseek.common.BaseEntity;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("chat_memory")
public class ChatMemory{
    private Long conversationId;
    private String content;
    private int totalToken;
    private String prompt;
    private LocalDateTime createTime;
    private Long id;
}
