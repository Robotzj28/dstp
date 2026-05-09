package com.ruoyi.dev.service.impl;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Service层通用工具类
 * 
 * 提供参数校验、类型转换、查询处理等通用方法，确保Service层代码风格统一。
 * 注意：分页处理统一在Controller层使用startPage()和getDataTable()实现。
 */
public class BaseServiceUtils {
    
    /**
     * 检查字符串是否为空
     *
     * @param s 待检查的字符串
     * @return 是否为空
     */
    public static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
    
    /**
     * 检查字符串是否不为空
     *
     * @param s 待检查的字符串
     * @return 是否不为空
     */
    public static boolean isNotBlank(String s) {
        return !isBlank(s);
    }
    
    /**
     * 转换为Long类型
     *
     * @param value 待转换的值
     * @return Long值，转换失败返回null
     */
    public static Long toLong(Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Number) {
            return ((Number) value).longValue();
        }
        return parseLong(String.valueOf(value));
    }
    
    /**
     * 解析Long类型
     *
     * @param s 待解析的字符串
     * @return Long值，解析失败返回null
     */
    public static Long parseLong(String s) {
        try {
            return Long.parseLong(s);
        } catch (Exception e) {
            return null;
        }
    }
    
    /**
     * 转换为Integer类型
     *
     * @param value 待转换的值
     * @return Integer值，转换失败返回0
     */
    public static int toInt(Object value) {
        try {
            if (value instanceof Number) {
                return ((Number) value).intValue();
            }
            return Integer.parseInt(String.valueOf(value));
        } catch (Exception e) {
            return 0;
        }
    }
    
    /**
     * 转换为Integer类型（可为null）
     *
     * @param value 待转换的值
     * @return Integer值，转换失败返回null
     */
    public static Integer toInteger(Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Number) {
            return ((Number) value).intValue();
        }
        return parseInt(String.valueOf(value));
    }
    
    /**
     * 解析Integer类型
     *
     * @param s 待解析的字符串
     * @return Integer值，解析失败返回null
     */
    public static Integer parseInt(String s) {
        try {
            return Integer.parseInt(s);
        } catch (Exception e) {
            return null;
        }
    }
    
    /**
     * 转换为字符串或null
     *
     * @param value 待转换的值
     * @return 字符串值，null保持null
     */
    public static String strOrNull(Object value) {
        return value == null ? null : String.valueOf(value);
    }
    
    /**
     * 构建标准排序参数
     *
     * @param query 查询参数
     * @param defaultSortBy 默认排序字段
     * @param allowedSortFields 允许的排序字段
     * @return 排序字符串
     */
    public static String buildOrderBy(Map<String, Object> query, String defaultSortBy, String... allowedSortFields) {
        String sortBy = String.valueOf(query.getOrDefault("sortBy", defaultSortBy));
        String sortOrder = String.valueOf(query.getOrDefault("sortOrder", "desc"));
        
        // 验证排序字段
        if (!Arrays.asList(allowedSortFields).contains(sortBy)) {
            sortBy = defaultSortBy;
        }
        
        // 验证排序方向
        sortOrder = ("asc".equalsIgnoreCase(sortOrder) ? "asc" : "desc");
        
        return sortBy + " " + sortOrder;
    }
    
    /**
     * 构建标准查询参数（不包含分页）
     *
     * @param query 原始查询参数
     * @param projectId 项目ID（必须）
     * @return 标准化的查询参数
     */
    public static Map<String, Object> buildStandardParams(Map<String, Object> query, Long projectId) {
        if (projectId == null) {
            throw new IllegalArgumentException("projectId is required");
        }
        
        Map<String, Object> params = new HashMap<>();
        
        // 基础查询参数
        params.put("keyword", strOrNull(query.get("keyword")));
        params.put("projectId", projectId);
        
        return params;
    }
    
    /**
     * 校验必填参数
     *
     * @param value 参数值
     * @param paramName 参数名称
     * @throws IllegalArgumentException 参数为空时抛出异常
     */
    public static void requireNonNull(Object value, String paramName) {
        if (value == null) {
            throw new IllegalArgumentException(paramName + " is required");
        }
    }
    
    /**
     * 校验字符串必填参数
     *
     * @param value 参数值
     * @param paramName 参数名称
     * @throws IllegalArgumentException 参数为空时抛出异常
     */
    public static void requireNonBlank(String value, String paramName) {
        if (isBlank(value)) {
            throw new IllegalArgumentException(paramName + " is required");
        }
    }
} 