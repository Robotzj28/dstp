package com.ruoyi.framework.config.properties; 
 
import com.ruoyi.common.annotation.Anonymous;
import org.apache.commons.lang3.RegExUtils;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.web.method.HandlerMethod;
import java.lang.reflect.Method;
import org.springframework.web.servlet.mvc.method.RequestMappingInfo;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import java.util.*;
import java.util.regex.Pattern;

/**
 * 设置Anonymous注解允许匿名访问的url
 * 
 * @author ruoyi
 */
@Configuration
public class PermitAllUrlProperties implements InitializingBean, ApplicationContextAware
{
    private static final Pattern PATTERN = Pattern.compile("\\{(.*?)\\}");

    private ApplicationContext applicationContext;

    private List<String> urls = new ArrayList<>();

    public String ASTERISK = "*";

    @Override
    public void afterPropertiesSet()
    {
        // 明确指定获取RequestMappingHandlerMapping的bean名称，解决多个相同类型bean冲突的问题
        RequestMappingHandlerMapping mapping = applicationContext.getBean("requestMappingHandlerMapping", RequestMappingHandlerMapping.class);
        Map<RequestMappingInfo, HandlerMethod> map = mapping.getHandlerMethods();

        map.keySet().forEach(info -> {
            HandlerMethod handlerMethod = map.get(info);

            // 获取方法上边的注解 替代path variable 为 *
            Anonymous method = AnnotationUtils.findAnnotation(handlerMethod.getMethod(), Anonymous.class);
            if (method != null) {
                Object pathPatternsCondition = info.getPathPatternsCondition();
                if (pathPatternsCondition != null) {
                    try {
                        Method getPatternValuesMethod = pathPatternsCondition.getClass().getMethod("getPatternValues");
                        Object result = getPatternValuesMethod.invoke(pathPatternsCondition);
                        if (result instanceof Set) {
                            @SuppressWarnings("unchecked")
                            Set<String> patternValues = (Set<String>) result;
                            patternValues.forEach(url -> urls.add(RegExUtils.replaceAll(url, PATTERN, ASTERISK)));
                        }
                    } catch (Exception e) {
                        // 忽略反射异常
                    }
                }
            }

            // 获取类上边的注解, 替代path variable 为 *
            Anonymous controller = AnnotationUtils.findAnnotation(handlerMethod.getBeanType(), Anonymous.class);
            if (controller != null) {
                Object pathPatternsCondition = info.getPathPatternsCondition();
                if (pathPatternsCondition != null) {
                    try {
                        Method getPatternValuesMethod = pathPatternsCondition.getClass().getMethod("getPatternValues");
                        Object result = getPatternValuesMethod.invoke(pathPatternsCondition);
                        if (result instanceof Set) {
                            @SuppressWarnings("unchecked")
                            Set<String> patternValues = (Set<String>) result;
                            patternValues.forEach(url -> urls.add(RegExUtils.replaceAll(url, PATTERN, ASTERISK)));
                        }
                    } catch (Exception e) {
                        // 忽略反射异常
                    }
                }
            }
        });
    }

    @Override
    public void setApplicationContext(ApplicationContext context) throws BeansException
    {
        this.applicationContext = context;
    }

    public List<String> getUrls()
    {
        return urls;
    }

    public void setUrls(List<String> urls)
    {
        this.urls = urls;
    }
}
