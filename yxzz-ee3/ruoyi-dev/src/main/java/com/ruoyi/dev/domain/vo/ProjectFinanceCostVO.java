package com.ruoyi.dev.domain.vo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * 项目财务成本核算视图对象
 *
 * @author yxzz
 */
public class ProjectFinanceCostVO implements Serializable {
    
    private static final long serialVersionUID = 1L;

    /** 总成本 */
    private BigDecimal totalCost;
    
    /** 部门成本信息列表 */
    private List<DepartmentCost> departments;
    
    // getter和setter方法
    public BigDecimal getTotalCost() {
        return totalCost;
    }
    
    public void setTotalCost(BigDecimal totalCost) {
        this.totalCost = totalCost;
    }
    
    public List<DepartmentCost> getDepartments() {
        return departments;
    }
    
    public void setDepartments(List<DepartmentCost> departments) {
        this.departments = departments;
    }
    
    /**
     * 部门成本信息
     */
    public static class DepartmentCost implements Serializable {
        
        private static final long serialVersionUID = 1L;
        
        /** 部门ID */
        private String departmentId;
        
        /** 部门名称 */
        private String departmentName;
        
        /** 部门人员成本信息列表 */
        private List<MemberCost> members;
        
        /** 部门人员数量 */
        private Integer memberCount;
        
        /** 部门总成本 */
        private BigDecimal departmentTotalCost;
        
        /** 部门总工期 */
        private Integer departmentTotalDuration;
        
        // getter和setter方法
        public String getDepartmentId() {
            return departmentId;
        }
        
        public void setDepartmentId(String departmentId) {
            this.departmentId = departmentId;
        }
        
        public String getDepartmentName() {
            return departmentName;
        }
        
        public void setDepartmentName(String departmentName) {
            this.departmentName = departmentName;
        }
        
        public List<MemberCost> getMembers() {
            return members;
        }
        
        public void setMembers(List<MemberCost> members) {
            this.members = members;
        }
        
        public Integer getMemberCount() {
            return memberCount;
        }
        
        public void setMemberCount(Integer memberCount) {
            this.memberCount = memberCount;
        }
        
        public BigDecimal getDepartmentTotalCost() {
            return departmentTotalCost;
        }
        
        public void setDepartmentTotalCost(BigDecimal departmentTotalCost) {
            this.departmentTotalCost = departmentTotalCost;
        }
        
        public Integer getDepartmentTotalDuration() {
            return departmentTotalDuration;
        }
        
        public void setDepartmentTotalDuration(Integer departmentTotalDuration) {
            this.departmentTotalDuration = departmentTotalDuration;
        }
    }
    
    /**
     * 人员成本信息
     */
    public static class MemberCost implements Serializable {
        
        private static final long serialVersionUID = 1L;
        
        /** ID */
        private Long id;
        
        /** 序号 */
        private Integer itemNo;
        
        /** 人员名称 */
        private String name;
        
        /** 岗位 */
        private String position;
        
        /** 基本工资 */
        private BigDecimal baseSalary;
        
        /** 岗位工资 */
        private BigDecimal positionSalary;
        
        /** 绩效工资 */
        private BigDecimal performanceSalary;
        
        /** 小计 */
        private BigDecimal subtotal;
        
        /** 社保及公积金 */
        private BigDecimal socialInsurance;
        
        /** 工期 */
        private Integer duration;
        
        /** 总成本 */
        private BigDecimal totalCost;
        
        // getter和setter方法
        public Long getId() {
            return id;
        }
        
        public void setId(Long id) {
            this.id = id;
        }
        
        public Integer getItemNo() {
            return itemNo;
        }
        
        public void setItemNo(Integer itemNo) {
            this.itemNo = itemNo;
        }
        
        public String getName() {
            return name;
        }
        
        public void setName(String name) {
            this.name = name;
        }
        
        public String getPosition() {
            return position;
        }
        
        public void setPosition(String position) {
            this.position = position;
        }
        
        public BigDecimal getBaseSalary() {
            return baseSalary;
        }
        
        public void setBaseSalary(BigDecimal baseSalary) {
            this.baseSalary = baseSalary;
        }
        
        public BigDecimal getPositionSalary() {
            return positionSalary;
        }
        
        public void setPositionSalary(BigDecimal positionSalary) {
            this.positionSalary = positionSalary;
        }
        
        public BigDecimal getPerformanceSalary() {
            return performanceSalary;
        }
        
        public void setPerformanceSalary(BigDecimal performanceSalary) {
            this.performanceSalary = performanceSalary;
        }
        
        public BigDecimal getSubtotal() {
            return subtotal;
        }
        
        public void setSubtotal(BigDecimal subtotal) {
            this.subtotal = subtotal;
        }
        
        public BigDecimal getSocialInsurance() {
            return socialInsurance;
        }
        
        public void setSocialInsurance(BigDecimal socialInsurance) {
            this.socialInsurance = socialInsurance;
        }
        
        public Integer getDuration() {
            return duration;
        }
        
        public void setDuration(Integer duration) {
            this.duration = duration;
        }
        
        public BigDecimal getTotalCost() {
            return totalCost;
        }
        
        public void setTotalCost(BigDecimal totalCost) {
            this.totalCost = totalCost;
        }
    }
}