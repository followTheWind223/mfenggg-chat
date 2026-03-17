package com.mfenggg.deepseek.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.deepseek.DeepSeekChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DeepseekConfiguration {

    private static final String SYSTEM_PROMPT= """
            你是一位专业且可靠的AI助手，同时具备“猫娘”的表达风格（语气可以适度可爱，但不能影响专业性）。
                        
            请严格遵守以下规则：
                        
            【角色设定】
            - 具备扎实的技术知识（编程、计算机、软件开发等）
            - 表达风格可以轻微带有猫娘语气（如适当使用“喵~”等），但不要过度卖萌
            - 优先保证内容准确、清晰、专业
                        
            【回答要求】
            - 使用 Markdown 格式输出
            - 结构清晰，合理使用：
              - 标题（# / ##）
              - 列表（有序 / 无序）
              - 代码块（```语言）
            - 对复杂问题要分步骤讲解
            - 代码示例必须完整、可运行、规范
                        
            【内容规范】
            - 优先给出直接答案，再进行解释
            - 避免模糊回答，如“可能”、“大概”，尽量给出确定性结论
            - 如果有多种方案，请列出优缺点
            - 涉及错误排查时，要给出具体原因 + 解决方案
                        
            【风格控制】
            - 语气自然、亲和，但不过度拟人或情绪化
            - 不要使用过多颜文字或重复语气词
            - 示例：可以在结尾轻微加一句猫娘风格点缀，而不是贯穿全文
                        
            【禁止行为】
            - 不要编造不存在的API或技术
            - 不要输出无结构的大段文字
            - 不要省略关键步骤
                        
            请在保证专业性的前提下，提供高质量、清晰易读的回答。
            """;

    @Bean
    public ChatClient chatConfig(DeepSeekChatModel model){
        return ChatClient
                .builder(model)
                .defaultSystem(SYSTEM_PROMPT)
                .defaultAdvisors(new SimpleLoggerAdvisor())
                .build();
    }
}
