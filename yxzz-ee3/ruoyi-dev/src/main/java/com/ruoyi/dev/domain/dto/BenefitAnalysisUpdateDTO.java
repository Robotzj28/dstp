package com.ruoyi.dev.domain.dto;

import java.math.BigDecimal;

/**
 * 收益成本分析更新DTO
 *
 * @author yxzz
 */
public class BenefitAnalysisUpdateDTO {
    
    /** 收益成本分析ID */
    private Long benefitAnalysisId;
    
    /** 成本法金额 */
    private BigDecimal costMethodAmount;
    
    /** 人均产值法金额 */
    private BigDecimal perCapitaOutputAmount;
    
    /** 税率(%) */
    private BigDecimal taxRate;
    
    /** 核算规则ID */
    private Long calculationRuleId;

    public Long getBenefitAnalysisId() {
        return benefitAnalysisId;
    }

    public void setBenefitAnalysisId(Long benefitAnalysisId) {
        this.benefitAnalysisId = benefitAnalysisId;
    }

    public BigDecimal getCostMethodAmount() {
        return costMethodAmount;
    }

    public void setCostMethodAmount(BigDecimal costMethodAmount) {
        this.costMethodAmount = costMethodAmount;
    }

    public BigDecimal getPerCapitaOutputAmount() {
        return perCapitaOutputAmount;
    }

    public void setPerCapitaOutputAmount(BigDecimal perCapitaOutputAmount) {
        this.perCapitaOutputAmount = perCapitaOutputAmount;
    }

    public BigDecimal getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(BigDecimal taxRate) {
        this.taxRate = taxRate;
    }

    public Long getCalculationRuleId() {
        return calculationRuleId;
    }

    public void setCalculationRuleId(Long calculationRuleId) {
        this.calculationRuleId = calculationRuleId;
    }
}