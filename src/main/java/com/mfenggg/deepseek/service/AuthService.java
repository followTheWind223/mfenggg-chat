package com.mfenggg.deepseek.service;

import com.mfenggg.deepseek.model.dto.UserDto;
import com.mfenggg.deepseek.model.vo.UserVo;

public interface AuthService {
    UserVo login(UserDto userDto);

    void register(UserDto userDto);
}
