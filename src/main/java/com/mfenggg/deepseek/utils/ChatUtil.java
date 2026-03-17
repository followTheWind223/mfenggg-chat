package com.mfenggg.deepseek.utils;

import com.mfenggg.deepseek.model.po.ChatMemory;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

//AI工具类
@Component
@RequiredArgsConstructor
public class ChatUtil {
    private final ChatClient chatClient;

    private static final String SYSTEM_PROMPT = """
        你是一个对话标题生成助手。
        
        根据用户的问题生成一个简短标题。
        
        规则：
        1. 不超过12个字
        2. 不要解释
        3. 不要加引号
        4. 只返回标题
        """;

    //通过ai总结会话标题
    public String generateTitle(String question){

        return chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .user(question)
                .call()
                .content();
    }

    public static List<Message> buildMessages(List<ChatMemory> history,String prompt){
        List<Message> messages = new ArrayList<>();

        if (history != null && !history.isEmpty()) {
            for (ChatMemory m : history) {
                // 用户消息
                if (m.getPrompt() != null) {
                    messages.add(new UserMessage(m.getPrompt()));
                }
                // AI回复
                if (m.getContent() != null) {
                    messages.add(new AssistantMessage(m.getContent()));
                }
            }
        }

        // 当前用户输入（必须放最后）
        messages.add(new UserMessage(prompt));

        return messages;
    }

}
