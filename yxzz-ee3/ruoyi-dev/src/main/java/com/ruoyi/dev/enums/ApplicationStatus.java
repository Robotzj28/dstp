package com.ruoyi.dev.enums;

/**
 * 立项申请状态枚举
 * 
 * @author yxzz
 */
public enum ApplicationStatus {
    
    /** 草稿 */
    DRAFT("DRAFT", "草稿"),
    
    /** 已提交 */
    SUBMITTED("SUBMITTED", "已提交"),
    
    /** 待评估 */
    PENDING_ASSESSMENT("PENDING_ASSESSMENT", "待评估");
    
    private final String code;
    private final String info;
    
    ApplicationStatus(String code, String info) {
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
    public static ApplicationStatus getByCode(String code) {
        if (code == null) {
            return null;
        }
        
        for (ApplicationStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        
        return null;
    }
} 