package com.mfenggg.deepseek.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mfenggg.deepseek.model.po.UserPo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AuthMapper extends BaseMapper<UserPo> {

}
