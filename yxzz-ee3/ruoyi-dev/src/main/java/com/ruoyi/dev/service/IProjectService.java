package com.ruoyi.dev.service;

import java.util.List;
import java.util.Map;
import com.ruoyi.dev.domain.Project;
import com.ruoyi.dev.domain.ProjectShare;
import com.ruoyi.dev.domain.ProjectTag;

/**
 * 项目Service接口
 * 
 * @author ruoyi
 * @date 2024-01-15
 */
public interface IProjectService 
{
    /**
     * 查询项目
     * 
     * @param id 项目主键
     * @return 项目
     */
    public Project selectProjectById(Long id);

    /**
     * 查询项目详细信息（包含关联数据）
     * 
     * @param id 项目主键
     * @param userId 当前用户ID
     * @return 项目详细信息
     */
    public Map<String, Object> selectProjectDetailById(Long id, Long userId);

    /**
     * 查询项目列表
     * 
     * @param project 项目
     * @return 项目集合
     */
    public List<Project> selectProjectList(Project project);

    /**
     * 根据参数查询项目列表
     * 
     * @param project 项目基础信息
     * @param params 查询参数
     * @return 项目集合
     */
    public List<Project> selectProjectListWithParams(Project project, Map<String, Object> params);

    /**
     * 新增项目
     * 
     * @param project 项目
     * @return 结果
     */
    public int insertProject(Project project);

    /**
     * 修改项目
     * 
     * @param project 项目
     * @return 结果
     */
    public int updateProject(Project project);

    /**
     * 批量删除项目
     * 
     * @param ids 需要删除的项目主键集合
     * @return 结果
     */
    public int deleteProjectByIds(Long[] ids);

    /**
     * 删除项目信息
     * 
     * @param id 项目主键
     * @return 结果
     */
    public int deleteProjectById(Long id);

    /**
     * 根据创建者ID查询项目列表
     * 
     * @param creatorId 创建者ID
     * @return 项目集合
     */
    public List<Project> selectProjectListByCreatorId(Long creatorId);

    /**
     * 根据关键词搜索项目
     * 
     * @param keyword 关键词
     * @return 项目集合
     */
    public List<Project> searchProjectsByKeyword(String keyword);

    /**
     * 根据状态查询项目列表
     * 
     * @param status 项目状态
     * @return 项目集合
     */
    public List<Project> selectProjectListByStatus(String status);

    /**
     * 根据应用类型查询项目列表
     * 
     * @param appType 应用类型
     * @return 项目集合
     */
    public List<Project> selectProjectListByAppType(String appType);

    /**
     * 根据标签查询项目列表
     * 
     * @param tagIds 标签ID数组
     * @return 项目集合
     */
    public List<Project> selectProjectListByTags(Long[] tagIds);

    /**
     * 关注项目
     * 
     * @param projectId 项目ID
     * @param userId 用户ID
     * @return 结果
     */
    public int followProject(Long projectId, Long userId);

    /**
     * 取消关注项目
     * 
     * @param projectId 项目ID
     * @param userId 用户ID
     * @return 结果
     */
    public int unfollowProject(Long projectId, Long userId);

    /**
     * 分享项目（通过手机号）
     * 
     * @param projectId 项目ID
     * @param phoneNumber 手机号
     * @param message 分享消息
     * @param permission 权限类型（1可查看 2可编辑）
     * @return 分享结果
     */
    public Map<String, Object> shareProjectByPhone(ProjectShare projectShare);

    /**
     * 分享项目
     * 
     * @param projectId 项目ID
     * @param userIds 用户ID数组
     * @param permission 分享权限
     * @param expireTime 过期时间
     * @param message 分享消息
     * @return 分享结果
     */
    public Map<String, Object> shareProject(Long projectId, Long[] userIds, String permission, String expireTime, String message);

    /**
     * 取消分享
     * 
     * @param projectId 项目ID
     * @param shareId 分享ID
     * @return 结果
     */
    public int cancelShare(Long projectId, Long shareId);

    /**
     * 获取项目分享列表
     * 
     * @param projectId 项目ID
     * @return 分享列表
     */
    public List<Map<String, Object>> getProjectShares(Long projectId);

    /**
     * 获取项目统计信息
     * 
     * @param projectId 项目ID
     * @return 统计信息
     */
    public Map<String, Object> getProjectStatistics(Long projectId);

    /**
     * 为项目分配标签
     * 
     * @param projectId 项目ID
     * @param tagIds 标签ID数组
     * @param tags 新标签数组
     * @return 结果
     */
    public Map<String, Object> assignTags(Long projectId, Long[] tagIds, ProjectTag[] tags);

    /**
     * 移除项目标签
     * 
     * @param projectId 项目ID
     * @param tagIds 标签ID数组
     * @return 结果
     */
    public int removeTags(Long projectId, Long[] tagIds);

    /**
     * 按标签搜索项目
     * 
     * @param tagIds 标签ID数组
     * @param keyword 关键词
     * @return 项目集合
     */
    public List<Project> searchProjectsByTags(Long[] tagIds, String keyword);

    /**
     * 统计项目总数
     * 
     * @return 项目总数
     */
    public int countProjects();

    /**
     * 统计创建者的项目数量
     * 
     * @param creatorId 创建者ID
     * @return 项目数量
     */
    public int countProjectsByCreatorId(Long creatorId);

    /**
     * 更新项目访问次数
     * 
     * @param projectId 项目ID
     * @return 结果
     */
    public int updateViewCount(Long projectId);

    /**
     * 接受项目分享
     * 
     * @param shareToken 分享Token
     * @param userId 用户ID
     * @return 结果
     */
    public Map<String, Object> acceptProjectShare(ProjectShare projectShare);

    /**
     * 查询我创建的项目列表
     * 
     * @param userId 用户ID
     * @param name 项目名称
     * @param status 项目状态
     * @return 项目集合
     */
    public List<Project> selectMyCreatedProjects(Long userId, String name, String status);

    /**
     * 查询我关注的项目列表
     * 
     * @param userId 用户ID
     * @param name 项目名称
     * @param status 项目状态
     * @return 项目集合
     */
    public List<Project> selectMyFollowedProjects(Long userId, String name, String status);

    /**
     * 查询分享给我的项目列表
     * 
     * @param userId 用户ID
     * @param name 项目名称
     * @param status 项目状态
     * @return 项目集合
     */
    public List<Project> selectSharedToMeProjects(Long userId, String name, String status);

    void sharesProjectByPhone(List<ProjectShare> projectShares);

    void shareAll(ProjectShare projectShare);
}