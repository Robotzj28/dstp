package com.ruoyi.framework.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.servlet.config.annotation.PathMatchConfigurer;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.resource.PathResourceResolver;

/**
 * Spring MVC配置类
 * 用于自定义MVC配置，解决控制器路由问题
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    /**
     * 配置静态资源处理
     * 确保控制器请求优先于静态资源处理
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 确保控制器请求优先于静态资源处理
        // 配置常用静态资源路径，但不影响控制器路由
        registry.addResourceHandler("/css/**")
                .addResourceLocations("classpath:/static/css/")
                .setCachePeriod(3600)
                .resourceChain(true)
                .addResolver(new PathResourceResolver());
        
        registry.addResourceHandler("/js/**")
                .addResourceLocations("classpath:/static/js/")
                .setCachePeriod(3600)
                .resourceChain(true)
                .addResolver(new PathResourceResolver());
        
        registry.addResourceHandler("/images/**")
                .addResourceLocations("classpath:/static/images/")
                .setCachePeriod(3600)
                .resourceChain(true)
                .addResolver(new PathResourceResolver());
        
        registry.addResourceHandler("/fonts/**")
                .addResourceLocations("classpath:/static/fonts/")
                .setCachePeriod(3600)
                .resourceChain(true)
                .addResolver(new PathResourceResolver());
    }
    
    /**
     * 确保控制器请求优先处理
     */
    @Override
    public void configurePathMatch(PathMatchConfigurer configurer) {
        // 设置路径匹配器为AntPathMatcher
        AntPathMatcher pathMatcher = new AntPathMatcher();
        configurer.setPathMatcher(pathMatcher);
        
        // 禁用后缀模式匹配，防止静态资源处理器错误处理RESTful API请求
        configurer.setUseSuffixPatternMatch(false);
        
        // 禁用注册斜杠匹配，确保路径精确匹配
        configurer.setUseTrailingSlashMatch(false);
    }
}