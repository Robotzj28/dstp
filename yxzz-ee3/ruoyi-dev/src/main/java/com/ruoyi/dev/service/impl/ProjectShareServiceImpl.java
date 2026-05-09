package com.ruoyi.dev.service.impl;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.dev.domain.ProjectShare;
import com.ruoyi.dev.domain.dto.BatchShareRequest;
import com.ruoyi.dev.mapper.ProjectShareMapper;
import com.ruoyi.dev.service.IProjectShareService;
import com.ruoyi.dev.service.IProjectOperationLogService;

/**
 * 项目分享Service业务层处理
 */
@Service
public class ProjectShareServiceImpl implements IProjectShareService
{
    @Autowired
    private ProjectShareMapper projectShareMapper;
    
    @Autowired
    private IProjectOperationLogService projectOperationLogService;

    @Override
    public ProjectShare selectProjectShareById(Long id)
    {
        return projectShareMapper.selectProjectShareById(id);
    }

    @Override
    public ProjectShare selectProjectShareByShareToken(String shareToken)
    {
        return projectShareMapper.selectProjectShareByShareToken(shareToken);
    }

    @Override
    public List<ProjectShare> selectProjectShareList(ProjectShare projectShare)
    {
        return projectShareMapper.selectProjectShareList(projectShare);
    }

    @Override
    public List<ProjectShare> selectProjectShareListByProjectId(Long projectId)
    {
        return projectShareMapper.selectProjectShareListByProjectId(projectId);
    }

    @Override
    public List<ProjectShare> selectProjectShareByProjectId(Long projectId)
    {
        return projectShareMapper.selectProjectShareListByProjectId(projectId);
    }

    @Override
    public int insertProjectShare(ProjectShare projectShare)
    {
        if (projectShare.getShareToken() == null || projectShare.getShareToken().isEmpty()) {
            projectShare.setShareToken(generateShareToken());
        }
        projectShare.setCreateTime(DateUtils.getNowDate());
        projectShare.setCreateBy(SecurityUtils.getNickName());
        projectShare.setCreateUserId(String.valueOf(SecurityUtils.getUserId()));
        
        int result = projectShareMapper.insertProjectShare(projectShare);
        
        // 记录操作日志
        if (result > 0) {
            String recipientInfo = "";
            if (projectShare.getRecipientName() != null) {
                recipientInfo = "给用户：" + projectShare.getRecipientName();
            } else if (projectShare.getRecipientPhone() != null) {
                recipientInfo = "给手机号：" + projectShare.getRecipientPhone();
            }
            
            String operationDesc = "分享项目" + recipientInfo;
            if (projectShare.getShareMessage() != null && !projectShare.getShareMessage().isEmpty()) {
                operationDesc += "，分享消息：" + projectShare.getShareMessage();
            }
            
            projectOperationLogService.logOperation(
                projectShare.getProjectId(),
                "share",
                operationDesc,
                "project_share",
                projectShare.getId(),
                "success",
                null
            );
        }
        
        return result;
    }

    @Override
    public int updateProjectShare(ProjectShare projectShare)
    {
        projectShare.setUpdateTime(DateUtils.getNowDate());
        projectShare.setUpdateBy(SecurityUtils.getNickName());
        projectShare.setUpdateUserId(String.valueOf(SecurityUtils.getUserId()));
        return projectShareMapper.updateProjectShare(projectShare);
    }

    @Override
    public int deleteProjectShareByIds(Long[] ids)
    {
        return projectShareMapper.deleteProjectShareByIds(ids);
    }

    @Override
    public int deleteProjectShareById(Long id)
    {
        return projectShareMapper.deleteProjectShareById(id);
    }

    @Override
    public int deleteProjectShareByProjectId(Long projectId)
    {
        return projectShareMapper.deleteProjectShareByProjectId(projectId);
    }

    @Override
    public int countProjectSharesByProjectId(Long projectId)
    {
        return projectShareMapper.countProjectSharesByProjectId(projectId);
    }

    @Override
    public int countProjectSharesBySharerUserId(Long sharerUserId)
    {
        return projectShareMapper.countProjectSharesBySharerUserId(sharerUserId);
    }

    @Override
    public int countAcceptedSharesByRecipientUserId(Long recipientUserId)
    {
        return projectShareMapper.countAcceptedSharesByRecipientUserId(recipientUserId);
    }

    @Override
    public List<ProjectShare> selectProjectShareListBySharerUserId(Long sharerUserId)
    {
        return projectShareMapper.selectProjectShareListBySharerUserId(sharerUserId);
    }

    @Override
    public List<ProjectShare> selectProjectShareListByRecipientUserId(Long recipientUserId)
    {
        return projectShareMapper.selectProjectShareListByRecipientUserId(recipientUserId);
    }

    @Override
    public int acceptProjectShare(Long id)
    {
        return projectShareMapper.acceptProjectShare(
            id,
            new Date(),
            SecurityUtils.getNickName(),
            new Date()
        );
    }

    @Override
    public String generateShareToken()
    {
        String token;
        int attempts = 0;
        int maxAttempts = 100;
        do {
            token = UUID.randomUUID().toString().replace("-", "");
            attempts++;
        } while (projectShareMapper.checkShareTokenExists(token) > 0 && attempts < maxAttempts);
        if (attempts >= maxAttempts) {
            throw new RuntimeException("无法生成唯一的分享令牌");
        }
        return token;
    }

    @Override
    @Transactional
    public int batchShareToUsers(BatchShareRequest request)
    {
        if (request.getUsers() == null || request.getUsers().isEmpty()) {
            return 0;
        }
        
        // 获取当前用户信息
        Long currentUserId = SecurityUtils.getUserId();
        String currentUsername = SecurityUtils.getNickName();
        String baseUrl = "http://localhost:8080/share/";
        Date currentTime = DateUtils.getNowDate();
        
        int successCount = 0;
        
        // 为每个用户创建分享记录
        for (SysUser user : request.getUsers()) {
            try {
                // 创建项目分享对象
                ProjectShare projectShare = new ProjectShare();
                projectShare.setProjectId(request.getProjectId());
                projectShare.setShareMessage(request.getShareMessage());
                projectShare.setPermission(request.getPermission());
                projectShare.setShareType("user"); // 用户分享类型
                
                // 设置分享者信息
                projectShare.setSharerUserId(currentUserId);
                projectShare.setSharerUserName(currentUsername);
                
                // 设置接收人信息
                projectShare.setRecipientUserId(user.getUserId());
                projectShare.setRecipientName(user.getNickName() != null ? user.getNickName() : user.getUserName());
                
                // 生成唯一的分享令牌
                String shareToken = generateShareToken();
                projectShare.setShareToken(shareToken);
                projectShare.setShareUrl(baseUrl + shareToken);
                
                // 设置创建信息
                projectShare.setCreateBy(currentUsername);
                projectShare.setCreateUserId(String.valueOf(currentUserId));
                projectShare.setCreateTime(currentTime);
                projectShare.setIsAccept("1"); // 默认未接受
                projectShare.setDelFlag("0"); // 默认未删除
                
                // 插入分享记录
                int result = projectShareMapper.insertProjectShare(projectShare);
                if (result > 0) {
                    successCount++;
                }
            } catch (Exception e) {
                // 记录异常但不中断整个批量操作
                System.err.println("为用户 " + user.getUserId() + " 创建分享记录失败: " + e.getMessage());
            }
        }
        
        // 记录批量分享操作日志
        if (successCount > 0) {
            String operationDesc = "批量分享项目给 " + successCount + " 个用户";
            if (request.getShareMessage() != null && !request.getShareMessage().isEmpty()) {
                operationDesc += "，分享消息：" + request.getShareMessage();
            }
            
            projectOperationLogService.logOperation(
                request.getProjectId(),
                "batch_share",
                operationDesc,
                "project_share",
                null, // 批量操作没有单个目标ID
                "success",
                null
            );
        }
        
        return successCount;
    }
} 