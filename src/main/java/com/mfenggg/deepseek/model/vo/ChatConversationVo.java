package com.mfenggg.deepseek.model.vo;

import com.mfenggg.deepseek.common.BaseEntity;
import lombok.Data;

@Data
public class ChatConversationVo extends BaseEntity {
    private Long chatConversationId;
    private String title;
}
