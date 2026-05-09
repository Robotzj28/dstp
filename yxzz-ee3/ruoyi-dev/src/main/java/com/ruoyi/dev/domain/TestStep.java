package com.ruoyi.dev.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 测试步骤表 test_steps
 * 
 * @author ruoyi
 */
public class TestStep
{

    /** 测试步骤ID */
    @Excel(name = "测试步骤ID", cellType = Excel.ColumnType.NUMERIC)
    private Long id;

    /** 测试用例ID */
    @Excel(name = "测试用例ID")
    private Long testCaseId;

    /** 步骤序号 */
    @Excel(name = "步骤序号")
    private Integer stepNumber;

    /** 操作步骤描述 */
    @Excel(name = "操作步骤")
    private String action;

    /** 预期结果描述 */
    @Excel(name = "预期结果")
    private String expected;

    /** 实际结果描述 */
    @Excel(name = "实际结果")
    private String actual;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private java.util.Date createTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private java.util.Date updateTime;

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getTestCaseId()
    {
        return testCaseId;
    }

    public void setTestCaseId(Long testCaseId)
    {
        this.testCaseId = testCaseId;
    }

    public Integer getStepNumber()
    {
        return stepNumber;
    }

    public void setStepNumber(Integer stepNumber)
    {
        this.stepNumber = stepNumber;
    }

    public String getAction()
    {
        return action;
    }

    public void setAction(String action)
    {
        this.action = action;
    }

    public String getExpected()
    {
        return expected;
    }

    public void setExpected(String expected)
    {
        this.expected = expected;
    }

    public String getActual()
    {
        return actual;
    }

    public void setActual(String actual)
    {
        this.actual = actual;
    }

    public java.util.Date getCreateTime()
    {
        return createTime;
    }

    public void setCreateTime(java.util.Date createTime)
    {
        this.createTime = createTime;
    }

    public java.util.Date getUpdateTime()
    {
        return updateTime;
    }

    public void setUpdateTime(java.util.Date updateTime)
    {
        this.updateTime = updateTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("testCaseId", getTestCaseId())
            .append("stepNumber", getStepNumber())
            .append("action", getAction())
            .append("expected", getExpected())
            .append("actual", getActual())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
