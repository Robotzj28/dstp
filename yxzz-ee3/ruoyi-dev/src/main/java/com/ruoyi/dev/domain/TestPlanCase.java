package com.ruoyi.dev.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import jakarta.validation.constraints.NotNull;

/**
 * 测试计划用例关联表 test_plan_cases
 * 
 * @author ruoyi
 */
public class TestPlanCase extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 关联ID */
    @Excel(name = "关联ID", cellType = Excel.ColumnType.NUMERIC)
    private Long id;

    /** 测试计划ID */
    @Excel(name = "测试计划ID")
    @NotNull(message = "测试计划ID不能为空")
    private Long testPlanId;

    /** 测试用例ID */
    @Excel(name = "测试用例ID")
    @NotNull(message = "测试用例ID不能为空")
    private Long testCaseId;

    /** 执行状态(0待执行/1已通过/2不通过/3跳过) */
    @Excel(name = "执行状态", readConverterExp = "0=待执行,1=已通过,2=不通过,3=跳过")
    private String executionStatus;

    /** 执行结果备注 */
    @Excel(name = "执行结果备注")
    private String executionResult;

    /** 执行人 */
    @Excel(name = "执行人")
    private String executeBy;

    /** 执行时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "执行时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date executeTime;

    /** 测试用例信息（关联查询时使用） */
    private TestCase testCase;

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getTestPlanId()
    {
        return testPlanId;
    }

    public void setTestPlanId(Long testPlanId)
    {
        this.testPlanId = testPlanId;
    }

    public Long getTestCaseId()
    {
        return testCaseId;
    }

    public void setTestCaseId(Long testCaseId)
    {
        this.testCaseId = testCaseId;
    }

    public String getExecutionStatus()
    {
        return executionStatus;
    }

    public void setExecutionStatus(String executionStatus)
    {
        this.executionStatus = executionStatus;
    }

    public String getExecutionResult()
    {
        return executionResult;
    }

    public void setExecutionResult(String executionResult)
    {
        this.executionResult = executionResult;
    }

    public String getExecuteBy()
    {
        return executeBy;
    }

    public void setExecuteBy(String executeBy)
    {
        this.executeBy = executeBy;
    }

    public Date getExecuteTime()
    {
        return executeTime;
    }

    public void setExecuteTime(Date executeTime)
    {
        this.executeTime = executeTime;
    }

    public TestCase getTestCase()
    {
        return testCase;
    }

    public void setTestCase(TestCase testCase)
    {
        this.testCase = testCase;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("testPlanId", getTestPlanId())
            .append("testCaseId", getTestCaseId())
            .append("executionStatus", getExecutionStatus())
            .append("executionResult", getExecutionResult())
            .append("executeBy", getExecuteBy())
            .append("executeTime", getExecuteTime())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
