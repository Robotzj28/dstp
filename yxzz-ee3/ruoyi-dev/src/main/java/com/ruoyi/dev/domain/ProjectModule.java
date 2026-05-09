package com.ruoyi.dev.domain;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 项目模块实体
 * 用于维护项目端下的业务模块定义（名称、编码、排序等）。
 */
public class ProjectModule extends BaseEntity {
    /** 主键ID */
    private Long id;
    /** 所属项目ID */
    private Long projectId;
    /** 所属端ID */
    private Long platformId;
    /** 模块名称 */
    private String moduleName;
    /** 模块编码（唯一） */
    private String moduleCode;
    /** 模块描述 */
    private String description;
    /** 排序号 */
    private Integer sortOrder;
    /** 删除标志（0存在 2删除） */
    private String delFlag;
    /** 创建者ID */
    private String createUserId;
    /** 更新者ID */
    private String updateUserId;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getProjectId() { return projectId; }
    public void setProjectId(Long projectId) { this.projectId = projectId; }

    public Long getPlatformId() { return platformId; }
    public void setPlatformId(Long platformId) { this.platformId = platformId; }

    public String getModuleName() { return moduleName; }
    public void setModuleName(String moduleName) { this.moduleName = moduleName; }

    public String getModuleCode() { return moduleCode; }
    public void setModuleCode(String moduleCode) { this.moduleCode = moduleCode; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getSortOrder() { return sortOrder; }
    public void setSortOrder(Integer sortOrder) { this.sortOrder = sortOrder; }

    public String getDelFlag() { return delFlag; }
    public void setDelFlag(String delFlag) { this.delFlag = delFlag; }

    public String getCreateUserId() { return createUserId; }
    public void setCreateUserId(String createUserId) { this.createUserId = createUserId; }

    public String getUpdateUserId() { return updateUserId; }
    public void setUpdateUserId(String updateUserId) { this.updateUserId = updateUserId; }
} 