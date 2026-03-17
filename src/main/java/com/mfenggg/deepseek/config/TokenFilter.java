package com.mfenggg.deepseek.config;

import com.mfenggg.deepseek.common.TokenService;
import com.mfenggg.deepseek.mapper.AuthMapper;
import com.mfenggg.deepseek.model.po.UserPo;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@RequiredArgsConstructor
@Component
public class TokenFilter extends OncePerRequestFilter {

    private final TokenService tokenService;
    private final AuthMapper authMapper;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
//        System.out.println("请求路径：" + request.getRequestURI());
        String token = request.getHeader("Authorization");
//        System.out.println("method：" + request.getMethod());

        if (token != null && !token.isEmpty()) {

            Long userId = tokenService.getUserIdByToken(token);

            if (userId != null) {

                //通过ID获取用户
                UserPo user = authMapper.selectById(userId);

                if (user != null) {

                    //角色
                    List<SimpleGrantedAuthority> authorities =
                            List.of(new SimpleGrantedAuthority(user.getRole()));

                    //认证信息
                    UsernamePasswordAuthenticationToken authToken =
                            new UsernamePasswordAuthenticationToken(userId, null, authorities);

                    SecurityContextHolder.getContext().setAuthentication(authToken);
                }
            }
        }

        // 无论有没有token都继续执行
        filterChain.doFilter(request, response);
    }
}
