package com.ruoyi.dev.domain.dto;



/**
 * 接口文档查询请求对象
 * 用于接收多个查询参数
 * 
 * @author ruoyi
 */

public class InterfaceDocQueryRequest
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

    /** 文档类型 */

    private String type;

    /** 文件名称 */

    private String fileName;

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public Long getEndpointId() {
        return endpointId;
    }

    public void setEndpointId(Long endpointId) {
        this.endpointId = endpointId;
    }

    public Long getModuleId() {
        return moduleId;
    }

    public void setModuleId(Long moduleId) {
        this.moduleId = moduleId;
    }

    public Long getMenuId() {
        return menuId;
    }

    public void setMenuId(Long menuId) {
        this.menuId = menuId;
    }

    public Long getFunctionId() {
        return functionId;
    }

    public void setFunctionId(Long functionId) {
        this.functionId = functionId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public String toString() {
        return "InterfaceDocQueryRequest{" +
                "projectId=" + projectId +
                ", endpointId=" + endpointId +
                ", moduleId=" + moduleId +
                ", menuId=" + menuId +
                ", functionId=" + functionId +
                ", type='" + type + '\'' +
                ", fileName='" + fileName + '\'' +
                '}';
    }
}
