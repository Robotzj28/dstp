package com.ruoyi.dev.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 项目回款阶段对象 project_payment_stage
 *
 * @author yxzz
 */
@Data
public class ProjectPaymentStage implements Serializable {
    
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;
    
    /** 回款条件ID */
    private Long paymentInfoId;
    
    /** 阶段名称 */
    private String name;
    
    /** 回款比例 */
    private BigDecimal percentage;
    
    /** 金额 */
    private BigDecimal amount;
    
    /** 预计回款日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date date;
    
    /** 回款条件 */
    private String statusCondition ;
    
    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;
    
    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;
    
    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;
    
    // 显式添加getter和setter方法以解决lombok可能的问题
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public BigDecimal getPercentage() {
        return percentage;
    }
    
    public void setPercentage(BigDecimal percentage) {
        this.percentage = percentage;
    }
    
    public BigDecimal getAmount() {
        return amount;
    }
    
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
    
    public String getStatusCondition() {
        return statusCondition;
    }
    
    public void setStatusCondition(String statusCondition) {
        this.statusCondition = statusCondition;
    }
    
    public Date getCreateTime() {
        return createTime;
    }
    
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
    
    public Date getUpdateTime() {
        return updateTime;
    }
    
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
    
    public String getDelFlag() {
        return delFlag;
    }
    
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }
}