package com.ykhyyy.springboottemplate.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;

/**
 * Knife4j配置类
 */
//@Configuration  // Temporarily disabled due to Spring Boot 3.x compatibility issue
public class Knife4jConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("后台管理系统API")
                        .description("基于Spring Boot 3 + MyBatis-Plus构建的英语教育机构管理系统")
                        .version("v1.0.0")
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")
                        )
                );
    }
}