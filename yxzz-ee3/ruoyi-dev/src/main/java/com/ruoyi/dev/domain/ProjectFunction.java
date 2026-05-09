package com.ruoyi.dev.domain;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 项目功能实体
 * 根据API文档重新设计，包含端、模块、菜单的完整信息
 */
public class ProjectFunction extends BaseEntity {
    /** 主键ID */
    private Long id;
    /** 所属项目ID */
    private Long projectId;
    /** 端ID */
    private Long platformId;
    /** 端名称 */
    private String platformName;
    /** 模块ID */
    private Long moduleId;
    /** 模块名称 */
    private String moduleName;
    /** 菜单ID */
    private Long menuId;
    /** 菜单名称 */
    private String menuName;
    /** 功能名称 */
    private String functionName;
    /** 功能编码 */
    private String functionCode;
    /** 功能描述 */
    private String description;
    /** 优先级(high/medium/low) */
    private String priority;
    /** 状态(pending/developing/completed/cancelled) */
    private String status;
    /** 客户端类型 */
    private String client;
    /** 序号 */
    private Integer sequence;
    /** 排序号 */
    private Integer sortOrder;
    /** 备注 */
    private String remark;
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

    public String getPlatformName() { return platformName; }
    public void setPlatformName(String platformName) { this.platformName = platformName; }

    public Long getModuleId() { return moduleId; }
    public void setModuleId(Long moduleId) { this.moduleId = moduleId; }

    public String getModuleName() { return moduleName; }
    public void setModuleName(String moduleName) { this.moduleName = moduleName; }

    public Long getMenuId() { return menuId; }
    public void setMenuId(Long menuId) { this.menuId = menuId; }

    public String getMenuName() { return menuName; }
    public void setMenuName(String menuName) { this.menuName = menuName; }

    public String getFunctionName() { return functionName; }
    public void setFunctionName(String functionName) { this.functionName = functionName; }

    public String getFunctionCode() { return functionCode; }
    public void setFunctionCode(String functionCode) { this.functionCode = functionCode; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getClient() { return client; }
    public void setClient(String client) { this.client = client; }

    public Integer getSequence() { return sequence; }
    public void setSequence(Integer sequence) { this.sequence = sequence; }

    public Integer getSortOrder() { return sortOrder; }
    public void setSortOrder(Integer sortOrder) { this.sortOrder = sortOrder; }

    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }

    public String getDelFlag() { return delFlag; }
    public void setDelFlag(String delFlag) { this.delFlag = delFlag; }

    public String getCreateUserId() { return createUserId; }
    public void setCreateUserId(String createUserId) { this.createUserId = createUserId; }

    public String getUpdateUserId() { return updateUserId; }
    public void setUpdateUserId(String updateUserId) { this.updateUserId = updateUserId; }
} 