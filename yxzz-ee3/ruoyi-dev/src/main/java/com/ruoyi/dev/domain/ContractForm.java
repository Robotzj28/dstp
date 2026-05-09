package com.ruoyi.dev.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 合同表单对象
 *
 * @author yxzz
 */
@Data
public class ContractForm {
    /** 合同名称 */
    private String name;
    
    /** 合同编号 */
    private String contractNo;
    
    /** 合同类型 */
    private String type;
    
    /** 合同金额（元） */
    private Double amount;
    
    /** 软件部分金额（元） */
    private Double softwareAmount;
    
    /** 签约日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date signDate;
    
    /** 合同期限 */
    private Integer duration;
    
    /** 合同期限单位（天/月/年） */
    private String durationUnit;
    
    /** 合同摘要 */
    private String summary;
    
    /** 甲方信息 */
    private ContractParty partyA;
    
    /** 乙方信息 */
    private ContractParty partyB;
    
    /** 回款条件 */
    private List<PaymentTerm> paymentTerms;
    
    /** 里程碑计划 */
    private List<Milestone> milestones;
    
    // 显式添加getter和setter方法以解决lombok可能的问题
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getContractNo() {
        return contractNo;
    }
    
    public void setContractNo(String contractNo) {
        this.contractNo = contractNo;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public ContractParty getPartyA() {
        return partyA;
    }
    
    public void setPartyA(ContractParty partyA) {
        this.partyA = partyA;
    }
    
    public ContractParty getPartyB() {
        return partyB;
    }
    
    public void setPartyB(ContractParty partyB) {
        this.partyB = partyB;
    }
    
    public List<PaymentTerm> getPaymentTerms() {
        return paymentTerms;
    }
    
    public void setPaymentTerms(List<PaymentTerm> paymentTerms) {
        this.paymentTerms = paymentTerms;
    }
    
    /**
     * 签约方信息
     */
    @Data
    public static class ContractParty {
        /** 单位名称 */
        private String name;
        
        /** 统一社会信用代码 */
        private String creditCode;
        
        /** 法定代表人 */
        private String legalRep;
        
        /** 联系人 */
        private String contact;
        
        /** 联系电话 */
        private String phone;
        
        /** 通讯地址 */
        private String address;
        
        // 显式添加getter和setter方法
        public String getName() {
            return name;
        }
        
        public void setName(String name) {
            this.name = name;
        }
        
        public String getCreditCode() {
            return creditCode;
        }
        
        public void setCreditCode(String creditCode) {
            this.creditCode = creditCode;
        }
        
        public String getLegalRep() {
            return legalRep;
        }
        
        public void setLegalRep(String legalRep) {
            this.legalRep = legalRep;
        }
        
        public String getContact() {
            return contact;
        }
        
        public void setContact(String contact) {
            this.contact = contact;
        }
        
        public String getPhone() {
            return phone;
        }
        
        public void setPhone(String phone) {
            this.phone = phone;
        }
        
        public String getAddress() {
            return address;
        }
        
        public void setAddress(String address) {
            this.address = address;
        }
    }
    
    /**
     * 回款条件
     */
    @Data
    public static class PaymentTerm {
        /** 回款阶段 */
        private String stage;
        
        /** 回款比例（%） */
        private Double percentage;
        
        /** 回款金额（元） */
        private Double amount;
        
        /** 回款条件 */
        private String condition;
        
        // 显式添加getter和setter方法
        public String getStage() {
            return stage;
        }
        
        public void setStage(String stage) {
            this.stage = stage;
        }
        
        public Double getPercentage() {
            return percentage;
        }
        
        public void setPercentage(Double percentage) {
            this.percentage = percentage;
        }
        
        public Double getAmount() {
            return amount;
        }
        
        public void setAmount(Double amount) {
            this.amount = amount;
        }
        
        public String getCondition() {
            return condition;
        }
        
        public void setCondition(String condition) {
            this.condition = condition;
        }
    }
    
    /**
     * 里程碑计划
     */
    @Data
    public static class Milestone {
        /** 里程碑名称 */
        private String name;
        
        /** 计划完成日期 */
        @JsonFormat(pattern = "yyyy-MM-dd")
        private Date plannedDate;
        
        /** 交付物 */
        private String deliverables;
        
        // 显式添加getter和setter方法
        public String getName() {
            return name;
        }
        
        public void setName(String name) {
            this.name = name;
        }
        
        public Date getPlannedDate() {
            return plannedDate;
        }
        
        public void setPlannedDate(Date plannedDate) {
            this.plannedDate = plannedDate;
        }
        
        public String getDeliverables() {
            return deliverables;
        }
        
        public void setDeliverables(String deliverables) {
            this.deliverables = deliverables;
        }
    }
    
    public Double getAmount() {
        return amount;
    }
    
    public void setAmount(Double amount) {
        this.amount = amount;
    }
    
    public Double getSoftwareAmount() {
        return softwareAmount;
    }
    
    public void setSoftwareAmount(Double softwareAmount) {
        this.softwareAmount = softwareAmount;
    }
    
    public Date getSignDate() {
        return signDate;
    }
    
    public void setSignDate(Date signDate) {
        this.signDate = signDate;
    }
    
    public Integer getDuration() {
        return duration;
    }
    
    public void setDuration(Integer duration) {
        this.duration = duration;
    }
    
    public String getDurationUnit() {
        return durationUnit;
    }
    
    public void setDurationUnit(String durationUnit) {
        this.durationUnit = durationUnit;
    }
    
    public String getSummary() {
        return summary;
    }
    
    public void setSummary(String summary) {
        this.summary = summary;
    }
    
    public List<Milestone> getMilestones() {
        return milestones;
    }
    
    public void setMilestones(List<Milestone> milestones) {
        this.milestones = milestones;
    }
}