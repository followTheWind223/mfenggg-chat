package com.mfenggg.deepseek.model.dto;

import lombok.Data;

@Data
public class ChatDto{
    private Long userId;
    private String prompt;
    private Long chatConversationId;
    private String title;
    private String model;
}
