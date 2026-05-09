package com.ruoyi.dev.domain;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 原型文件实体
 * 用于管理项目原型文件的元数据与预览信息。
 */
public class Prototype extends BaseEntity {
    /** 主键ID */
    private Long id;
    /** 所属项目ID */
    private Long projectId;
    /** 文件名称（含扩展名） */
    private String fileName;
    /** 文件存储URL（OSS/本地路径） */
    private String fileUrl;
    /** 文件大小（字节） */
    private Long fileSize;
    /** 文件类型（MIME或扩展名） */
    private String fileType;
    /** 预览地址（如图片/在线预览） */
    private String previewUrl;
    /** 是否外部链接文件 */
    private Boolean isExternal;
    /** 上传者用户ID */
    private Long uploaderId;
    /** 上传时间 */
    private java.util.Date uploadTime;
    /** 删除标志（0存在 2删除） */
    private String delFlag;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getProjectId() { return projectId; }
    public void setProjectId(Long projectId) { this.projectId = projectId; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public String getFileUrl() { return fileUrl; }
    public void setFileUrl(String fileUrl) { this.fileUrl = fileUrl; }

    public Long getFileSize() { return fileSize; }
    public void setFileSize(Long fileSize) { this.fileSize = fileSize; }

    public String getFileType() { return fileType; }
    public void setFileType(String fileType) { this.fileType = fileType; }

    public String getPreviewUrl() { return previewUrl; }
    public void setPreviewUrl(String previewUrl) { this.previewUrl = previewUrl; }

    public Boolean getIsExternal() { return isExternal; }
    public void setIsExternal(Boolean isExternal) { this.isExternal = isExternal; }

    public Long getUploaderId() { return uploaderId; }
    public void setUploaderId(Long uploaderId) { this.uploaderId = uploaderId; }

    public java.util.Date getUploadTime() { return uploadTime; }
    public void setUploadTime(java.util.Date uploadTime) { this.uploadTime = uploadTime; }

    public String getDelFlag() { return delFlag; }
    public void setDelFlag(String delFlag) { this.delFlag = delFlag; }
} 