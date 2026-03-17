package com.mfenggg.deepseek.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mfenggg.deepseek.model.po.ChatMemory;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ChatMemoryMapper extends BaseMapper<ChatMemory> {
}
