package com.ruoyi.dev.domain.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * 库表关系图详情请求对象
 * 
 * @author ruoyi
 */
public class TableRelationDetailRequest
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
    @NotBlank(message = "关系图类型不能为空")
    private String type;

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

    @Override
    public String toString()
    {
        return "TableRelationDetailRequest{" +
                "projectId=" + projectId +
                ", endpointId=" + endpointId +
                ", moduleId=" + moduleId +
                ", menuId=" + menuId +
                ", functionId=" + functionId +
                ", type='" + type + '\'' +
                '}';
    }
}
