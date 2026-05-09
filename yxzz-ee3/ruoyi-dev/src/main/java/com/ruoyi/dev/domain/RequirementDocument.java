package com.ruoyi.dev.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 需求文档对象 requirement_documents
 * 
 * @author ruoyi
 */
public class RequirementDocument extends BaseEntity {
    
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 项目ID */
    @Excel(name = "项目ID")
    private Long projectId;

    /** 功能清单ID */
    @Excel(name = "功能清单ID")
    private Long functionListId;

    /** 类型（1端、2模块、3菜单、4功能清单） */
    @Excel(name = "类型", readConverterExp = "1=端,2=模块,3=菜单,4=功能清单")
    private Integer type;

    /** 文件名称 */
    @Excel(name = "文件名称")
    private String fileName;

    /** 文件大小(字节) */
    @Excel(name = "文件大小")
    private Long fileSize;

    /** 文件URL */
    @Excel(name = "文件URL")
    private String fileUrl;

    /** Markdown内容 */
    private String markdownContent;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    /** 创建者ID */
    private String createUserId;

    /** 更新者ID */
    private String updateUserId;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setFunctionListId(Long functionListId) {
        this.functionListId = functionListId;
    }

    public Long getFunctionListId() {
        return functionListId;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Integer getType() {
        return type;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    public String getFileUrl() {
        return fileUrl;
    }

    public void setMarkdownContent(String markdownContent) {
        this.markdownContent = markdownContent;
    }

    public String getMarkdownContent() {
        return markdownContent;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    public void setCreateUserId(String createUserId) {
        this.createUserId = createUserId;
    }

    public String getCreateUserId() {
        return createUserId;
    }

    public void setUpdateUserId(String updateUserId) {
        this.updateUserId = updateUserId;
    }

    public String getUpdateUserId() {
        return updateUserId;
    }

    @Override
    public String toString() {
        return "RequirementDocument{" +
                "id=" + id +
                ", projectId=" + projectId +
                ", functionListId=" + functionListId +
                ", type=" + type +
                ", fileName='" + fileName + '\'' +
                ", fileSize=" + fileSize +
                ", fileUrl='" + fileUrl + '\'' +
                ", markdownContent='" + markdownContent + '\'' +
                ", delFlag='" + delFlag + '\'' +
                "} " + super.toString();
    }
}