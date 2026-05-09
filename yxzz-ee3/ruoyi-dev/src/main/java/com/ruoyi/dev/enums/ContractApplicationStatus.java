package com.ruoyi.dev.enums;

/**
 * 合同申请状态枚举
 * 
 * @author yxzz
 */
public enum ContractApplicationStatus {
    
    /** 未申请 */
    NOT_APPLIED("NOT_APPLIED", "未申请"),
    
    /** 草稿 */
    DRAFT("DRAFT", "草稿"),
    
    /** 已提交 */
    SUBMITTED("SUBMITTED", "已提交");
    
    private final String code;
    private final String info;
    
    ContractApplicationStatus(String code, String info) {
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
    public static ContractApplicationStatus getByCode(String code) {
        if (code == null) {
            return null;
        }
        
        for (ContractApplicationStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        
        return null;
    }
} 