package com.ruoyi.dev.enums;

/**
 * 合同评审状态枚举
 * 
 * @author yxzz
 */
public enum ContractReviewStatus {
    
    /** 未评审 */
    NOT_REVIEWED("NOT_REVIEWED", "未评审"),
    
    /** 评审中 */
    REVIEWING("REVIEWING", "评审中"),
    
    /** 评审通过 */
    APPROVED("APPROVED", "评审通过"),
    
    /** 评审不通过 */
    REJECTED("REJECTED", "评审不通过");
    
    private final String code;
    private final String info;
    
    ContractReviewStatus(String code, String info) {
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
    public static ContractReviewStatus getByCode(String code) {
        if (code == null) {
            return null;
        }
        
        for (ContractReviewStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        
        return null;
    }
} 