package com.ruoyi.dev.service;

import java.util.List;
import java.util.Map;
import com.ruoyi.dev.domain.ProjectGitRepository;

/**
 * Git仓库管理Service接口
 * 
 * @author ruoyi
 * @date 2024-01-16
 */
public interface IProjectGitRepositoryService 
{
    /**
     * 查询Git仓库管理
     * 
     * @param id Git仓库管理主键
     * @return Git仓库管理
     */
    public ProjectGitRepository selectProjectGitRepositoryById(Long id);

    /**
     * 查询Git仓库管理列表
     * 
     * @param projectGitRepository Git仓库管理
     * @return Git仓库管理集合
     */
    public List<ProjectGitRepository> selectProjectGitRepositoryList(ProjectGitRepository projectGitRepository);

    /**
     * 查询Git仓库管理列表（带参数查询）
     * 
     * @param query 查询参数
     * @return Git仓库管理集合
     */
    public List<ProjectGitRepository> list(Map<String, Object> query);

    /**
     * 新增Git仓库管理
     * 
     * @param projectGitRepository Git仓库管理
     * @return 结果
     */
    public int insertProjectGitRepository(ProjectGitRepository projectGitRepository);

    /**
     * 修改Git仓库管理
     * 
     * @param projectGitRepository Git仓库管理
     * @return 结果
     */
    public int updateProjectGitRepository(ProjectGitRepository projectGitRepository);

    /**
     * 批量删除Git仓库管理
     * 
     * @param ids 需要删除的Git仓库管理主键集合
     * @return 结果
     */
    public int deleteProjectGitRepositoryByIds(Long[] ids);

    /**
     * 删除Git仓库管理信息
     * 
     * @param id Git仓库管理主键
     * @return 结果
     */
    public int deleteProjectGitRepositoryById(Long id);

    /**
     * 创建Git仓库记录（API接口）
     * 
     * @param request 创建请求参数
     * @return 创建结果
     */
    public Map<String, Object> create(Map<String, Object> request);

    /**
     * 更新Git仓库信息（API接口）
     * 
     * @param request 更新请求参数
     * @return 更新结果
     */
    public Map<String, Object> update(Map<String, Object> request);

    /**
     * 获取Git仓库详情（API接口）
     * 
     * @param id Git仓库ID
     * @param projectId 项目ID
     * @return 仓库详情
     */
    public Map<String, Object> detail(Long id, Long projectId);

    /**
     * 删除Git仓库记录（API接口）
     * 
     * @param id Git仓库ID
     * @param projectId 项目ID
     * @return 删除结果
     */
    public Map<String, Object> remove(Long id, Long projectId);

    /**
     * 检查Git地址是否重复
     * 
     * @param projectId 项目ID
     * @param gitUrl Git地址
     * @param excludeId 排除的记录ID（用于更新时排除自己）
     * @return 是否重复
     */
    public boolean checkGitUrlExists(Long projectId, String gitUrl, Long excludeId);

    /**
     * 获取项目Git仓库统计信息
     * 
     * @param projectId 项目ID
     * @return 统计信息
     */
    public Map<String, Object> getStatistics(Long projectId);

    /**
     * 验证Git地址格式
     * 
     * @param gitUrl Git地址
     * @return 验证结果
     */
    public Map<String, Object> validateGitUrl(String gitUrl);
}
