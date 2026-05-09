package com.ruoyi.dev.domain;

import java.util.List;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * 测试用例管理表 test_cases
 * 
 * @author ruoyi
 */
public class TestCase extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 测试用例ID */
    @Excel(name = "测试用例ID", cellType = Excel.ColumnType.NUMERIC)
    private Long id;

    /** 项目ID */
    @Excel(name = "项目ID")
    private Long projectId;

    /** 功能点ID */
    @Excel(name = "功能点ID")
    private Long functionListId;

    /** 功能点名称 */
    @Excel(name = "功能点名称")
    @Size(max = 255, message = "功能点名称长度不能超过255个字符")
    private String functionPoints;

    /** 菜单ID */
    @Excel(name = "菜单ID")
    private Long menuId;

    /** 菜单名称 */
    @Excel(name = "菜单名称")
    @Size(max = 255, message = "菜单名称长度不能超过255个字符")
    private String menuName;

    /** 维护人姓名 */
    @Excel(name = "维护人")
    @Size(max = 64, message = "维护人长度不能超过64个字符")
    private String operateUserName;

    /** 测试类型(1/2/3/4/5) */
    @Excel(name = "测试类型", readConverterExp = "1=功能性测试,2=性能测试,3=接口测试,4=安装部署测试,5=其他")
    private String testType;

    /** 新增方式(1/2) */
    @Excel(name = "新增方式", readConverterExp = "1=新增,2=生成")
    private String addType;

    /** 测试用例状态(0/1/2/3) */
    @Excel(name = "状态", readConverterExp = "0=待测试,1=已通过,2=不通过,3=已废弃")
    private String status;

    /** 删除标志（0代表存在 1代表删除） */
    private String delFlag;

    /** 测试步骤列表 */
    private List<TestStep> testSteps;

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

    public Long getFunctionListId()
    {
        return functionListId;
    }

    public void setFunctionListId(Long functionListId)
    {
        this.functionListId = functionListId;
    }

    public String getFunctionPoints()
    {
        return functionPoints;
    }

    public void setFunctionPoints(String functionPoints)
    {
        this.functionPoints = functionPoints;
    }

    public Long getMenuId()
    {
        return menuId;
    }

    public void setMenuId(Long menuId)
    {
        this.menuId = menuId;
    }

    public String getMenuName()
    {
        return menuName;
    }

    public void setMenuName(String menuName)
    {
        this.menuName = menuName;
    }

    public String getOperateUserName()
    {
        return operateUserName;
    }

    public void setOperateUserName(String operateUserName)
    {
        this.operateUserName = operateUserName;
    }

    public String getTestType()
    {
        return testType;
    }

    public void setTestType(String testType)
    {
        this.testType = testType;
    }

    public String getAddType()
    {
        return addType;
    }

    public void setAddType(String addType)
    {
        this.addType = addType;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getDelFlag()
    {
        return delFlag;
    }

    public void setDelFlag(String delFlag)
    {
        this.delFlag = delFlag;
    }

    public List<TestStep> getTestSteps()
    {
        return testSteps;
    }

    public void setTestSteps(List<TestStep> testSteps)
    {
        this.testSteps = testSteps;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("projectId", getProjectId())
            .append("functionListId", getFunctionListId())
            .append("functionPoints", getFunctionPoints())
            .append("menuId", getMenuId())
            .append("menuName", getMenuName())
            .append("operateUserName", getOperateUserName())
            .append("testType", getTestType())
            .append("addType", getAddType())
            .append("status", getStatus())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
