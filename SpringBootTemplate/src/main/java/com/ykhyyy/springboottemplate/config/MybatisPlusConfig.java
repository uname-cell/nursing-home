package com.ykhyyy.springboottemplate.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * MyBatis-Plus 配置类
 * 主要配置分页插件，解决分页查询 total 为 0 的问题
 */
@Configuration
@MapperScan("com.ykhyyy.springboottemplate.mapper")
public class MybatisPlusConfig {

    /**
     * 配置 MyBatis-Plus 分页插件
     * 
     * @return MybatisPlusInterceptor
     */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        
        // 添加分页插件
        PaginationInnerInterceptor paginationInterceptor = new PaginationInnerInterceptor();
        
        // 设置数据库类型为 MySQL
        paginationInterceptor.setDbType(DbType.MYSQL);
        
        // 设置请求的页面大于最大页后操作，true 调回到首页，false 继续请求，默认 false
        paginationInterceptor.setOverflow(false);
        
        // 单页分页条数限制，默认无限制（-1）
        // 如果需要限制每页最大查询数量，可以设置，例如：paginationInterceptor.setMaxLimit(500L);
        paginationInterceptor.setMaxLimit(-1L);
        
        // 添加到拦截器链中
        interceptor.addInnerInterceptor(paginationInterceptor);
        
        return interceptor;
    }
}

