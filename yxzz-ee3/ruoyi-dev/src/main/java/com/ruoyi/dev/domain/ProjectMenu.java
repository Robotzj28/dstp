package com.ruoyi.dev.domain;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 项目菜单实体
 * 用于维护模块下的菜单结构与排序关系。
 */
public class ProjectMenu extends BaseEntity {
    /** 主键ID */
    private Long id;
    /** 所属项目ID */
    private Long projectId;
    /** 所属端ID */
    private Long platformId;
    /** 所属模块ID */
    private Long moduleId;
    /** 菜单名称 */
    private String menuName;
    /** 菜单编码（唯一） */
    private String menuCode;
    /** 菜单描述 */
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

    public Long getModuleId() { return moduleId; }
    public void setModuleId(Long moduleId) { this.moduleId = moduleId; }

    public String getMenuName() { return menuName; }
    public void setMenuName(String menuName) { this.menuName = menuName; }

    public String getMenuCode() { return menuCode; }
    public void setMenuCode(String menuCode) { this.menuCode = menuCode; }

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