package com.ruoyi.dev.domain;

import java.util.Date;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * 测试计划管理表 test_plans
 * 
 * @author ruoyi
 */
public class TestPlan extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 测试计划ID */
    @Excel(name = "测试计划ID", cellType = Excel.ColumnType.NUMERIC)
    private Long id;

    /** 项目ID */
    @Excel(name = "项目ID")
    @NotNull(message = "项目ID不能为空")
    private Long projectId;

    /** 计划名称 */
    @Excel(name = "计划名称")
    @NotBlank(message = "计划名称不能为空")
    @Size(max = 255, message = "计划名称长度不能超过255个字符")
    private String planName;

    /** 责任人ID */
    @Excel(name = "责任人ID")
    @NotNull(message = "责任人ID不能为空")
    private Long testUserId;

    /** 责任人姓名 */
    @Excel(name = "责任人姓名")
    @NotBlank(message = "责任人姓名不能为空")
    @Size(max = 64, message = "责任人姓名长度不能超过64个字符")
    private String testUserName;

    /** 计划完成时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "计划完成时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date planEndDate;

    /** 实际完成时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "实际完成时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date actualEndDate;

    /** 计划状态(0待测试/1通过/2不通过/3暂缓) */
    @Excel(name = "计划状态", readConverterExp = "0=待测试,1=通过,2=不通过,3=暂缓")
    private String planStatus;

    /** 计划描述 */
    @Excel(name = "计划描述")
    private String description;

    /** 删除标志（0代表存在 1代表删除） */
    private String delFlag;

    /** 关联的测试用例 */
    private List<TestCase> testCases;

    /** 关联的测试用例ID数组（用于新增和修改时的关联） */
    private List<Long> testCaseIds;

    /** 测试用例统计数据 */
    private Integer testCaseCount;
    private Integer passedCaseCount;
    private Integer failedCaseCount;
    private Integer pendingCaseCount;

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getProjectId()
    {
        return projectId;
    }

    public void setProjectId(Long projectId)
    {
        this.projectId = projectId;
    }

    public String getPlanName()
    {
        return planName;
    }

    public void setPlanName(String planName)
    {
        this.planName = planName;
    }

    public Long getTestUserId()
    {
        return testUserId;
    }

    public void setTestUserId(Long testUserId)
    {
        this.testUserId = testUserId;
    }

    public String getTestUserName()
    {
        return testUserName;
    }

    public void setTestUserName(String testUserName)
    {
        this.testUserName = testUserName;
    }

    public Date getPlanEndDate()
    {
        return planEndDate;
    }

    public void setPlanEndDate(Date planEndDate)
    {
        this.planEndDate = planEndDate;
    }

    public Date getActualEndDate()
    {
        return actualEndDate;
    }

    public void setActualEndDate(Date actualEndDate)
    {
        this.actualEndDate = actualEndDate;
    }

    public String getPlanStatus()
    {
        return planStatus;
    }

    public void setPlanStatus(String planStatus)
    {
        this.planStatus = planStatus;
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    public String getDelFlag()
    {
        return delFlag;
    }

    public void setDelFlag(String delFlag)
    {
        this.delFlag = delFlag;
    }

    public List<TestCase> getTestCases()
    {
        return testCases;
    }

    public void setTestCases(List<TestCase> testCases)
    {
        this.testCases = testCases;
    }



    public Integer getTestCaseCount()
    {
        return testCaseCount;
    }

    public void setTestCaseCount(Integer testCaseCount)
    {
        this.testCaseCount = testCaseCount;
    }

    public Integer getPassedCaseCount()
    {
        return passedCaseCount;
    }

    public void setPassedCaseCount(Integer passedCaseCount)
    {
        this.passedCaseCount = passedCaseCount;
    }

    public Integer getFailedCaseCount()
    {
        return failedCaseCount;
    }

    public void setFailedCaseCount(Integer failedCaseCount)
    {
        this.failedCaseCount = failedCaseCount;
    }

    public Integer getPendingCaseCount()
    {
        return pendingCaseCount;
    }

    public void setPendingCaseCount(Integer pendingCaseCount)
    {
        this.pendingCaseCount = pendingCaseCount;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("projectId", getProjectId())
            .append("planName", getPlanName())
            .append("testUserId", getTestUserId())
            .append("testUserName", getTestUserName())
            .append("planEndDate", getPlanEndDate())
            .append("actualEndDate", getActualEndDate())
            .append("planStatus", getPlanStatus())
            .append("description", getDescription())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }

    public List<Long> getTestCaseIds() {
        return testCaseIds;
    }

    public void setTestCaseIds(List<Long> testCaseIds) {
        this.testCaseIds = testCaseIds;
    }
}
