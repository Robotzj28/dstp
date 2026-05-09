package com.ruoyi.dev.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.annotation.Excel.ColumnType;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * 项目文档表 project_documents
 * 
 * @author ruoyi
 */
public class ProjectDocument extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    @Excel(name = "文档ID", cellType = ColumnType.NUMERIC)
    private Long id;

    /** 项目ID */
    @Excel(name = "项目ID", cellType = ColumnType.NUMERIC)
    private Long projectId;

    /** 文件名称 */
    @Excel(name = "文件名称")
    private String fileName;

    /** 文件URL */
    @Excel(name = "文件URL")
    private String fileUrl;

    /** 文件大小(字节) */
    @Excel(name = "文件大小", cellType = ColumnType.NUMERIC)
    private Long fileSize;

    /** 文件类型 */
    @Excel(name = "文件类型")
    private String fileType;

    /** 文档分类 */
    @Excel(name = "文档分类", readConverterExp = "requirement=需求文档,design=设计文档,development=开发文档,test=测试文档,deployment=部署文档")
    private String category;

    /** 版本号 */
    @Excel(name = "版本号")
    private String version;

    /** 文档描述 */
    @Excel(name = "文档描述")
    private String description;

    /** 文档标签 */
    private String tags;

    /** 下载次数 */
    @Excel(name = "下载次数", cellType = ColumnType.NUMERIC)
    private Integer downloadCount;

    /** 查看次数 */
    @Excel(name = "查看次数", cellType = ColumnType.NUMERIC)
    private Integer viewCount;

    /** 上传者ID */
    @Excel(name = "上传者ID", cellType = ColumnType.NUMERIC)
    private Long uploaderId;

    /** 上传时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "上传时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date uploadTime;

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

    @NotBlank(message = "文件名称不能为空")
    @Size(min = 0, max = 200, message = "文件名称长度不能超过200个字符")
    public String getFileName()
    {
        return fileName;
    }

    public void setFileName(String fileName)
    {
        this.fileName = fileName;
    }

    @NotBlank(message = "文件URL不能为空")
    @Size(min = 0, max = 500, message = "文件URL长度不能超过500个字符")
    public String getFileUrl()
    {
        return fileUrl;
    }

    public void setFileUrl(String fileUrl)
    {
        this.fileUrl = fileUrl;
    }

    public Long getFileSize()
    {
        return fileSize;
    }

    public void setFileSize(Long fileSize)
    {
        this.fileSize = fileSize;
    }

    @Size(min = 0, max = 100, message = "文件类型长度不能超过100个字符")
    public String getFileType()
    {
        return fileType;
    }

    public void setFileType(String fileType)
    {
        this.fileType = fileType;
    }

    @NotBlank(message = "文档分类不能为空")
    @Size(min = 0, max = 50, message = "文档分类长度不能超过50个字符")
    public String getCategory()
    {
        return category;
    }

    public void setCategory(String category)
    {
        this.category = category;
    }

    @Size(min = 0, max = 20, message = "版本号长度不能超过20个字符")
    public String getVersion()
    {
        return version;
    }

    public void setVersion(String version)
    {
        this.version = version;
    }

    @Size(min = 0, max = 1000, message = "文档描述长度不能超过1000个字符")
    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    public String getTags()
    {
        return tags;
    }

    public void setTags(String tags)
    {
        this.tags = tags;
    }

    public Integer getDownloadCount()
    {
        return downloadCount;
    }

    public void setDownloadCount(Integer downloadCount)
    {
        this.downloadCount = downloadCount;
    }

    public Integer getViewCount()
    {
        return viewCount;
    }

    public void setViewCount(Integer viewCount)
    {
        this.viewCount = viewCount;
    }

    public Long getUploaderId()
    {
        return uploaderId;
    }

    public void setUploaderId(Long uploaderId)
    {
        this.uploaderId = uploaderId;
    }

    public Date getUploadTime()
    {
        return uploadTime;
    }

    public void setUploadTime(Date uploadTime)
    {
        this.uploadTime = uploadTime;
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
            .append("fileName", getFileName())
            .append("fileUrl", getFileUrl())
            .append("fileSize", getFileSize())
            .append("fileType", getFileType())
            .append("category", getCategory())
            .append("version", getVersion())
            .append("description", getDescription())
            .append("tags", getTags())
            .append("downloadCount", getDownloadCount())
            .append("viewCount", getViewCount())
            .append("uploaderId", getUploaderId())
            .append("uploadTime", getUploadTime())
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