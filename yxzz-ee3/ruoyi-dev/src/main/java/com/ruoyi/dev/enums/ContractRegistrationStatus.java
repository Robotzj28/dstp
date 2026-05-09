package com.ruoyi.dev.enums;

/**
 * 合同登记状态枚举
 * 
 * @author yxzz
 */
public enum ContractRegistrationStatus {
    
    /** 未登记 */
    UNREGISTERED("UNREGISTERED", "未登记"),
    
    /** 已登记 */
    REGISTERED("REGISTERED", "已登记");
    
    private final String code;
    private final String info;
    
    ContractRegistrationStatus(String code, String info) {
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
    public static ContractRegistrationStatus getByCode(String code) {
        if (code == null) {
            return null;
        }
        
        for (ContractRegistrationStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        
        return null;
    }
} 