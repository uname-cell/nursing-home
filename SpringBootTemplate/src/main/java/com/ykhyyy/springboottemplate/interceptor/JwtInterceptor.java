package com.ykhyyy.springboottemplate.interceptor;

import com.ykhyyy.springboottemplate.config.JwtProperties;
import com.ykhyyy.springboottemplate.utils.JwtUtil;
import com.ykhyyy.springboottemplate.utils.UserContext;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.security.SignatureException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * JWT拦截器 - 用于验证请求中的JWT token
 * 
 * 【重要说明】
 * 1. 本拦截器配合WebConfig中的excludePathPatterns使用
 * 2. 所有需要认证的接口会经过此拦截器验证token
 * 3. 验证通过后，用户信息会存储在request属性中
 * 
 * 【常见问题排查】
 * 1. 所有接口都返回401 -> 检查WebConfig中的addPathPatterns配置
 * 2. 某个接口返回401 -> 检查该接口是否需要添加到排除列表
 * 3. token格式错误 -> 检查前端请求头Authorization的格式是否为"Bearer token内容"
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class JwtInterceptor implements HandlerInterceptor {

    private final JwtProperties jwtProperties;

    @Override
    public boolean preHandle(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull Object handler) throws Exception {
        String uri = request.getRequestURI();
        String method = request.getMethod();
        
        // OPTIONS请求直接放行（跨域预检请求）
        if ("OPTIONS".equalsIgnoreCase(method)) {
            return true;
        }
        
        // 获取请求头中的token
        String token = request.getHeader(jwtProperties.getHeader());
        String tokenPrefix = jwtProperties.getTokenPrefix();

        // 如果token为空或者不以指定前缀开头，返回401
        if (!StringUtils.hasText(token)) {
            log.warn("JWT token缺失, URI: {}, Method: {}", uri, method);
            return sendUnauthorizedResponse(response, "未授权访问，请先登录");
        }
        
        if (!token.startsWith(tokenPrefix)) {
            log.warn("JWT token格式错误（缺少Bearer前缀）, URI: {}, Token开头: {}", uri, 
                    token.length() > 10 ? token.substring(0, 10) + "..." : token);
            return sendUnauthorizedResponse(response, "token格式错误，请检查Authorization请求头格式");
        }

        // 提取token（去掉前缀）
        token = token.substring(tokenPrefix.length()).trim();
        
        if (!StringUtils.hasText(token)) {
            log.warn("JWT token为空, URI: {}", uri);
            return sendUnauthorizedResponse(response, "token不能为空");
        }

        try {
            // 解析token
            Claims claims = JwtUtil.parseJWT(jwtProperties.getSecret(), token);

            // 将用户信息存储到request中，供后续使用
            Object userId = claims.get("userId");
            Object username = claims.get("username");
            Object userRole = claims.get("userRole");
            
            request.setAttribute("userId", userId);
            request.setAttribute("username", username);
            request.setAttribute("userRole", userRole);
            
            // 设置UserContext，供Service层使用
            if (userId != null) {
                if (userId instanceof Long) {
                    UserContext.setCurrentUserId((Long) userId);
                } else if (userId instanceof Integer) {
                    UserContext.setCurrentUserId(((Integer) userId).longValue());
                } else if (userId instanceof String) {
                    UserContext.setCurrentUserId(Long.parseLong((String) userId));
                }
            }

            log.debug("JWT token验证成功, 用户ID: {}, 用户名: {}, 角色: {}, URI: {}", userId, username, userRole, uri);
            return true;

        } catch (ExpiredJwtException e) {
            log.warn("JWT token已过期, URI: {}, 过期时间: {}", uri, e.getClaims().getExpiration());
            return sendUnauthorizedResponse(response, "token已过期，请重新登录");

        } catch (SignatureException e) {
            log.warn("JWT token签名无效, URI: {}", uri);
            return sendUnauthorizedResponse(response, "token签名无效，请重新登录");

        } catch (MalformedJwtException e) {
            log.warn("JWT token格式错误, URI: {}, 错误信息: {}", uri, e.getMessage());
            return sendUnauthorizedResponse(response, "token格式错误");

        } catch (Exception e) {
            log.error("JWT token验证失败, URI: {}, 错误类型: {}, 错误信息: {}", uri, e.getClass().getSimpleName(), e.getMessage());
            return sendUnauthorizedResponse(response, "token验证失败");
        }
    }
    
    /**
     * 发送401未授权响应
     * 
     * @param response HTTP响应对象
     * @param message 错误消息
     * @return false表示拦截请求
     */
    private boolean sendUnauthorizedResponse(HttpServletResponse response, String message) throws Exception {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write(String.format("{\"code\":401,\"message\":\"%s\"}", message));
        return false;
    }
    
    /**
     * 请求完成后清理UserContext，防止内存泄漏
     */
    @Override
    public void afterCompletion(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response, 
                                @NonNull Object handler, Exception ex) throws Exception {
        UserContext.clear();
    }
}
