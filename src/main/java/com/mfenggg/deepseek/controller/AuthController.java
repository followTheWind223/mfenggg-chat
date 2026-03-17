package com.mfenggg.deepseek.controller;

import com.mfenggg.deepseek.common.BaseResponse;
import com.mfenggg.deepseek.model.dto.UserDto;
import com.mfenggg.deepseek.model.vo.UserVo;
import com.mfenggg.deepseek.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    @Autowired
    private final AuthService authService;

    @PostMapping("/login")
    private BaseResponse<UserVo> Login(@RequestBody UserDto userDto){
        //Service层获取用户信息并验证
        UserVo userVo= authService.login(userDto);

        return BaseResponse.success(userVo);
    }

    @PostMapping("/register")
    private BaseResponse<Void> Regester(@RequestBody UserDto userDto){
        authService.register(userDto);

        return BaseResponse.success();
    }

    //获取用户id
    @GetMapping("/profile")
    public BaseResponse<Long> profile() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Long userId = (Long) auth.getPrincipal();
        return BaseResponse.success(userId);
    }

}
