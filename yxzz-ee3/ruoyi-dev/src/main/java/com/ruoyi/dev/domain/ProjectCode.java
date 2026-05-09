package com.ruoyi.dev.domain;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 项目代码实体
 * 对应表 project_code
 */
public class ProjectCode extends BaseEntity {
    /** 主键ID */
    private Long id;
    /** 项目ID */
    private Long projectId;
    /** 功能点ID */
    private Long functionId;
    /** 文件名称 */
    private String fileName;
    /** 文件URL */
    private String fileUrl;
    /** 文件大小(字节) */
    private Long fileSize;
    /** 文件类型 */
    private String fileType;
    /** 文档分类 1前端 2后台 */
    private String category;
    /** 版本号 */
    private String version;
    /** 文档描述 */
    private String description;
    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;
    /** 创建者ID */
    private String createUserId;
    /** 更新者ID */
    private String updateUserId;
    /** 备注 */
    private String remark;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getProjectId() { return projectId; }
    public void setProjectId(Long projectId) { this.projectId = projectId; }

    public Long getFunctionId() { return functionId; }
    public void setFunctionId(Long functionId) { this.functionId = functionId; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public String getFileUrl() { return fileUrl; }
    public void setFileUrl(String fileUrl) { this.fileUrl = fileUrl; }

    public Long getFileSize() { return fileSize; }
    public void setFileSize(Long fileSize) { this.fileSize = fileSize; }

    public String getFileType() { return fileType; }
    public void setFileType(String fileType) { this.fileType = fileType; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getDelFlag() { return delFlag; }
    public void setDelFlag(String delFlag) { this.delFlag = delFlag; }

    public String getCreateUserId() { return createUserId; }
    public void setCreateUserId(String createUserId) { this.createUserId = createUserId; }

    public String getUpdateUserId() { return updateUserId; }
    public void setUpdateUserId(String updateUserId) { this.updateUserId = updateUserId; }

    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
}