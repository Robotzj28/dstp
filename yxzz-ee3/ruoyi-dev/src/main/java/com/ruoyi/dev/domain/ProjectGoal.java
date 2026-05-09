package com.ruoyi.dev.domain;

import java.util.List;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * 项目目标管理对象 project_goals
 * 
 * @author ruoyi
 */
public class ProjectGoal extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 项目目标ID */
    @Excel(name = "项目目标ID", cellType = Excel.ColumnType.NUMERIC)
    private Long id;

    /** 项目ID */
    @Excel(name = "项目ID")
    @NotNull(message = "项目ID不能为空")
    private Long projectId;

    /** 项目背景 */
    @Excel(name = "项目背景")
    private String projectBackground;

    /** 项目目标 */
    @Excel(name = "项目目标")
    private String projectObjective;

    /** 调整方案 */
    @Excel(name = "调整方案")
    private String adjustmentPlan;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    /** 附件列表（用于批量维护附件信息） */
    private List<ProjectGoalAttachment> attachments;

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

    public String getProjectBackground() 
    {
        return projectBackground;
    }

    public void setProjectBackground(String projectBackground) 
    {
        this.projectBackground = projectBackground;
    }

    public String getProjectObjective() 
    {
        return projectObjective;
    }

    public void setProjectObjective(String projectObjective) 
    {
        this.projectObjective = projectObjective;
    }

    public String getAdjustmentPlan() 
    {
        return adjustmentPlan;
    }

    public void setAdjustmentPlan(String adjustmentPlan) 
    {
        this.adjustmentPlan = adjustmentPlan;
    }

    public String getDelFlag() 
    {
        return delFlag;
    }

    public void setDelFlag(String delFlag) 
    {
        this.delFlag = delFlag;
    }

    public List<ProjectGoalAttachment> getAttachments() 
    {
        return attachments;
    }

    public void setAttachments(List<ProjectGoalAttachment> attachments) 
    {
        this.attachments = attachments;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("projectId", getProjectId())
            .append("projectBackground", getProjectBackground())
            .append("projectObjective", getProjectObjective())
            .append("adjustmentPlan", getAdjustmentPlan())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("attachments", getAttachments())
            .toString();
    }
}
