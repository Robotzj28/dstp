package com.ruoyi.dev.domain.vo;

import java.io.Serializable;
import java.util.List;

/**
 * 项目人力资源配置视图对象
 *
 * @author yxzz
 */
public class ProjectResourceVO implements Serializable {
    
    private static final long serialVersionUID = 1L;

    /** 总工作量 */
    private Integer totalWorkload;
    
    /** 总人数 */
    private Integer total;
    
    /** 部门资源信息列表 */
    private List<DepartmentResource> departments;
    
    // getter和setter方法
    public Integer getTotalWorkload() {
        return totalWorkload;
    }
    
    public void setTotalWorkload(Integer totalWorkload) {
        this.totalWorkload = totalWorkload;
    }
    
    public Integer getTotal() {
        return total;
    }
    
    public void setTotal(Integer total) {
        this.total = total;
    }
    
    public List<DepartmentResource> getDepartments() {
        return departments;
    }
    
    public void setDepartments(List<DepartmentResource> departments) {
        this.departments = departments;
    }
    
    /**
     * 部门资源信息
     */
    public static class DepartmentResource implements Serializable {
        
        private static final long serialVersionUID = 1L;
        
        /** 部门ID */
        private String departmentId;
        
        /** 部门名称 */
        private String departmentName;
        
        /** 部门人员信息列表 */
        private List<MemberResource> members;
        
        /** 部门总人数 */
        private Integer totalMembers;
        
        /** 部门总工作量 */
        private Integer totalWorkload;
        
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
        
        public List<MemberResource> getMembers() {
            return members;
        }
        
        public void setMembers(List<MemberResource> members) {
            this.members = members;
        }
        
        public Integer getTotalMembers() {
            return totalMembers;
        }
        
        public void setTotalMembers(Integer totalMembers) {
            this.totalMembers = totalMembers;
        }
        
        public Integer getTotalWorkload() {
            return totalWorkload;
        }
        
        public void setTotalWorkload(Integer totalWorkload) {
            this.totalWorkload = totalWorkload;
        }
    }
    
    /**
     * 人员资源信息
     */
    public static class MemberResource implements Serializable {
        
        private static final long serialVersionUID = 1L;
        
        /** 工作项ID */
        private Long id;
        
        /** 序号 */
        private Integer itemNo;
        
        /** 人员名称 */
        private String name;
        
        /** 岗位 */
        private String position;
        
        /** 工作职责 */
        private String workResponsibility;
        
        /** 计划工期 */
        private Integer plannedDuration;
        
        /** 工作项类型 */
        private String workItemType;
        
        /** 预计开始日期 */
        private String estimatedStartDate;
        
        /** 预计结束日期 */
        private String estimatedEndDate;
        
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
        
        public String getWorkResponsibility() {
            return workResponsibility;
        }
        
        public void setWorkResponsibility(String workResponsibility) {
            this.workResponsibility = workResponsibility;
        }
        
        public Integer getPlannedDuration() {
            return plannedDuration;
        }
        
        public void setPlannedDuration(Integer plannedDuration) {
            this.plannedDuration = plannedDuration;
        }
        
        public String getWorkItemType() {
            return workItemType;
        }
        
        public void setWorkItemType(String workItemType) {
            this.workItemType = workItemType;
        }
        
        public String getEstimatedStartDate() {
            return estimatedStartDate;
        }
        
        public void setEstimatedStartDate(String estimatedStartDate) {
            this.estimatedStartDate = estimatedStartDate;
        }
        
        public String getEstimatedEndDate() {
            return estimatedEndDate;
        }
        
        public void setEstimatedEndDate(String estimatedEndDate) {
            this.estimatedEndDate = estimatedEndDate;
        }
    }
}