package com.ruoyi.dev.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import java.util.Date;

/**
 * 需求附件实体
 * 用于管理需求相关的附件文件信息。
 */
public class RequirementAttachment extends BaseEntity {
    /** 主键ID */
    private Long id;
    /** 需求ID */
    private Long requirementId;
    /** 文件名 */
    private String fileName;
    /** 文件URL */
    private String fileUrl;
    /** 文件大小(字节) */
    private Long fileSize;
    /** 文件类型 */
    private String fileType;
    /** 上传者ID */
    private Long uploadUserId;
    /** 上传时间 */
    private Date uploadTime;
    /** 删除标志（0存在 2删除） */
    private String delFlag;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getRequirementId() {
        return requirementId;
    }

    public void setRequirementId(Long requirementId) {
        this.requirementId = requirementId;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileUrl() {
        return fileUrl;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public Long getUploadUserId() {
        return uploadUserId;
    }

    public void setUploadUserId(Long uploadUserId) {
        this.uploadUserId = uploadUserId;
    }

    public Date getUploadTime() {
        return uploadTime;
    }

    public void setUploadTime(Date uploadTime) {
        this.uploadTime = uploadTime;
    }

    public String getDelFlag() {
        return delFlag;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }
} 