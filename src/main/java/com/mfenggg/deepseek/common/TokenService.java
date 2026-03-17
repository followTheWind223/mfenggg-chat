package com.mfenggg.deepseek.common;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Component
public class TokenService {
    private final StringRedisTemplate redisTemplate;
    private final long EXPIRE = 24 * 60 * 60; // 24小时

    public TokenService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    // 生成 token 并存 Redis
    public String createToken(Long userId) {
        String token = UUID.randomUUID().toString().replace("-", "");
        String key = "login:token:" + token;
        redisTemplate.opsForValue().set(key, String.valueOf(userId), EXPIRE, TimeUnit.SECONDS);
        return token;
    }

    // 验证 token
    public Long getUserIdByToken(String token) {
        String key = "login:token:" + token;
        String userId = redisTemplate.opsForValue().get(key);
        if (userId != null) {
            redisTemplate.expire(key, EXPIRE, TimeUnit.SECONDS); // 刷新过期时间
            return Long.valueOf(userId);
        }
        return null;
    }

    // 删除 token（登出）
    public void deleteToken(String token) {
        redisTemplate.delete("login:token:" + token);
    }
}
