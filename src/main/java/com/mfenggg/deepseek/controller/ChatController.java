package com.mfenggg.deepseek.controller;

import com.mfenggg.deepseek.common.BaseResponse;
import com.mfenggg.deepseek.common.TokenService;
import com.mfenggg.deepseek.model.dto.ChatDto;
import com.mfenggg.deepseek.model.po.ChatMemory;
import com.mfenggg.deepseek.model.vo.ChatVo;
import com.mfenggg.deepseek.service.ChatConversationService;
import com.mfenggg.deepseek.service.ChatMemoryService;
import com.mfenggg.deepseek.utils.ChatUtil;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import org.springframework.http.MediaType;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;


@RestController
@RequestMapping("/chat")
public class ChatController {

    @Autowired
    private ChatClient chatClient;
    @Autowired
    private TokenService tokenService;
    @Autowired
    private ChatMemoryService chatMemoryService;
    @Autowired
    private ChatConversationService chatConversationService;

    //直接输出结果
    @RequestMapping("")
    public String chat(String prompt){
        String chat= chatClient.prompt()
                .user(prompt)
                .call()
                .content();

        System.out.println("AI:"+chat);

        return chat;
    }

    //通过会话ID获取对话历史
    @GetMapping("/history")
    public BaseResponse<List<ChatVo>> history(@RequestHeader("Authorization") String token,Long conversationId){
        //获取header里面的token确认是否登录
        if (tokenService.getUserIdByToken(token) == null) {
            throw new RuntimeException("token无效");
        }

        return chatMemoryService.returnHistorys(conversationId);
    }



    @PostMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> streamChat(@RequestHeader("Authorization") String token,
                                   @RequestBody ChatDto chatDto) {
        //获取header里面的token确认是否登录
        chatDto.setUserId(tokenService.getUserIdByToken(token));
        if (chatDto.getUserId() == null) {
            throw new RuntimeException("token无效");
        }

        //前端传输的chatDto中含有会话id和用户id
        StringBuilder answer = new StringBuilder();
        AtomicReference<ChatResponse> lastResponse = new AtomicReference<>();

        if (chatDto.getChatConversationId()==null){
            throw new RuntimeException("无会话ID");
        }
        //验证是否为有效会话
        if (chatConversationService.hasConversation(chatDto.getChatConversationId())){
            System.out.println(chatConversationService.hasConversation(chatDto.getChatConversationId()));
            throw new RuntimeException("无效会话");
        }

        //会话前查询历史会话
        List<ChatMemory> history = chatMemoryService.getConversationHistory(
                chatDto.getChatConversationId()
        );

        //通过util总结message
        List<Message> messages = ChatUtil.buildMessages(history, chatDto.getPrompt());

        return chatClient.prompt()
                .messages(messages)
                .stream()
                .chatResponse()
                .doOnNext(resp -> lastResponse.set(resp))
                .map(resp -> {
                    String text = resp.getResult().getOutput().getText();
                    answer.append(text);
                    return text;
                })
                .doOnComplete(() -> {
                    ChatResponse response = lastResponse.get();
                    if (response != null) {
                        Integer totalTokens = response.getMetadata().getUsage().getTotalTokens();
                        String content = answer.toString();
                        System.out.println("Token 使用量：" + totalTokens);
                        chatMemoryService.createMemory(chatDto, totalTokens, content);
                    }
                });
    }
}
