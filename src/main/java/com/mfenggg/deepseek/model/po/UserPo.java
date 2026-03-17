package com.mfenggg.deepseek.model.po;

import com.baomidou.mybatisplus.annotation.TableName;
import com.mfenggg.deepseek.common.BaseEntity;
import com.mfenggg.deepseek.model.dto.UserDto;
import com.mfenggg.deepseek.model.vo.UserVo;
import lombok.Data;

//数据库
@Data
@TableName("user")
public class UserPo extends BaseEntity {
    private String userName;
    private String password;
    private String nickName;
    private String role;

    //便捷login方法，将前端登录的dto数据返回为Po
    public void Login(UserDto userDto){
        this.userName=userDto.getUserName();
        this.password=userDto.getPassword();
    }

    public void Register(UserDto userDto){
        this.userName=userDto.getUserName();
        this.password=userDto.getPassword();
    }
}
