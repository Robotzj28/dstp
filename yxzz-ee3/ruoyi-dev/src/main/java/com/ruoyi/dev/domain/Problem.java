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
 * 问题清单管理表 problems
 * 
 * @author ruoyi
 */
public class Problem extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 问题ID */
    @Excel(name = "问题ID", cellType = Excel.ColumnType.NUMERIC)
    private Long id;

    /** 项目ID */
    @Excel(name = "项目ID")
    @NotNull(message = "项目ID不能为空")
    private Long projectId;

    /** 菜单ID */
    @Excel(name = "菜单ID")
    private String menuId;

    /** 菜单名称 */
    @Excel(name = "菜单名称")
    @NotBlank(message = "菜单名称不能为空")
    @Size(max = 255, message = "菜单名称长度不能超过255个字符")
    private String menuName;

    /** 提出时间（映射create_time） */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "提出时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date submitTime;

    /** 问题标题 */
    @Excel(name = "问题")
    @NotBlank(message = "问题标题不能为空")
    @Size(max = 500, message = "问题标题长度不能超过500个字符")
    private String problemTitle;

    /** 责任人姓名 */
    @Excel(name = "责任人")
    @NotBlank(message = "责任人姓名不能为空")
    @Size(max = 64, message = "责任人姓名长度不能超过64个字符")
    private String assignUserName;

    /** 问题类型(1:bug, 2:优化项) */
    @Excel(name = "类型", readConverterExp = "1=bug,2=优化项")
    @NotBlank(message = "问题类型不能为空")
    private String problemType;

    /** 问题来源(1:客户, 2:公司内部人员) */
    @Excel(name = "来源", readConverterExp = "1=客户,2=公司内部人员")
    @NotBlank(message = "问题来源不能为空")
    private String problemSource;

    /** 计划开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "计划开始时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date planStartDate;

    /** 计划完成时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "计划完成时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date planEndDate;

    /** 实际完成时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "实际完成时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date realityEndDate;

    /** 状态(0:待测试, 1:通过, 2:未通过, 3:暂缓, 4:未开始, 5:进行中) */
    @Excel(name = "状态", readConverterExp = "0=待测试,1=通过,2=未通过,3=暂缓,4=未开始,5=进行中")
    private String status;

    /** 问题描述 */
    @Excel(name = "备注")
    private String description;

    /** 父问题ID */
    private Long parentId;

    /** 是否为子问题(0:主问题, 1:子问题) */
    @Excel(name = "是否为子问题", readConverterExp = "0=主问题,1=子问题")
    private String isBranch;

    /** 是否有子问题 */
    private Boolean hasChildren;

    /** 删除标志（0代表存在 1代表删除） */
    private String delFlag;

    /** 子问题列表 */
    private List<Problem> children;

    /** 子问题数量 */
    private Integer childrenCount;

    /** 创建人姓名 */
    @Excel(name = "创建人")
    private String createByName;

    /** 问题图片URL */
    private String problemImg;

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

    public String getMenuId()
    {
        return menuId;
    }

    public void setMenuId(String menuId)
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

    public Date getSubmitTime()
    {
        return submitTime;
    }

    public void setSubmitTime(Date submitTime)
    {
        this.submitTime = submitTime;
    }

    public String getProblemTitle()
    {
        return problemTitle;
    }

    public void setProblemTitle(String problemTitle)
    {
        this.problemTitle = problemTitle;
    }

    public String getAssignUserName()
    {
        return assignUserName;
    }

    public void setAssignUserName(String assignUserName)
    {
        this.assignUserName = assignUserName;
    }

    public String getProblemType()
    {
        return problemType;
    }

    public void setProblemType(String problemType)
    {
        this.problemType = problemType;
    }

    public String getProblemSource()
    {
        return problemSource;
    }

    public void setProblemSource(String problemSource)
    {
        this.problemSource = problemSource;
    }

    public Date getPlanStartDate()
    {
        return planStartDate;
    }

    public void setPlanStartDate(Date planStartDate)
    {
        this.planStartDate = planStartDate;
    }

    public Date getPlanEndDate()
    {
        return planEndDate;
    }

    public void setPlanEndDate(Date planEndDate)
    {
        this.planEndDate = planEndDate;
    }

    public Date getRealityEndDate()
    {
        return realityEndDate;
    }

    public void setRealityEndDate(Date realityEndDate)
    {
        this.realityEndDate = realityEndDate;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    public Long getParentId()
    {
        return parentId;
    }

    public void setParentId(Long parentId)
    {
        this.parentId = parentId;
    }

    public String getIsBranch()
    {
        return isBranch;
    }

    public void setIsBranch(String isBranch)
    {
        this.isBranch = isBranch;
    }

    public Boolean getHasChildren()
    {
        return hasChildren;
    }

    public void setHasChildren(Boolean hasChildren)
    {
        this.hasChildren = hasChildren;
    }

    public String getDelFlag()
    {
        return delFlag;
    }

    public void setDelFlag(String delFlag)
    {
        this.delFlag = delFlag;
    }

    public List<Problem> getChildren()
    {
        return children;
    }

    public void setChildren(List<Problem> children)
    {
        this.children = children;
    }

    public Integer getChildrenCount()
    {
        return childrenCount;
    }

    public void setChildrenCount(Integer childrenCount)
    {
        this.childrenCount = childrenCount;
    }

    public String getCreateByName()
    {
        return createByName;
    }

    public void setCreateByName(String createByName)
    {
        this.createByName = createByName;
    }

    public String getProblemImg()
    {
        return problemImg;
    }

    public void setProblemImg(String problemImg)
    {
        this.problemImg = problemImg;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("projectId", getProjectId())
            .append("menuId", getMenuId())
            .append("menuName", getMenuName())
            .append("problemTitle", getProblemTitle())
            .append("assignUserName", getAssignUserName())
            .append("problemType", getProblemType())
            .append("problemSource", getProblemSource())
            .append("planStartDate", getPlanStartDate())
            .append("planEndDate", getPlanEndDate())
            .append("realityEndDate", getRealityEndDate())
            .append("status", getStatus())
            .append("description", getDescription())
            .append("parentId", getParentId())
            .append("isBranch", getIsBranch())
            .append("hasChildren", getHasChildren())
            .append("createBy", getCreateBy())
            .append("createByName", getCreateByName())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("delFlag", getDelFlag())
            .append("problemImg", getProblemImg())
            .toString();
    }
}
