package com.ruoyi.dev.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.annotation.Excel.ColumnType;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * 项目标签表 project_tags
 * 
 * @author ruoyi
 */
public class ProjectTag extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    @Excel(name = "标签ID", cellType = ColumnType.NUMERIC)
    private Long id;

    /** 项目ID（空表示系统全局标签） */
    @Excel(name = "项目ID", cellType = ColumnType.NUMERIC)
    private Long projectId;

    /** 标签名称 */
    @Excel(name = "标签名称")
    private String tagName;

    /** 标签颜色(十六进制) */
    @Excel(name = "标签颜色")
    private String tagColor;

    /** 标签类型 */
    @Excel(name = "标签类型", readConverterExp = "business=业务类型,technology=技术类型,priority=优先级,status=状态,custom=自定义")
    private String tagType;

    /** 标签描述 */
    @Excel(name = "标签描述")
    private String description;

    /** 标签分类 */
    @Excel(name = "标签分类")
    private String category;

    /** 是否系统标签 */
    @Excel(name = "系统标签", readConverterExp = "0=否,1=是")
    private Boolean isSystem;

    /** 使用次数 */
    @Excel(name = "使用次数", cellType = ColumnType.NUMERIC)
    private Integer usageCount;

    /** 排序号 */
    @Excel(name = "排序号", cellType = ColumnType.NUMERIC)
    private Integer sortOrder;

    /** 状态 */
    @Excel(name = "状态", readConverterExp = "active=正常,inactive=停用")
    private String status;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    /** 创建者用户ID */
    private String createUserId;

    /** 更新者用户ID */
    private String updateUserId;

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

    @NotBlank(message = "标签名称不能为空")
    @Size(min = 0, max = 50, message = "标签名称长度不能超过50个字符")
    public String getTagName()
    {
        return tagName;
    }

    public void setTagName(String tagName)
    {
        this.tagName = tagName;
    }

    @Size(min = 0, max = 20, message = "标签颜色长度不能超过20个字符")
    public String getTagColor()
    {
        return tagColor;
    }

    public void setTagColor(String tagColor)
    {
        this.tagColor = tagColor;
    }

    @NotBlank(message = "标签类型不能为空")
    @Size(min = 0, max = 50, message = "标签类型长度不能超过50个字符")
    public String getTagType()
    {
        return tagType;
    }

    public void setTagType(String tagType)
    {
        this.tagType = tagType;
    }

    @Size(min = 0, max = 500, message = "标签描述长度不能超过500个字符")
    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    @Size(min = 0, max = 50, message = "标签分类长度不能超过50个字符")
    public String getCategory()
    {
        return category;
    }

    public void setCategory(String category)
    {
        this.category = category;
    }

    public Boolean getIsSystem()
    {
        return isSystem;
    }

    public void setIsSystem(Boolean isSystem)
    {
        this.isSystem = isSystem;
    }

    public Integer getUsageCount()
    {
        return usageCount;
    }

    public void setUsageCount(Integer usageCount)
    {
        this.usageCount = usageCount;
    }

    public Integer getSortOrder()
    {
        return sortOrder;
    }

    public void setSortOrder(Integer sortOrder)
    {
        this.sortOrder = sortOrder;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("projectId", getProjectId())
            .append("tagName", getTagName())
            .append("tagColor", getTagColor())
            .append("tagType", getTagType())
            .append("description", getDescription())
            .append("category", getCategory())
            .append("isSystem", getIsSystem())
            .append("usageCount", getUsageCount())
            .append("sortOrder", getSortOrder())
            .append("status", getStatus())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createUserId", getCreateUserId())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateUserId", getUpdateUserId())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
} 