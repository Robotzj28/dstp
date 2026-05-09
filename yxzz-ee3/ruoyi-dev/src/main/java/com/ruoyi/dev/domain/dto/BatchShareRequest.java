package com.ruoyi.dev.domain.dto;

import java.util.List;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import com.ruoyi.common.core.domain.entity.SysUser;

/**
 * 批量项目分享请求DTO
 * 
 * @author ruoyi
 */
public class BatchShareRequest 
{
    /** 项目ID */
    @NotNull(message = "项目ID不能为空")
    private Long projectId;
    
    /** 分享消息 */
    @Size(max = 500, message = "分享消息长度不能超过500个字符")
    private String shareMessage;
    
    /** 权限类型(view-可查看/edit-可编辑) */
    @NotNull(message = "权限类型不能为空")
    @Size(max = 20, message = "权限类型长度不能超过20个字符")
    private String permission = "view";
    
    /** 要分享给的用户列表 */
    @NotEmpty(message = "分享用户列表不能为空")
    private List<SysUser> users;

    public Long getProjectId() 
    {
        return projectId;
    }

    public void setProjectId(Long projectId) 
    {
        this.projectId = projectId;
    }

    public String getShareMessage() 
    {
        return shareMessage;
    }

    public void setShareMessage(String shareMessage) 
    {
        this.shareMessage = shareMessage;
    }

    public String getPermission() 
    {
        return permission;
    }

    public void setPermission(String permission) 
    {
        this.permission = permission;
    }

    public List<SysUser> getUsers() 
    {
        return users;
    }

    public void setUsers(List<SysUser> users) 
    {
        this.users = users;
    }

    @Override
    public String toString() 
    {
        return "BatchShareRequest{" +
                "projectId=" + projectId +
                ", shareMessage='" + shareMessage + '\'' +
                ", permission='" + permission + '\'' +
                ", users=" + users +
                '}';
    }
} 