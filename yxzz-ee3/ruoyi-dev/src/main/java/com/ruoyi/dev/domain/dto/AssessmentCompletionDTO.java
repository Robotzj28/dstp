package com.ruoyi.dev.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 评估完成DTO
 *
 * @author yxzz
 */
public class AssessmentCompletionDTO {
    
    /** 评估结论 */
    @NotBlank(message = "评估结论不能为空")
    private String conclusion;
    
    /** 评估人ID */
    @NotNull(message = "评估人ID不能为空")
    private String evaluationUserId;
    
    /** 评估人 */
    @NotBlank(message = "评估人不能为空")
    private String evaluationUser;

    public String getConclusion() {
        return conclusion;
    }

    public void setConclusion(String conclusion) {
        this.conclusion = conclusion;
    }

    public String getEvaluationUserId() {
        return evaluationUserId;
    }

    public void setEvaluationUserId(String evaluationUserId) {
        this.evaluationUserId = evaluationUserId;
    }

    public String getEvaluationUser() {
        return evaluationUser;
    }

    public void setEvaluationUser(String evaluationUser) {
        this.evaluationUser = evaluationUser;
    }
}