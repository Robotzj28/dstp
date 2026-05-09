package com.ruoyi.dev.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * 项目目标附件对象 project_goal_attachments
 * 
 * @author ruoyi
 */
public class ProjectGoalAttachment extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 附件ID */
    @Excel(name = "附件ID", cellType = Excel.ColumnType.NUMERIC)
    private Long id;

    /** 项目ID */
    @Excel(name = "项目ID")
    @NotNull(message = "项目ID不能为空")
    private Long projectId;

    /** 技术协议文件URL */
    @Excel(name = "技术协议文件URL")
    @NotBlank(message = "技术协议文件URL不能为空")
    @Size(max = 500, message = "技术协议文件URL长度不能超过500个字符")
    private String technicalDocumentUrl;

    /** 技术协议文件名称 */
    @Excel(name = "技术协议文件名称")
    @NotBlank(message = "技术协议文件名称不能为空")
    @Size(max = 255, message = "技术协议文件名称长度不能超过255个字符")
    private String technicalDocumentName;

    /** 文件大小（字节） */
    @Excel(name = "文件大小")
    private Long fileSize;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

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

    public String getTechnicalDocumentUrl() 
    {
        return technicalDocumentUrl;
    }

    public void setTechnicalDocumentUrl(String technicalDocumentUrl) 
    {
        this.technicalDocumentUrl = technicalDocumentUrl;
    }

    public String getTechnicalDocumentName() 
    {
        return technicalDocumentName;
    }

    public void setTechnicalDocumentName(String technicalDocumentName) 
    {
        this.technicalDocumentName = technicalDocumentName;
    }

    public Long getFileSize() 
    {
        return fileSize;
    }

    public void setFileSize(Long fileSize) 
    {
        this.fileSize = fileSize;
    }

    public String getDelFlag() 
    {
        return delFlag;
    }

    public void setDelFlag(String delFlag) 
    {
        this.delFlag = delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("projectId", getProjectId())
            .append("technicalDocumentUrl", getTechnicalDocumentUrl())
            .append("technicalDocumentName", getTechnicalDocumentName())
            .append("fileSize", getFileSize())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
