package com.mfenggg.deepseek.model.dto;

import com.mfenggg.deepseek.common.BaseEntity;
import lombok.Data;

//接收数据
@Data
public class UserDto extends BaseEntity {
    private String userName;
    private String password;
    private String nickName;
}
