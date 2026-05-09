package com.ruoyi.dev.enums;

/**
 * 评估状态枚举
 * 
 * @author yxzz
 */
public enum EvaluationStatus {
    
    /** 未评估 */
    NOT_EVALUATED("NOT_EVALUATED", "未评估"),
    
    /** 评估中 */
    EVALUATING("EVALUATING", "评估中"),
    
    /** 已评估 */
    EVALUATED("EVALUATED", "已评估");
    
    private final String code;
    private final String info;
    
    EvaluationStatus(String code, String info) {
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
    public static EvaluationStatus getByCode(String code) {
        if (code == null) {
            return null;
        }
        
        for (EvaluationStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        
        return null;
    }
} 