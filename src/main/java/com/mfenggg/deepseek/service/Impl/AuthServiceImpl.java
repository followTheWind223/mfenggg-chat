package com.mfenggg.deepseek.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.mfenggg.deepseek.common.TokenService;
import com.mfenggg.deepseek.mapper.AuthMapper;
import com.mfenggg.deepseek.model.dto.UserDto;
import com.mfenggg.deepseek.model.po.UserPo;
import com.mfenggg.deepseek.model.vo.UserVo;
import com.mfenggg.deepseek.service.AuthService;
import com.mfenggg.deepseek.utils.NickNameUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final AuthMapper authMapper;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    @Override
    public UserVo login(UserDto userDto) {
        QueryWrapper<UserPo> wrapper = new QueryWrapper<>();
        wrapper.eq("user_name", userDto.getUserName());

        UserPo userPo = authMapper.selectOne(wrapper);

        if(userPo == null){
            throw new RuntimeException("用户不存在");
        }

        // 校验密码
        if(!passwordEncoder.matches(userDto.getPassword(), userPo.getPassword())){
            throw new RuntimeException("密码错误");
        }
        //生成token并返回vo
        UserVo userVo=new UserVo(userPo);
        if (userPo.getId()==null){
            throw new RuntimeException("ID未传入");
        }
        userVo.setToken(tokenService.createToken(userPo.getId()));

        //将数据库信息转化为前端数据
        return userVo;
    }

    @Override
    public void register(UserDto userDto) {
        UserPo userPo = new UserPo();

        userPo.setUserName(userDto.getUserName());
        userPo.setPassword(passwordEncoder.encode(userDto.getPassword()));
        //给予用户权限
        userPo.setRole("ROLE_USER");

        //生成随机昵称
        userPo.setNickName(NickNameUtil.generateNickName());
        try {

            authMapper.insert(userPo);

        } catch (DuplicateKeyException e) {

            //如果重复重新生成
            userPo.setNickName(NickNameUtil.generateNickName());
            authMapper.insert(userPo);

        }
    }
}
