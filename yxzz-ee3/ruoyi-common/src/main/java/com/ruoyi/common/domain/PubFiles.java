package com.ruoyi.common.domain;

import java.util.Date;

/**
 * 公共文件存储表实体类
 */
public class PubFiles {
    
    /** 主键ID */
    private Long id;
    
    /** 文件名（含扩展名） */
    private String fileName;
    
    /** 文件大小（字节） */
    private Long fileSize;
    
    /** 文件URL（OSS直链或CDN） */
    private String fileUrl;
    
    /** 文件类型（MIME或自定义分类） */
    private String fileType;
    
    /** 上传时间 */
    private Date uploadedAt;
    
    /** 上传用户ID */
    private Long uploadedBy;
    
    // Getter和Setter方法
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getFileName() {
        return fileName;
    }
    
    public void setFileName(String fileName) {
        this.fileName = fileName;
    }
    
    public Long getFileSize() {
        return fileSize;
    }
    
    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }
    
    public String getFileUrl() {
        return fileUrl;
    }
    
    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }
    
    public String getFileType() {
        return fileType;
    }
    
    public void setFileType(String fileType) {
        this.fileType = fileType;
    }
    
    public Date getUploadedAt() {
        return uploadedAt;
    }
    
    public void setUploadedAt(Date uploadedAt) {
        this.uploadedAt = uploadedAt;
    }
    
    public Long getUploadedBy() {
        return uploadedBy;
    }
    
    public void setUploadedBy(Long uploadedBy) {
        this.uploadedBy = uploadedBy;
    }
}