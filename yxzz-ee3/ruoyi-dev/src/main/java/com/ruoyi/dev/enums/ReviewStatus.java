package com.ruoyi.dev.enums;

/**
 * 评审状态枚举
 * 
 * @author yxzz
 */
public enum ReviewStatus {
    
    /** 待评审 */
    PENDING("PENDING", "待评审"),
    
    /** 评审中 */
    IN_PROGRESS("IN_PROGRESS", "评审中"),
    
    /** 评审通过 */
    APPROVED("APPROVED", "评审通过"),
    
    /** 评审不通过 */
    REJECTED("REJECTED", "评审不通过");
    
    private final String code;
    private final String info;
    
    ReviewStatus(String code, String info) {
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
    public static ReviewStatus getByCode(String code) {
        if (code == null) {
            return null;
        }
        
        for (ReviewStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        
        return null;
    }
} 