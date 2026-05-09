package com.ruoyi.dev.enums;

/**
 * 文档类型枚举
 * 
 * @author ruoyi
 * @date 2024-05-22
 */
public enum DocumentationType {
    /**
     * 系统操作说明
     */
    SYSTEM_OPERATION("system_operation", "系统操作说明"),
    
    /**
     * 用户指南
     */
    USER_GUIDE("user_guide", "用户指南"),
    
    /**
     * 管理员手册
     */
    ADMIN_MANUAL("admin_manual", "管理员手册"),
    
    /**
     * 开发文档
     */
    DEVELOPMENT_DOC("dev_doc", "开发文档"),
    
    /**
     * API文档
     */
    API_DOC("api_doc", "API文档");

    private final String code;
    private final String name;

    DocumentationType(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    /**
     * 根据编码获取枚举
     * 
     * @param code 编码
     * @return 枚举对象
     */
    public static DocumentationType getByCode(String code) {
        if (code == null) {
            return null;
        }
        for (DocumentationType type : values()) {
            if (type.code.equals(code)) {
                return type;
            }
        }
        return null;
    }
}