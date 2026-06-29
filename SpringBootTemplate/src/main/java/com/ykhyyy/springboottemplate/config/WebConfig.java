package com.ykhyyy.springboottemplate.config;

import com.ykhyyy.springboottemplate.interceptor.JwtInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.lang.NonNull;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.ArrayList;
import java.util.List;

/**
 * Web配置类 - 静态资源映射、跨域配置和JWT拦截器配置
 * 
 * 【重要说明】
 * 1. 所有Controller的@RequestMapping路径必须以/api开头
 * 2. 登录、注册等公共接口必须添加到excludePathPatterns中
 * 3. 新增公共接口时，需要同时在此处添加排除配置
 * 
 * 【常见JWT问题排查】
 * 1. 接口401错误 -> 检查接口路径是否已添加到排除列表
 * 2. 排除不生效 -> 检查排除路径与实际Controller路径是否完全匹配
 * 3. 通配符问题 -> /api/user 无法匹配 /api/user/info，需使用 /api/user/**
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private JwtInterceptor jwtInterceptor;
    
    /**
     * 获取不需要JWT验证的路径列表
     * 新增公共接口时，在此方法中添加
     * 
     * @return 排除路径列表
     */
    private List<String> getExcludePathPatterns() {
        List<String> excludePaths = new ArrayList<>();
        
        // ==================== 认证相关接口（公开访问，无需token） ====================
        excludePaths.add("/api/user/login");         // 登录接口
        excludePaths.add("/api/user/login/");        // 登录接口（带尾斜杠）
        excludePaths.add("/api/user/register");      // 注册接口
        excludePaths.add("/api/user/register/");     // 注册接口（带尾斜杠）
        
        // ==================== 老人服务相关接口（公开访问，无需token） ====================
        excludePaths.add("/api/elder/send-code");    // 发送验证码
        excludePaths.add("/api/elder/login");       // 老人登录
        excludePaths.add("/api/elder/**");          // 老人相关接口
        
        // ==================== 公开数据接口（无需token） ====================
        excludePaths.add("/api/menu/list");          // 餐饮菜单
        excludePaths.add("/api/activity/list");      // 活动公告
        excludePaths.add("/api/bill/list");          // 账单相关
        excludePaths.add("/api/health-record/care/**"); // 健康记录（体检、用药、护理）
        excludePaths.add("/api/repair/list");        // 维修记录
        excludePaths.add("/api/repair/add");        // 维修记录
        excludePaths.add("/api/bill/pay/**");        // 维修记录


        excludePaths.add("/api/room/page");        // 房间分页查询        excludePaths.add("/api/room/page");        // 房间分页查询
        
        // ==================== 文件相关 ====================
        excludePaths.add("/files/**");               // 上传文件访问
        excludePaths.add("/api/file/upload");        // 文件上传接口
        excludePaths.add("/api/file/**");            // 文件相关接口（通配）
        
        // ==================== API文档相关 ====================
        excludePaths.add("/swagger-ui/**");          // Swagger UI
        excludePaths.add("/swagger-ui.html");        // Swagger UI HTML
        excludePaths.add("/swagger-resources/**");   // Swagger资源
        excludePaths.add("/v3/api-docs/**");         // OpenAPI文档
        excludePaths.add("/v2/api-docs/**");         // Swagger2文档
        excludePaths.add("/doc.html");               // Knife4j文档
        excludePaths.add("/webjars/**");             // webjars资源
        
        // ==================== 系统相关 ====================
        excludePaths.add("/favicon.ico");            // 网站图标
        excludePaths.add("/error");                  // 错误页面
        excludePaths.add("/actuator/**");            // 健康检查
        
        // ==================== 公共数据接口（不需要登录即可访问） ====================
        // 根据项目需要添加，示例：
        // excludePaths.add("/api/public/**");       // 公共数据接口
        // excludePaths.add("/api/home/**");         // 首页数据接口
        // excludePaths.add("/api/carousel/**");     // 轮播图接口
        
        return excludePaths;
    }

    @Override
    public void addResourceHandlers(@NonNull ResourceHandlerRegistry registry) {
        // 映射 /imgs/** 路径到 classpath:/imgs/ 目录
        registry.addResourceHandler("/imgs/**")
                .addResourceLocations("classpath:/imgs/")
                .setCachePeriod(3600); // 缓存1小时
        
        // 映射 /files/** 路径到上传文件目录
        registry.addResourceHandler("/files/**")
                .addResourceLocations("file:src/main/resources/files/")
                .setCachePeriod(3600); // 缓存1小时
    }

    @Override
    public void addInterceptors(@NonNull InterceptorRegistry registry) {
        registry.addInterceptor(jwtInterceptor)
                // 拦截所有以/api开头的请求
                .addPathPatterns("/api/**")
                // 排除不需要JWT验证的路径
                .excludePathPatterns(getExcludePathPatterns());
    }

    @Override
    public void addCorsMappings(@NonNull CorsRegistry registry) {
        registry.addMapping("/**")
                // 允许的源域名
                .allowedOriginPatterns("*")
                // 允许的请求方法
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH")
                // 允许的请求头
                .allowedHeaders("*")
                // 是否允许发送Cookie
                .allowCredentials(true)
                // 预检请求的缓存时间（秒）
                .maxAge(3600);
    }
}
