package com.ykhyyy.springboottemplate.aspect;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ykhyyy.springboottemplate.annotation.OperationLog;
import com.ykhyyy.springboottemplate.service.OperationLogService;
import com.ykhyyy.springboottemplate.utils.JwtUtil;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/**
 * 操作日志AOP切面
 */
@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class OperationLogAspect {

    @Autowired
    private OperationLogService operationLogService;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private JwtUtil jwtUtil;

    @Pointcut("@annotation(com.ykhyyy.springboottemplate.annotation.OperationLog)")
    public void operationLogPointcut() {
    }

    @Around("operationLogPointcut()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        
        // 获取方法签名
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        OperationLog annotation = method.getAnnotation(OperationLog.class);
        
        // 获取请求信息
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = attributes != null ? attributes.getRequest() : null;
        
        // 构建日志实体
        com.ykhyyy.springboottemplate.domain.entity.OperationLog operationLog = 
                new com.ykhyyy.springboottemplate.domain.entity.OperationLog();
        operationLog.setModule(annotation.module());
        operationLog.setOperation(annotation.operation());
        operationLog.setMethod(request != null ? request.getMethod() : "");
        operationLog.setRequestUrl(request != null ? request.getRequestURI() : "");
        
        // 获取请求参数
        try {
            String params = getRequestParams(joinPoint, signature);
            operationLog.setRequestParams(params);
        } catch (Exception e) {
            log.warn("获取请求参数失败", e);
        }
        
        // 获取操作人信息
        if (request != null) {
            String token = request.getHeader("Authorization");
            if (StringUtils.hasText(token)) {
                try {
                    Long userId = jwtUtil.getUserId(token);
                    String username = jwtUtil.getUsername(token);
                    String role = jwtUtil.getRole(token);
                    operationLog.setOperatorId(userId);
                    operationLog.setOperatorName(username);
                    operationLog.setOperatorRole(role);
                } catch (Exception e) {
                    log.warn("解析Token获取用户信息失败", e);
                }
            }
            operationLog.setOperatorIp(getIpAddress(request));
        }
        
        Object result = null;
        try {
            // 执行目标方法
            result = joinPoint.proceed();
            operationLog.setStatus(1);
            
            // 记录响应结果（限制长度）
            try {
                String resultStr = objectMapper.writeValueAsString(result);
                if (resultStr.length() > 2000) {
                    resultStr = resultStr.substring(0, 2000) + "...";
                }
                operationLog.setResponseResult(resultStr);
            } catch (Exception e) {
                log.warn("序列化响应结果失败", e);
            }
            
            return result;
        } catch (Throwable e) {
            operationLog.setStatus(0);
            operationLog.setErrorMsg(e.getMessage());
            throw e;
        } finally {
            // 计算执行时长
            operationLog.setDuration(System.currentTimeMillis() - startTime);
            // 异步保存日志
            operationLogService.save(operationLog);
        }
    }

    /**
     * 获取请求参数
     */
    private String getRequestParams(ProceedingJoinPoint joinPoint, MethodSignature signature) throws Exception {
        String[] paramNames = signature.getParameterNames();
        Object[] paramValues = joinPoint.getArgs();
        
        if (paramNames == null || paramNames.length == 0) {
            return "";
        }
        
        Map<String, Object> params = new HashMap<>();
        for (int i = 0; i < paramNames.length; i++) {
            Object value = paramValues[i];
            // 跳过文件类型和特殊类型
            if (value instanceof MultipartFile) {
                params.put(paramNames[i], "文件上传");
            } else if (value instanceof HttpServletRequest) {
                continue;
            } else {
                params.put(paramNames[i], value);
            }
        }
        
        String result = objectMapper.writeValueAsString(params);
        // 限制长度
        if (result.length() > 2000) {
            result = result.substring(0, 2000) + "...";
        }
        return result;
    }

    /**
     * 获取IP地址
     */
    private String getIpAddress(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (!StringUtils.hasText(ip) || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (!StringUtils.hasText(ip) || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (!StringUtils.hasText(ip) || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("HTTP_CLIENT_IP");
        }
        if (!StringUtils.hasText(ip) || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("HTTP_X_FORWARDED_FOR");
        }
        if (!StringUtils.hasText(ip) || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        // 多个代理时取第一个IP
        if (ip != null && ip.contains(",")) {
            ip = ip.split(",")[0].trim();
        }
        // IPv6本地地址转换为IPv4
        if ("0:0:0:0:0:0:0:1".equals(ip) || "::1".equals(ip)) {
            ip = "127.0.0.1";
        }
        return ip;
    }
}
