package com.ruoyi.dev.service.impl;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.dev.domain.Project;
import com.ruoyi.dev.domain.ProjectShare;
import com.ruoyi.dev.domain.ProjectTag;
import com.ruoyi.dev.mapper.*;
import com.ruoyi.dev.service.IProjectCodeService;
import com.ruoyi.dev.service.IProjectOperationLogService;
import com.ruoyi.dev.service.IProjectService;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * 项目Service业务层处理
 *
 * @author ruoyi
 * @date 2024-01-15
 */
@Service
public class ProjectServiceImpl implements IProjectService {
    @Autowired
    private ProjectMapper projectMapper;

    @Autowired
    private ProjectTagMapper projectTagMapper;

    @Autowired
    private ProjectMemberMapper projectMemberMapper;

    @Autowired
    private ProjectShareMapper projectShareMapper;

    @Autowired
    private ProjectFollowMapper projectFollowMapper;

    @Autowired
    private IProjectOperationLogService projectOperationLogService;

    @Autowired
    private ISysUserService userService;

    @Autowired
    private IProjectCodeService projectCodeService;

    /**
     * 查询项目
     *
     * @param id 项目主键
     * @return 项目
     */
    @Override
    public Project selectProjectById(Long id) {
        return projectMapper.selectProjectById(id);
    }

    /**
     * 查询项目详细信息（包含关联数据）
     *
     * @param id     项目主键
     * @param userId 当前用户ID
     * @return 项目详细信息
     */
    @Override
    public Map<String, Object> selectProjectDetailById(Long id, Long userId) {
        Map<String, Object> result = new HashMap<>();

        // 基础项目信息
        Project project = projectMapper.selectProjectById(id);
        result.put("project", project);

        // 项目标签
        List<ProjectTag> tags = projectTagMapper.selectTagsByProjectId(id);
        result.put("tags", tags);

        // 项目成员数量
        int memberCount = projectMemberMapper.countMembersByProjectId(id);
        result.put("memberCount", memberCount);

        // 创建人和分享用户信息列表
        List<Map<String, Object>> projectUsers = new ArrayList<>();

        // 添加项目创建人信息
        if (project != null && project.getCreateUserId() != null) {
            Map<String, Object> creator = new HashMap<>();
            try {
                SysUser creatorUser = userService.selectUserById(Long.valueOf(project.getCreateUserId()));
                if (creatorUser != null) {
                    creator.put("userId", creatorUser.getUserId());
                    creator.put("userName", creatorUser.getUserName());
                    creator.put("nickName", creatorUser.getNickName());
                    creator.put("phonenumber", creatorUser.getPhonenumber());
                    creator.put("avatar", creatorUser.getAvatar());
                } else {
                    creator.put("userId", project.getCreateUserId());
                    creator.put("userName", "未知用户");
                    creator.put("nickName", "未知用户");
                    creator.put("phonenumber", "");
                    creator.put("avatar", "");
                }
            } catch (Exception e) {
                creator.put("userId", project.getCreateUserId());
                creator.put("userName", "创建者-" + project.getCreateUserId());
                creator.put("nickName", "创建者");
                creator.put("phonenumber", "");
                creator.put("avatar", "");
            }
            creator.put("isCreator", true);
            creator.put("permission", "2"); // 创建者拥有编辑权限
            creator.put("permissionText", "项目创建者");
            creator.put("status", "1"); // 创建者状态为已接受
            creator.put("statusText", "项目创建者");
            projectUsers.add(creator);
        }

        // 添加分享用户信息
        List<ProjectShare> shares = projectShareMapper.selectProjectShareListByProjectId(id);
        if (shares != null && !shares.isEmpty()) {
            for (ProjectShare share : shares) {
                Map<String, Object> sharedUser = new HashMap<>();

                // 查询接收者用户信息
                if (share.getRecipientUserId() != null) {
                    try {
                        SysUser receiverUser = userService.selectUserById(share.getRecipientUserId());
                        if (receiverUser != null) {
                            sharedUser.put("shareId", share.getId());
                            sharedUser.put("userId", receiverUser.getUserId());
                            sharedUser.put("userName", receiverUser.getUserName());
                            sharedUser.put("nickName", receiverUser.getNickName());
                            sharedUser.put("phonenumber", receiverUser.getPhonenumber());
                            sharedUser.put("avatar", receiverUser.getAvatar());
                        } else {
                            sharedUser.put("shareId", share.getId());
                            sharedUser.put("userId", share.getRecipientUserId());
                            sharedUser.put("userName", "未知用户");
                            sharedUser.put("nickName", "未知用户");
                            sharedUser.put("phonenumber", share.getRecipientPhone());
                            sharedUser.put("avatar", "");
                        }
                    } catch (Exception e) {
                        sharedUser.put("shareId", share.getId());
                        sharedUser.put("userId", share.getRecipientUserId());
                        sharedUser.put("userName", "接收者-" + share.getRecipientUserId());
                        sharedUser.put("nickName", "接收者");
                        sharedUser.put("phonenumber", share.getRecipientPhone());
                        sharedUser.put("avatar", "");
                    }
                } else {
                    // 只有手机号的用户
                    sharedUser.put("shareId", share.getId());
                    sharedUser.put("userId", null);
                    sharedUser.put("userName", "手机用户");
                    sharedUser.put("nickName", "手机用户");
                    sharedUser.put("phonenumber", share.getRecipientPhone());
                    sharedUser.put("avatar", "");
                }

                sharedUser.put("isCreator", false);
                sharedUser.put("permission", share.getPermission());
                sharedUser.put("permissionText", "1".equals(share.getPermission()) ? "可查看" : "可编辑");
                sharedUser.put("shareTime", share.getCreateTime());
                sharedUser.put("acceptTime", share.getAcceptTime());
                sharedUser.put("shareMessage", share.getShareMessage());
                sharedUser.put("createTime", share.getCreateTime());

                projectUsers.add(sharedUser);
            }
        }
        result.put("projectUsers", projectUsers);

        // 查询当前用户对该项目的权限
        String userPermission = "0"; // 默认无权限
        String permissionText = "无权限";

        if (userId != null) {
            // 首先检查用户是否是项目创建者
            if (project != null && userId.equals(Long.valueOf(project.getCreateUserId()))) {
                userPermission = "2"; // 创建者拥有编辑权限
                permissionText = "项目创建者";
            } else {
                // 查询分享权限
                ProjectShare userShare = projectShareMapper.selectProjectShareByProjectIdAndUserId(project.getId(), userId);
                if (userShare != null) {
                    userPermission = userShare.getPermission();
                    switch (userPermission) {
                        case "1":
                            permissionText = "可查看";
                            break;
                        case "2":
                            permissionText = "可编辑";
                            break;
                        default:
                            permissionText = "无权限";
                            break;
                    }
                }
            }
        }

        result.put("userPermission", userPermission);
        result.put("userPermissionText", permissionText);

        return result;
    }

    /**
     * 查询项目列表
     *
     * @param project 项目
     * @return 项目集合
     */
    @Override
    public List<Project> selectProjectList(Project project) {
        return projectMapper.selectProjectList(project);
    }

    /**
     * 根据参数查询项目列表
     *
     * @param project 项目基础信息
     * @param params  查询参数
     * @return 项目集合
     */
    @Override
    public List<Project> selectProjectListWithParams(Project project, Map<String, Object> params) {
        return projectMapper.selectProjectListWithParams(project, params);
    }

    /**
     * 新增项目
     *
     * @param project 项目
     * @return 结果
     */
    @Override
    public int insertProject(Project project) {
        Long userId = SecurityUtils.getUserId();
        String userName = SecurityUtils.getNickName();
        project.setCreateUserId(String.valueOf(userId));
        project.setCreateBy(userName);
        project.setCreateTime(DateUtils.getNowDate());

        int result = projectMapper.insertProject(project);

        // 处理项目标签 - 直接在标签表中设置 project_id
        if (result > 0 && project.getTags() != null && !project.getTags().isEmpty()) {
            for (ProjectTag tag : project.getTags()) {
                // 设置标签的项目关联
                tag.setProjectId(project.getId());
                tag.setCreateBy(userName);
                tag.setCreateTime(DateUtils.getNowDate());
                tag.setCreateUserId(String.valueOf(userId));
                tag.setDelFlag("0");
                tag.setStatus("active");
                if (tag.getIsSystem() == null) {
                    tag.setIsSystem(false);
                }
                if (tag.getUsageCount() == null) {
                    tag.setUsageCount(1);
                } else {
                    // 如果标签已存在，增加使用次数
                    tag.setUsageCount(tag.getUsageCount() + 1);
                }

                // 如果是新标签（没有ID），直接插入
                projectTagMapper.insertProjectTag(tag);
            }
        }

        // 记录操作日志
        if (result > 0) {
            String operationType = "create";
            String operationDesc = "draft".equals(project.getStatus()) ?
                    "保存草稿项目：" + project.getName() :
                    "创建项目：" + project.getName();

            projectOperationLogService.logOperation(
                    project.getId(),
                    operationType,
                    operationDesc,
                    "project",
                    project.getId(),
                    "success",
                    null
            );
        }

        return result;
    }

    /**
     * 修改项目
     *
     * @param project 项目
     * @return 结果
     */
    @Override
    @Transactional
    public int updateProject(Project project) {
        // 获取原项目信息用于日志记录
        Project oldProject = projectMapper.selectProjectById(project.getId());

        project.setUpdateBy(SecurityUtils.getNickName());
        project.setUpdateTime(DateUtils.getNowDate());

        int result = projectMapper.updateProject(project);

        // 处理项目标签更新
        if (result > 0) {
            // 1. 删除现有的项目标签（通过设置project_id为null或删除标志）
            projectTagMapper.deleteTagsByProjectId(project.getId());

            // 2. 添加新的项目标签
            if (project.getTags() != null && !project.getTags().isEmpty()) {
                String userName = SecurityUtils.getNickName();
                Long userId = SecurityUtils.getUserId();

                for (ProjectTag tag : project.getTags()) {
                    // 设置标签的项目关联
                    tag.setProjectId(project.getId());
                    tag.setCreateBy(userName);
                    tag.setCreateTime(DateUtils.getNowDate());
                    tag.setCreateUserId(String.valueOf(userId));
                    tag.setUpdateBy(userName);
                    tag.setUpdateTime(DateUtils.getNowDate());
                    tag.setUpdateUserId(String.valueOf(userId));
                    tag.setDelFlag("0");
                    tag.setStatus("active");

                    if (tag.getIsSystem() == null) {
                        tag.setIsSystem(false);
                    }
                    if (tag.getUsageCount() == null) {
                        tag.setUsageCount(1);
                    }

                    // 插入新标签
                    projectTagMapper.insertProjectTag(tag);
                }
            }
        }

        // 记录操作日志
        if (result > 0 && oldProject != null) {
            String operationType = "update";
            String operationDesc = "修改项目：" + project.getName();

            // 如果状态从草稿变为其他状态，记录为发布操作
            if (!"active".equals(oldProject.getStatus()) && "active".equals(project.getStatus())) {
                operationType = "active";
                operationDesc = "发布项目：" + project.getName();
            }
            // 如果状态变为草稿，记录为保存草稿操作
            else if (!"draft".equals(oldProject.getStatus()) && "draft".equals(project.getStatus())) {
                operationType = "draft";
                operationDesc = "保存为草稿：" + project.getName();
            }
            // 如果状态变为草稿，记录为保存草稿操作
            else if (!"completed".equals(oldProject.getStatus()) && "completed".equals(project.getStatus())) {
                operationType = "completed";
                operationDesc = "保存为已完成：" + project.getName();

                //清理AI使用过程中上传的文件
                projectCodeService.removeByProjectId(project.getId());
            }
            // 如果状态变为草稿，记录为保存草稿操作
            else if (!"paused".equals(oldProject.getStatus()) && "paused".equals(project.getStatus())) {
                operationType = "paused";
                operationDesc = "保存为暂停：" + project.getName();
            }

            projectOperationLogService.logOperation(
                    project.getId(),
                    operationType,
                    operationDesc,
                    "project",
                    project.getId(),
                    "success",
                    null
            );
        }

        return result;
    }

    /**
     * 批量删除项目
     *
     * @param ids 需要删除的项目主键集合
     * @return 结果
     */
    @Override
    public int deleteProjectByIds(Long[] ids) {
        return projectMapper.deleteProjectByIds(ids);
    }

    /**
     * 删除项目信息
     *
     * @param id 项目主键
     * @return 结果
     */
    @Override
    public int deleteProjectById(Long id) {
        return projectMapper.deleteProjectById(id);
    }

    /**
     * 根据创建者ID查询项目列表
     *
     * @param creatorId 创建者ID
     * @return 项目集合
     */
    @Override
    public List<Project> selectProjectListByCreatorId(Long creatorId) {
        return projectMapper.selectProjectsByCreatorId(creatorId);
    }

    /**
     * 根据关键词搜索项目
     *
     * @param keyword 关键词
     * @return 项目集合
     */
    @Override
    public List<Project> searchProjectsByKeyword(String keyword) {
        return projectMapper.selectProjectListByKeyword(keyword);
    }

    /**
     * 根据状态查询项目列表
     *
     * @param status 项目状态
     * @return 项目集合
     */
    @Override
    public List<Project> selectProjectListByStatus(String status) {
        return projectMapper.selectProjectListByStatus(status);
    }

    /**
     * 根据应用类型查询项目列表
     *
     * @param appType 应用类型
     * @return 项目集合
     */
    @Override
    public List<Project> selectProjectListByAppType(String appType) {
        return projectMapper.selectProjectListByAppType(appType);
    }

    /**
     * 根据标签查询项目列表
     *
     * @param tagIds 标签ID数组
     * @return 项目集合
     */
    @Override
    public List<Project> selectProjectListByTags(Long[] tagIds) {
        return projectMapper.selectProjectListByTags(tagIds);
    }

    /**
     * 关注项目
     *
     * @param projectId 项目ID
     * @param userId    用户ID
     * @return 结果
     */
    @Override
    public int followProject(Long projectId, Long userId) {
        // 若已存在有效关注，直接返回1
        int exists = projectFollowMapper.checkFollowExists(projectId, userId);
        if (exists > 0) {
            return 1;
        }
        // 先尝试把软删除记录恢复
        int reactivated = projectFollowMapper.reactivateByProjectIdAndUserId(projectId, userId);
        if (reactivated > 0) {
            return reactivated;
        }
        // 新增关注
        com.ruoyi.dev.domain.ProjectFollow follow = new com.ruoyi.dev.domain.ProjectFollow();
        follow.setProjectId(projectId);
        follow.setUserId(userId);
        follow.setFollowTime(new Date());
        follow.setDelFlag("0");
        follow.setCreateTime(new Date());
        follow.setCreateBy(String.valueOf(userId));
        follow.setCreateUserId(String.valueOf(userId));
        return projectFollowMapper.insertProjectFollow(follow);
    }

    /**
     * 取消关注项目
     *
     * @param projectId 项目ID
     * @param userId    用户ID
     * @return 结果
     */
    @Override
    public int unfollowProject(Long projectId, Long userId) {
        // 将关注记录置为删除
        return projectFollowMapper.deleteByProjectIdAndUserId(projectId, userId);
    }

    /**
     * 分享项目（通过手机号）
     *
     * @return 分享结果
     */
    @Override
    @Transactional
    public Map<String, Object> shareProjectByPhone(ProjectShare projectShare) {
        Map<String, Object> result = new HashMap<>();

        try {
            // 获取当前用户ID
            Long currentUserId = SecurityUtils.getUserId();

            // 获取项目信息
            Project project = projectMapper.selectProjectById(projectShare.getProjectId());
            if (project == null) {
                result.put("success", false);
                result.put("message", "项目不存在");
                return result;
            }

            // 检查是否已经分享给该手机号
            ProjectShare existingShare = projectShareMapper.selectProjectShareByProjectIdAndPhone(projectShare.getProjectId(), projectShare.getRecipientPhone());
            if (existingShare != null) {
                result.put("success", false);
                result.put("message", "该手机号已收到分享邀请，请勿重复发送");
                return result;
            }

            // 生成分享Token
            String shareToken = UUID.randomUUID().toString().replaceAll("-", "");

            // 生成分享URL
            //String shareUrl = "http://localhost:8080/api/projects/accept-share?token=" + shareToken;

            // 创建分享记录
            projectShare.setSharerUserId(currentUserId);
            //projectShare.setShareUrl(shareUrl);
            projectShare.setShareToken(shareToken);
            projectShare.setIsAccept("0"); // 0未接受
            projectShare.setCreateTime(DateUtils.getNowDate());

            // 设置过期时间（7天后过期）
           /* Date expireDate = new Date(System.currentTimeMillis() + 7 * 24 * 60 * 60 * 1000L);
            projectShare.setExpireTime(expireDate);*/

            // 保存分享记录
            int insertResult = projectShareMapper.insertProjectShare(projectShare);
            if (insertResult <= 0) {
                result.put("success", false);
                result.put("message", "分享记录保存失败");
                return result;
            }

            result.put("success", true);
            result.put("message", "项目分享成功，短信已发送");
            result.put("shareId", projectShare.getId());
            result.put("shareToken", shareToken);
            //result.put("shareUrl", shareUrl);
            result.put("phoneNumber", projectShare.getRecipientPhone());

        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "分享失败：" + e.getMessage());
            e.printStackTrace();
        }
        return result;
    }


    /**
     * 定向分享-通过手机号
     *
     * @param projectShares
     */
    @Override
    public void sharesProjectByPhone(List<ProjectShare> projectShares) {
        // 获取当前用户ID
        Long currentUserId = SecurityUtils.getUserId();
        String nickName = SecurityUtils.getNickName();
        if (StringUtils.isEmpty(projectShares)) {
            throw new ServiceException("请求参数不能为空");
        }
        for (ProjectShare projectShare : projectShares
        ) {
            // 获取项目信息
            Project project = projectMapper.selectProjectById(projectShare.getProjectId());
            if (StringUtils.isNull(project)) {
                continue;
            }

            // 检查是否已经分享给该手机号
            ProjectShare existingShare = projectShareMapper.selectProjectShareByProjectIdAndPhone(projectShare.getProjectId(), projectShare.getRecipientPhone());
            if (StringUtils.isNotNull(existingShare)) {
                continue;
            }

            // 生成分享Token
            String shareToken = UUID.randomUUID().toString().replaceAll("-", "");

            // 生成分享URL
            //String shareUrl = "http://localhost:8080/api/projects/accept-share?token=" + shareToken;
            // 创建分享记录
            projectShare.setSharerUserId(currentUserId);
            projectShare.setSharerUserName(nickName);
            //projectShare.setShareUrl(shareUrl);
            projectShare.setShareToken(shareToken);
            projectShare.setIsAccept("0"); // 0未接受
            projectShare.setCreateTime(DateUtils.getNowDate());

            // 设置过期时间（7天后过期）
           /* Date expireDate = new Date(System.currentTimeMillis() + 7 * 24 * 60 * 60 * 1000L);
            projectShare.setExpireTime(expireDate);*/
            // 保存分享记录
            projectShareMapper.insertProjectShare(projectShare);
        }

    }

    /**
     * 分享-所有人都可以通过链接注册
     */
    @Override
    public void shareAll(ProjectShare projectShare) {
        // 获取项目信息
        Project project = projectMapper.selectProjectById(projectShare.getProjectId());
        if (StringUtils.isNull(project)) {
            throw new ServiceException("项目信息不存在");
        }

        // 检查是否已经分享给该手机号
        ProjectShare existingShare = projectShareMapper.selectProjectShareByProjectIdAndPhone(projectShare.getProjectId(), projectShare.getRecipientPhone());
        if (StringUtils.isNotNull(existingShare)) {
            return;
        }
        //projectShare.setShareUrl(shareUrl);
        // 生成分享Token
        String shareToken = UUID.randomUUID().toString().replaceAll("-", "");
        projectShare.setShareToken(shareToken);
        projectShare.setIsAccept("1"); // 0未接受
        projectShare.setCreateTime(DateUtils.getNowDate());
        // 保存分享记录
        projectShareMapper.insertProjectShare(projectShare);
    }

    /**
     * 分享项目
     *
     * @param projectId  项目ID
     * @param userIds    用户ID数组
     * @param permission 分享权限
     * @param expireTime 过期时间
     * @param message    分享消息
     * @return 分享结果
     */
    @Override
    @Transactional
    public Map<String, Object> shareProject(Long projectId, Long[] userIds, String permission, String expireTime, String message) {
        // 保持原有方法兼容性，暂时返回简单结果
        Map<String, Object> result = new HashMap<>();
        result.put("success", false);
        result.put("message", "请使用新的分享接口");
        return result;
    }

    /**
     * 取消分享
     *
     * @param projectId 项目ID
     * @param shareId   分享ID
     * @return 结果
     */
    @Override
    public int cancelShare(Long projectId, Long shareId) {
        return projectShareMapper.deleteProjectShareById(shareId);
    }

    /**
     * 获取项目分享列表
     *
     * @param projectId 项目ID
     * @return 分享列表
     */
    @Override
    public List<Map<String, Object>> getProjectShares(Long projectId) {
        List<ProjectShare> projectShares = projectShareMapper.selectProjectShareByProjectId(projectId);
        List<Map<String, Object>> result = new ArrayList<>();

        for (ProjectShare share : projectShares) {
            Map<String, Object> shareInfo = new HashMap<>();
            shareInfo.put("shareId", share.getId());
            shareInfo.put("projectId", share.getProjectId());
            shareInfo.put("receiverPhone", share.getRecipientPhone());
            shareInfo.put("receiverUserId", share.getRecipientUserId());
            shareInfo.put("shareMessage", share.getShareMessage());
            shareInfo.put("shareUrl", share.getShareUrl());
            shareInfo.put("isAccept", share.getIsAccept());
            shareInfo.put("permission", share.getPermission());
            shareInfo.put("acceptTime", share.getAcceptTime());
            shareInfo.put("createTime", share.getCreateTime());

            // 根据状态和权限添加显示文本
            String statusText = "";
            switch (share.getIsAccept()) {
                case "0":
                    statusText = "未接受";
                    break;
                case "1":
                    statusText = "已接受";
                    break;
                case "2":
                    statusText = "已拒绝";
                    break;
                case "3":
                    statusText = "已过期";
                    break;
                default:
                    statusText = "未知";
                    break;
            }
            shareInfo.put("statusText", statusText);

            String permissionText = "";
            switch (share.getPermission()) {
                case "1":
                    permissionText = "可查看";
                    break;
                case "2":
                    permissionText = "可编辑";
                    break;
                default:
                    permissionText = "未知";
                    break;
            }
            shareInfo.put("permissionText", permissionText);

            result.add(shareInfo);
        }

        return result;
    }

    /**
     * 获取项目统计信息
     *
     * @param projectId 项目ID
     * @return 统计信息
     */
    @Override
    public Map<String, Object> getProjectStatistics(Long projectId) {
        Map<String, Object> result = new HashMap<>();
        result.put("memberCount", 0);
        result.put("documentCount", 0);
        result.put("shareCount", 0);
        result.put("followCount", 0);
        result.put("viewCount", 0);
        result.put("lastActivityTime", null);
        return result;
    }

    /**
     * 为项目分配标签
     *
     * @param projectId 项目ID
     * @param tagIds    标签ID数组
     * @param tags      新标签数组
     * @return 结果
     */
    @Override
    public Map<String, Object> assignTags(Long projectId, Long[] tagIds, ProjectTag[] tags) {
        Map<String, Object> result = new HashMap<>();
        result.put("assignedCount", 0);
        result.put("tags", Arrays.asList());
        return result;
    }

    /**
     * 移除项目标签
     *
     * @param projectId 项目ID
     * @param tagIds    标签ID数组
     * @return 结果
     */
    @Override
    public int removeTags(Long projectId, Long[] tagIds) {
        return 1;
    }

    /**
     * 按标签搜索项目
     *
     * @param tagIds  标签ID数组
     * @param keyword 关键词
     * @return 项目集合
     */
    @Override
    public List<Project> searchProjectsByTags(Long[] tagIds, String keyword) {
        return Arrays.asList();
    }

    /**
     * 统计项目总数
     *
     * @return 项目总数
     */
    @Override
    public int countProjects() {
        return projectMapper.countProjects();
    }

    /**
     * 统计创建者的项目数量
     *
     * @param creatorId 创建者ID
     * @return 项目数量
     */
    @Override
    public int countProjectsByCreatorId(Long creatorId) {
        return projectMapper.countProjectsByCreatorId(creatorId);
    }

    /**
     * 更新项目访问次数
     *
     * @param projectId 项目ID
     * @return 结果
     */
    @Override
    public int updateViewCount(Long projectId) {
        return 1;
    }

    /**
     * 接受项目分享
     *
     * @return 结果
     */
    @Override
    @Transactional
    public Map<String, Object> acceptProjectShare(ProjectShare projectShare) {
        Map<String, Object> result = new HashMap<>();

        try {

            ProjectShare share = projectShareMapper.selectProjectShareByProjectIdAndPhone(projectShare.getProjectId(), projectShare.getRecipientPhone());
            if (share == null) {
                result.put("success", false);
                result.put("message", "分享链接无效");
                return result;
            }


            // 更新分享记录状态
            share.setIsAccept("1"); // 1已接受
            share.setRecipientUserId(projectShare.getRecipientUserId());
            share.setAcceptTime(DateUtils.getNowDate());
            share.setUpdateTime(DateUtils.getNowDate());

            int updateResult = projectShareMapper.updateProjectShare(share);
            if (updateResult <= 0) {
                result.put("success", false);
                result.put("message", "接受分享失败");
                return result;
            }

            // TODO: 这里可以添加将用户添加为项目成员的逻辑
            // 例如：projectMemberMapper.insertProjectMember(projectMember);

            result.put("success", true);
            result.put("message", "成功接受项目分享");
            result.put("shareMessage", projectShare.getShareMessage());
            result.put("sharerUserId", projectShare.getSharerUserId());

        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "接受分享失败：" + e.getMessage());
            e.printStackTrace();
        }

        return result;
    }

    /**
     * 查询我创建的项目列表
     *
     * @param userId 用户ID
     * @param name   项目名称
     * @param status 项目状态
     * @return 项目集合
     */
    @Override
    public List<Project> selectMyCreatedProjects(Long userId, String name, String status) {
        return projectMapper.selectMyCreatedProjects(userId, name, status);
    }

    /**
     * 查询我关注的项目列表
     *
     * @param userId 用户ID
     * @param name   项目名称
     * @param status 项目状态
     * @return 项目集合
     */
    @Override
    public List<Project> selectMyFollowedProjects(Long userId, String name, String status) {
        return projectMapper.selectMyFollowedProjects(userId, name, status);
    }

    /**
     * 查询分享给我的项目列表
     *
     * @param userId 用户ID
     * @param name   项目名称
     * @param status 项目状态
     * @return 项目集合
     */
    @Override
    public List<Project> selectSharedToMeProjects(Long userId, String name, String status) {
        return projectMapper.selectSharedToMeProjects(userId, name, status);
    }


    /**
     * 获取分享状态文本
     */
    private String getShareStatusText(String status) {
        if (status == null) {
            return "未知状态";
        }
        switch (status) {
            case "0":
                return "未接受";
            case "1":
                return "已接受";
            case "2":
                return "已拒绝";
            case "3":
                return "已过期";
            default:
                return "未知状态";
        }
    }
} 