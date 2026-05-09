package com.ruoyi.dev.enums;

/**
 * 评审项状态枚举
 *
 * @author yxzz
 */
public enum ReviewItemStatus {
    
    PENDING("PENDING", "待评审"),
    PASSED("PASSED", "通过"),
    REJECTED("REJECTED", "未通过");
    
    private final String code;
    private final String info;
    
    ReviewItemStatus(String code, String info) {
        this.code = code;
        this.info = info;
    }
    
    public String getCode() {
        return code;
    }
    
    public String getInfo() {
        return info;
    }
}