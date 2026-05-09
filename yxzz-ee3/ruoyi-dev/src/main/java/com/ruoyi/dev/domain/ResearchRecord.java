package com.ruoyi.dev.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 调研记录对象 research_records
 * 
 * @author ruoyi
 * @date 2025-01-16
 */
public class ResearchRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 记录ID */
    private String id;

    /** 关联场景ID */
    @Excel(name = "关联场景ID")
    private Long scenarioId;

    /** 项目ID */
    @Excel(name = "项目ID")
    private String projectId;

    /** 调研标题 */
    @Excel(name = "调研标题")
    private String title;

    /** 调研类型(interview/survey/analysis/document/other) */
    @Excel(name = "调研类型", readConverterExp = "interview=用户访谈,survey=问卷调研,analysis=竞品分析,document=需求文档,other=其他")
    private String researchType;

    /** 调研描述 */
    @Excel(name = "调研描述")
    private String description;

    /** 文件名称 */
    @Excel(name = "文件名称")
    private String fileName;

    /** 文件URL */
    @Excel(name = "文件URL")
    private String fileUrl;

    /** 文件大小（字节） */
    @Excel(name = "文件大小", suffix = "字节")
    private Long fileSize;

    /** 文件MIME类型 */
    @Excel(name = "文件MIME类型")
    private String fileType;

    /** 文件扩展名 */
    @Excel(name = "文件扩展名")
    private String fileExtension;

    /** 上传人姓名 */
    @Excel(name = "上传人姓名")
    private String uploader;

    /** 上传人ID */
    @Excel(name = "上传人ID")
    private String uploaderId;

    /** 上传时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "上传时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date uploadTime;

    /** 查看次数 */
    @Excel(name = "查看次数")
    private Integer viewCount;

    /** 下载次数 */
    @Excel(name = "下载次数")
    private Integer downloadCount;

    /** 删除标志（0存在 2删除） */
    private String delFlag;

    /** 创建者ID */
    private String createUserId;

    /** 更新者ID */
    private String updateUserId;

    // 扩展字段：场景标题
    private String scenarioTitle;

    // 扩展字段：文件大小显示格式
    private String fileSizeDisplay;

    public void setId(String id)
    {
        this.id = id;
    }

    public String getId()
    {
        return id;
    }
    public void setScenarioId(Long scenarioId)
    {
        this.scenarioId = scenarioId;
    }

    public Long getScenarioId() 
    {
        return scenarioId;
    }
    public void setProjectId(String projectId) 
    {
        this.projectId = projectId;
    }

    public String getProjectId() 
    {
        return projectId;
    }
    public void setTitle(String title) 
    {
        this.title = title;
    }

    public String getTitle() 
    {
        return title;
    }
    public void setResearchType(String researchType) 
    {
        this.researchType = researchType;
    }

    public String getResearchType() 
    {
        return researchType;
    }
    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }
    public void setFileName(String fileName) 
    {
        this.fileName = fileName;
    }

    public String getFileName() 
    {
        return fileName;
    }
    public void setFileUrl(String fileUrl) 
    {
        this.fileUrl = fileUrl;
    }

    public String getFileUrl() 
    {
        return fileUrl;
    }
    public void setFileSize(Long fileSize) 
    {
        this.fileSize = fileSize;
    }

    public Long getFileSize() 
    {
        return fileSize;
    }
    public void setFileType(String fileType) 
    {
        this.fileType = fileType;
    }

    public String getFileType() 
    {
        return fileType;
    }
    public void setFileExtension(String fileExtension) 
    {
        this.fileExtension = fileExtension;
    }

    public String getFileExtension() 
    {
        return fileExtension;
    }
    public void setUploader(String uploader) 
    {
        this.uploader = uploader;
    }

    public String getUploader() 
    {
        return uploader;
    }
    public void setUploaderId(String uploaderId) 
    {
        this.uploaderId = uploaderId;
    }

    public String getUploaderId() 
    {
        return uploaderId;
    }
    public void setUploadTime(Date uploadTime) 
    {
        this.uploadTime = uploadTime;
    }

    public Date getUploadTime() 
    {
        return uploadTime;
    }
    public void setViewCount(Integer viewCount) 
    {
        this.viewCount = viewCount;
    }

    public Integer getViewCount() 
    {
        return viewCount;
    }
    public void setDownloadCount(Integer downloadCount) 
    {
        this.downloadCount = downloadCount;
    }

    public Integer getDownloadCount() 
    {
        return downloadCount;
    }
    public void setDelFlag(String delFlag) 
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag() 
    {
        return delFlag;
    }
    public void setCreateUserId(String createUserId) 
    {
        this.createUserId = createUserId;
    }

    public String getCreateUserId() 
    {
        return createUserId;
    }
    public void setUpdateUserId(String updateUserId) 
    {
        this.updateUserId = updateUserId;
    }

    public String getUpdateUserId() 
    {
        return updateUserId;
    }

    public String getScenarioTitle() {
        return scenarioTitle;
    }

    public void setScenarioTitle(String scenarioTitle) {
        this.scenarioTitle = scenarioTitle;
    }

    public String getFileSizeDisplay() {
        return fileSizeDisplay;
    }

    public void setFileSizeDisplay(String fileSizeDisplay) {
        this.fileSizeDisplay = fileSizeDisplay;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("scenarioId", getScenarioId())
            .append("projectId", getProjectId())
            .append("title", getTitle())
            .append("researchType", getResearchType())
            .append("description", getDescription())
            .append("fileName", getFileName())
            .append("fileUrl", getFileUrl())
            .append("fileSize", getFileSize())
            .append("fileType", getFileType())
            .append("fileExtension", getFileExtension())
            .append("uploader", getUploader())
            .append("uploaderId", getUploaderId())
            .append("uploadTime", getUploadTime())
            .append("viewCount", getViewCount())
            .append("downloadCount", getDownloadCount())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createUserId", getCreateUserId())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateUserId", getUpdateUserId())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
