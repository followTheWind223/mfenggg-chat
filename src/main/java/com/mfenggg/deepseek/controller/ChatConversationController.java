package com.mfenggg.deepseek.controller;

import com.mfenggg.deepseek.common.BaseResponse;
import com.mfenggg.deepseek.common.TokenService;
import com.mfenggg.deepseek.mapper.ChatConversationMapper;
import com.mfenggg.deepseek.model.dto.ChatDto;
import com.mfenggg.deepseek.model.po.ChatConversation;
import com.mfenggg.deepseek.model.vo.ChatConversationVo;
import com.mfenggg.deepseek.service.ChatConversationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequestMapping("/conversation")
public class ChatConversationController {
    @Autowired
    private TokenService tokenService;
    @Autowired
    private ChatConversationService chatConversationService;

    @PostMapping("/create")
    public BaseResponse<ChatConversationVo> createConversation(@RequestHeader("Authorization") String token,
                                                               @RequestBody ChatDto chatDto) {
        //通过token获取用户Id
        chatDto.setUserId(tokenService.getUserIdByToken(token));
        if (chatDto.getUserId() == null) {
            throw new RuntimeException("token无效");
        }

        return BaseResponse.success(chatConversationService.createConversation(chatDto));
    }

    @GetMapping("/list")
    public BaseResponse<List<ChatConversationVo>> listConversations(@RequestHeader("Authorization") String token){
        Long userId=tokenService.getUserIdByToken(token);
        if (userId==null){
            throw new RuntimeException("token无效");
        }

        return BaseResponse.success(chatConversationService.listConversations(userId));
    }

}
