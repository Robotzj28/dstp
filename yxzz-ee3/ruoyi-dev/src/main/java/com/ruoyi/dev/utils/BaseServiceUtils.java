package com.ruoyi.dev.utils;

import java.util.HashMap;
import java.util.Map;
import org.springframework.util.StringUtils;


/**
 * 业务层基础工具类
 * 提供参数验证和业务规则检查等通用功能
 */
public class BaseServiceUtils {
    
    /**
     * 验证对象不为空
     * @param obj 待验证对象
     * @param message 错误消息
     */
    public static void requireNonNull(Object obj, String message) {
        if (obj == null) {
            throw new IllegalArgumentException(message);
        }
    }
    
    /**
     * 验证字符串不为空
     * @param str 待验证字符串
     * @param message 错误消息
     */
    public static void requireNonEmpty(String str, String message) {
        if (!StringUtils.hasText(str)) {
            throw new IllegalArgumentException(message);
        }
    }
    
    /**
     * 验证数字大于0
     * @param num 待验证数字
     * @param message 错误消息
     */
    public static void requirePositive(Number num, String message) {
        if (num == null || num.longValue() <= 0) {
            throw new IllegalArgumentException(message);
        }
    }
    
    /**
     * 验证数字大于等于0
     * @param num 待验证数字
     * @param message 错误消息
     */
    public static void requireNonNegative(Number num, String message) {
        if (num == null || num.longValue() < 0) {
            throw new IllegalArgumentException(message);
        }
    }
    
    /**
     * 验证字符串长度
     * @param str 待验证字符串
     * @param maxLength 最大长度
     * @param message 错误消息
     */
    public static void requireMaxLength(String str, int maxLength, String message) {
        if (str != null && str.length() > maxLength) {
            throw new IllegalArgumentException(message);
        }
    }
    
    /**
     * 验证枚举值
     * @param value 待验证值
     * @param allowedValues 允许的值数组
     * @param message 错误消息
     */
    public static void requireInEnum(String value, String[] allowedValues, String message) {
        if (value != null) {
            for (String allowed : allowedValues) {
                if (allowed.equals(value)) {
                    return;
                }
            }
            throw new IllegalArgumentException(message);
        }
    }
    
    /**
     * 验证集合不为空
     * @param collection 待验证集合
     * @param message 错误消息
     */
    public static void requireNonEmpty(java.util.Collection<?> collection, String message) {
        if (collection == null || collection.isEmpty()) {
            throw new IllegalArgumentException(message);
        }
    }
    
    /**
     * 验证集合大小
     * @param collection 待验证集合
     * @param maxSize 最大大小
     * @param message 错误消息
     */
    public static void requireMaxSize(java.util.Collection<?> collection, int maxSize, String message) {
        if (collection != null && collection.size() > maxSize) {
            throw new IllegalArgumentException(message);
        }
    }
    
    /**
     * 验证字符串不为空白
     * @param str 待验证字符串
     * @param message 错误消息
     */
    public static void requireNonBlank(String str, String message) {
        if (str == null || str.trim().isEmpty()) {
            throw new IllegalArgumentException(message);
        }
    }
    
    /**
     * 构建标准查询参数
     * @param params 原始参数
     * @param projectId 项目ID
     * @return 标准查询参数
     */
    public static Map<String, Object> buildStandardParams(Map<String, Object> params, Long projectId) {
        Map<String, Object> result = new HashMap<>();
        if (params != null) {
            result.putAll(params);
        }
        if (projectId != null) {
            result.put("projectId", projectId);
        }
        return result;
    }
    
    /**
     * 构建排序字符串
     * @param params 参数
     * @param defaultOrder 默认排序
     * @param allowedFields 允许的排序字段
     * @return 排序字符串
     */
    public static String buildOrderBy(Map<String, Object> params, String defaultOrder, String... allowedFields) {
        String sortBy = (String) params.get("sortBy");
        String sortOrder = (String) params.get("sortOrder");
        
        if (sortBy == null || sortBy.trim().isEmpty()) {
            return defaultOrder;
        }
        
        // 验证排序字段是否允许
        boolean isAllowed = false;
        for (String field : allowedFields) {
            if (field.equals(sortBy)) {
                isAllowed = true;
                break;
            }
        }
        
        if (!isAllowed) {
            return defaultOrder;
        }
        
        // 验证排序方向
        if (!"asc".equalsIgnoreCase(sortOrder) && !"desc".equalsIgnoreCase(sortOrder)) {
            sortOrder = "desc";
        }
        
        return sortBy + " " + sortOrder;
    }
    
    /**
     * 转换为Long类型
     * @param obj 对象
     * @return Long值
     */
    public static Long toLong(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        try {
            return Long.valueOf(obj.toString());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
