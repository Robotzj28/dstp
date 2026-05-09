package com.ruoyi.dev.domain.dto;

import com.ruoyi.common.core.page.PageDomain;
import com.ruoyi.common.utils.StringUtils;

/**
 * 库表关系图查询请求对象
 * 
 * @author ruoyi
 */
public class TableRelationQueryRequest extends PageDomain
{

    /** 项目ID */
    private Long projectId;

    /** 端ID */
    private Long endpointId;

    /** 模块ID */
    private Long moduleId;

    /** 菜单ID */
    private Long menuId;

    /** 功能点ID */
    private Long functionId;

    /** 关系图类型 */
    private String type;

    /** 文件名称关键词 */
    private String fileName;

    /** 排序字段 */
    private String sortBy;

    /** 排序方向 */
    private String sortOrder;

    public Long getProjectId()
    {
        return projectId;
    }

    public void setProjectId(Long projectId)
    {
        this.projectId = projectId;
    }

    public Long getEndpointId()
    {
        return endpointId;
    }

    public void setEndpointId(Long endpointId)
    {
        this.endpointId = endpointId;
    }

    public Long getModuleId()
    {
        return moduleId;
    }

    public void setModuleId(Long moduleId)
    {
        this.moduleId = moduleId;
    }

    public Long getMenuId()
    {
        return menuId;
    }

    public void setMenuId(Long menuId)
    {
        this.menuId = menuId;
    }

    public Long getFunctionId()
    {
        return functionId;
    }

    public void setFunctionId(Long functionId)
    {
        this.functionId = functionId;
    }

    public String getType()
    {
        return type;
    }

    public void setType(String type)
    {
        this.type = type;
    }

    public String getFileName()
    {
        return fileName;
    }

    public void setFileName(String fileName)
    {
        this.fileName = fileName;
    }

    public String getSortBy()
    {
        return sortBy;
    }

    public void setSortBy(String sortBy)
    {
        this.sortBy = sortBy;
    }

    public String getSortOrder()
    {
        return sortOrder;
    }

    public void setSortOrder(String sortOrder)
    {
        this.sortOrder = sortOrder;
    }

    /**
     * 获取排序SQL片段
     */
    public String getOrderByClause()
    {
        if (StringUtils.isEmpty(sortBy))
        {
            return "create_time DESC";
        }
        
        String column = convertSortByToColumn(sortBy);
        String order = "desc".equalsIgnoreCase(sortOrder) ? "DESC" : "ASC";
        
        return column + " " + order;
    }

    /**
     * 将前端排序字段转换为数据库字段
     */
    private String convertSortByToColumn(String sortBy)
    {
        switch (sortBy)
        {
            case "createTime":
                return "create_time";
            case "updateTime":
                return "update_time";
            case "fileName":
                return "file_name";
            default:
                return "create_time";
        }
    }
}
