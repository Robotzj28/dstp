package com.ruoyi.dev.enums;

import java.util.Arrays;

/**
 * 项目阶段枚举
 *
 * @author yxzz
 */
public enum ProjectStage {
    
    PROJECT_APPLICATION(1, "立项申请", "Project application"),
    REQUIREMENTS_ASSESSMENT(2, "需求评估", "Requirements assessment"),
    PROJECT_REVIEW(3, "项目评审", "Project review"),
    CONTRACT_APPLICATION(4, "合同申请", "Contract application"),
    CONTRACT_REVIEW(5, "合同评审", "Contract review"),
    CONTRACT_REGISTRATION(6, "合同登记", "Contract registration"),
    EXECUTION_PLAN(7, "执行计划", "Execution plan"),
    RESOURCE_ALLOCATION(8, "人力资源配置", "Resource allocation"),
    LAUNCH_REVIEW(9, "启动评审", "Launch review");
    
    private final Integer code;
    private final String chineseName;
    private final String englishName;
    
    ProjectStage(Integer code, String chineseName, String englishName) {
        this.code = code;
        this.chineseName = chineseName;
        this.englishName = englishName;
    }
    
    public Integer getCode() {
        return code;
    }
    
    public String getChineseName() {
        return chineseName;
    }
    
    public String getEnglishName() {
        return englishName;
    }
    
    /**
     * 根据编码获取枚举
     *
     * @param code 编码
     * @return 枚举
     */
    public static ProjectStage getByCode(Integer code) {
        return Arrays.stream(ProjectStage.values())
                .filter(stage -> stage.getCode().equals(code))
                .findFirst()
                .orElse(PROJECT_APPLICATION);
    }
    
    /**
     * 判断当前阶段是否大于等于指定阶段
     *
     * @param stage 指定阶段
     * @return 如果当前阶段大于等于指定阶段，则返回true
     */
    public boolean isGreaterOrEqual(ProjectStage stage) {
        return this.code >= stage.code;
    }
} 