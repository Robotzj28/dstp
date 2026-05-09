package com.ruoyi.dev.enums;

/**
 * 需求处理结果枚举
 * 
 * @author ruoyi
 */
public enum RequirementResult {
    
    /** 待处理 */
    PENDING("0", "待处理"),
    
    /** 已采纳 */
    ACCEPTED("1", "已采纳"),
    
    /** 部分采纳 */
    PARTIALLY_ACCEPTED("2", "部分采纳"),
    
    /** 已拒绝 */
    REJECTED("3", "已拒绝"),
    
    /** 需补充 */
    NEEDS_SUPPLEMENT("4", "需补充");

    private final String code;
    private final String info;

    RequirementResult(String code, String info) {
        this.code = code;
        this.info = info;
    }

    public String getCode() {
        return code;
    }

    public String getInfo() {
        return info;
    }

    /**
     * 根据代码获取枚举
     */
    public static RequirementResult getByCode(String code) {
        for (RequirementResult result : values()) {
            if (result.getCode().equals(code)) {
                return result;
            }
        }
        return null;
    }

    /**
     * 根据代码获取描述
     */
    public static String getInfoByCode(String code) {
        RequirementResult result = getByCode(code);
        return result != null ? result.getInfo() : null;
    }
}
