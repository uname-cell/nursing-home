package com.ykhyyy.springboottemplate.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * JWT配置属性类
 * 从application.yml中读取jwt相关配置
 */
@Data
@Component
@ConfigurationProperties(prefix = "jwt")
public class JwtProperties {

    /**
     * JWT密钥（至少32字符以满足HS256的256位密钥要求）
     */
    private String secret;

    /**
     * Token有效期（秒）
     * 默认7天 = 604800秒
     */
    private Long expiration = 604800L;

    /**
     * Token前缀
     * 默认 "Bearer "
     */
    private String tokenPrefix = "Bearer ";

    /**
     * HTTP Header名称
     * 默认 "Authorization"
     */
    private String header = "Authorization";

}
