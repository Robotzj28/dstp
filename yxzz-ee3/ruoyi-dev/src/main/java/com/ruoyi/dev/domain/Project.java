package com.ruoyi.dev.domain;

import java.util.List;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.annotation.Excel.ColumnType;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * 项目基本信息表 projects
 * 
 * @author ruoyi
 */
public class Project extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    @Excel(name = "项目ID", cellType = ColumnType.NUMERIC)
    private Long id;

    /** 项目名称 */
    @Excel(name = "项目名称")
    private String name;

    /** 应用名称 */
    @Excel(name = "应用名称")
    private String appName;

    /** 应用类型 */
    @Excel(name = "应用类型")
    private String appType;

    /** 项目描述 */
    @Excel(name = "项目描述")
    private String description;

    /** 应用详细描述 */
    private String appDescription;

    /** 项目地址 */
    @Excel(name = "项目地址")
    private String location;

    /** 项目图标 */
    private String icon;

    /** 技术栈 */
    private String techStack;

    /** 自定义字段 */
    private String customFields;

    /** 使用的模板ID */
    private Long templateId;

    /** 是否启用版本控制 */
    @Excel(name = "版本控制", readConverterExp = "0=否,1=是")
    private Boolean versionControl;

    /** 是否启用团队协作 */
    @Excel(name = "团队协作", readConverterExp = "0=否,1=是")
    private Boolean teamCollaboration;

    /** 项目状态 */
    @Excel(name = "项目状态", readConverterExp = "draft=草稿, active=进行中,completed=已完成,paused=暂停,cancelled=已取消")
    private String status;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    /** 创建者用户ID */
    private String createUserId;

    /** 更新者用户ID */
    private String updateUserId;

    /** 项目标签列表 */
    private List<ProjectTag> tags;

    /** 创建者信息 */
    private Map<String, Object> creator;

    /** 成员数量 */
    private Integer memberCount;

    /** 文档数量 */
    private Integer documentCount;

    /** 最后活动时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "最后活动时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private java.util.Date lastActivity;

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    @NotBlank(message = "项目名称不能为空")
    @Size(min = 0, max = 200, message = "项目名称长度不能超过200个字符")
    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    @Size(min = 0, max = 200, message = "应用名称长度不能超过200个字符")
    public String getAppName()
    {
        return appName;
    }

    public void setAppName(String appName)
    {
        this.appName = appName;
    }

    @Size(min = 0, max = 50, message = "应用类型长度不能超过50个字符")
    public String getAppType()
    {
        return appType;
    }

    public void setAppType(String appType)
    {
        this.appType = appType;
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    public String getAppDescription()
    {
        return appDescription;
    }

    public void setAppDescription(String appDescription)
    {
        this.appDescription = appDescription;
    }

    @Size(min = 0, max = 500, message = "项目地址长度不能超过500个字符")
    public String getLocation()
    {
        return location;
    }

    public void setLocation(String location)
    {
        this.location = location;
    }

    @Size(min = 0, max = 500, message = "项目图标长度不能超过500个字符")
    public String getIcon()
    {
        return icon;
    }

    public void setIcon(String icon)
    {
        this.icon = icon;
    }

    public String getTechStack()
    {
        return techStack;
    }

    public void setTechStack(String techStack)
    {
        this.techStack = techStack;
    }

    public String getCustomFields()
    {
        return customFields;
    }

    public void setCustomFields(String customFields)
    {
        this.customFields = customFields;
    }

    public Long getTemplateId()
    {
        return templateId;
    }

    public void setTemplateId(Long templateId)
    {
        this.templateId = templateId;
    }

    public Boolean getVersionControl()
    {
        return versionControl;
    }

    public void setVersionControl(Boolean versionControl)
    {
        this.versionControl = versionControl;
    }

    public Boolean getTeamCollaboration()
    {
        return teamCollaboration;
    }

    public void setTeamCollaboration(Boolean teamCollaboration)
    {
        this.teamCollaboration = teamCollaboration;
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

    public String getCreateUserId()
    {
        return createUserId;
    }

    public void setCreateUserId(String createUserId)
    {
        this.createUserId = createUserId;
    }

    public String getUpdateUserId()
    {
        return updateUserId;
    }

    public void setUpdateUserId(String updateUserId)
    {
        this.updateUserId = updateUserId;
    }

    public List<ProjectTag> getTags()
    {
        return tags;
    }

    public void setTags(List<ProjectTag> tags)
    {
        this.tags = tags;
    }

    public Map<String, Object> getCreator()
    {
        return creator;
    }

    public void setCreator(Map<String, Object> creator)
    {
        this.creator = creator;
    }

    public Integer getMemberCount()
    {
        return memberCount;
    }

    public void setMemberCount(Integer memberCount)
    {
        this.memberCount = memberCount;
    }

    public Integer getDocumentCount()
    {
        return documentCount;
    }

    public void setDocumentCount(Integer documentCount)
    {
        this.documentCount = documentCount;
    }

    public java.util.Date getLastActivity()
    {
        return lastActivity;
    }

    public void setLastActivity(java.util.Date lastActivity)
    {
        this.lastActivity = lastActivity;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("name", getName())
            .append("appName", getAppName())
            .append("appType", getAppType())
            .append("description", getDescription())
            .append("appDescription", getAppDescription())
            .append("location", getLocation())
            .append("icon", getIcon())
            .append("techStack", getTechStack())
            .append("customFields", getCustomFields())
            .append("templateId", getTemplateId())
            .append("versionControl", getVersionControl())
            .append("teamCollaboration", getTeamCollaboration())
            .append("status", getStatus())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createUserId", getCreateUserId())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateUserId", getUpdateUserId())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .append("lastActivity", getLastActivity())
            .toString();
    }
} 