package com.mfenggg.deepseek.model.vo;

import com.mfenggg.deepseek.common.BaseEntity;
import com.mfenggg.deepseek.model.po.UserPo;
import lombok.Data;

//返回参数
@Data
public class UserVo extends BaseEntity {
    private String userName;
    private String nickName;
    private String token;

    //获取数据库的Po数据转化为Vo
    public UserVo(UserPo userPo){
        this.userName=userPo.getUserName();
        this.nickName=userPo.getNickName();
    }
}
