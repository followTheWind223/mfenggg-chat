package com.mfenggg.deepseek.model.vo;

import com.mfenggg.deepseek.common.BaseEntity;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ChatVo{
    private Long memoryId;
    private Long conversationId;
    private String content;
    private String prompt;
    private LocalDateTime createTime;
}
