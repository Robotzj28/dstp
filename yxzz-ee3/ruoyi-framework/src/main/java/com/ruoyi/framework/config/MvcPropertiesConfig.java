package com.ruoyi.framework.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.web.servlet.WebMvcProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

/**
 * Spring MVC属性配置类
 * 用于配置Spring MVC相关属性，解决控制器路由问题
 */
@Configuration
public class MvcPropertiesConfig {

    /**
     * 配置Spring MVC属性以确保正确处理控制器请求
     * 设置适当的属性来避免静态资源路由冲突
     */
    @Bean
    @Primary
    @ConditionalOnMissingBean
    public WebMvcProperties webMvcProperties() {
        WebMvcProperties properties = new WebMvcProperties();
        
        // 不设置全局静态资源路径模式，让WebMvcConfig中的特定配置控制静态资源处理
        
        return properties;
    }
}