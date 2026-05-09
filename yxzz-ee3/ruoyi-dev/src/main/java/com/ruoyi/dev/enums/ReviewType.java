package com.ruoyi.dev.enums;

/**
 * 评审类型枚举
 *
 * @author yxzz
 */
public enum ReviewType {
    
    APPLICATION(1L, "立项申请"),
    REQUIREMENT(2L, "需求评估"),
    RESOURCE(3L, "人力资源配置"),
    FINANCE(4L, "财务成本核算"),
    BENEFIT(5L, "项目收益分析"),
    PRICING(6L, "项目报价计划"),
    
    // 合同评审项
    CONTRACT_QUOTATION(7L, "报价单"),
    CONTRACT_TECHNICAL(8L, "技术要求"),
    CONTRACT_PAYMENT(9L, "回款条件"),
    CONTRACT_SCHEDULE(10L, "进度要求"),
    CONTRACT_DOCUMENT(11L, "预签文件"),
    CONTRACT_BENEFIT(12L, "项目收益分析");
    
    private final Long id;
    private final String name;
    
    ReviewType(Long id, String name) {
        this.id = id;
        this.name = name;
    }
    
    public Long getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
    
    /**
     * 根据ID获取评审类型
     *
     * @param id 评审类型ID
     * @return 评审类型
     */
    public static ReviewType getById(Long id) {
        for (ReviewType type : values()) {
            if (type.getId().equals(id)) {
                return type;
            }
        }
        return null;
    }
} 