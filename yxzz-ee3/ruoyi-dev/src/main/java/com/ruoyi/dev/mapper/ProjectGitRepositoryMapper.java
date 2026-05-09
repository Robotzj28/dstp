package com.ruoyi.dev.mapper;

import java.util.List;
import com.ruoyi.dev.domain.ProjectGitRepository;
import java.util.Map;

/**
 * Git仓库管理Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-16
 */
public interface ProjectGitRepositoryMapper 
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
     * @param repository Git仓库管理对象
     * @param params 查询参数
     * @return Git仓库管理集合
     */
    public List<ProjectGitRepository> selectProjectGitRepositoryListWithParams(ProjectGitRepository repository, Map<String, Object> params);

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
     * 删除Git仓库管理
     * 
     * @param id Git仓库管理主键
     * @return 结果
     */
    public int deleteProjectGitRepositoryById(Long id);

    /**
     * 批量删除Git仓库管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProjectGitRepositoryByIds(Long[] ids);

    /**
     * 检查Git地址是否重复
     * 
     * @param projectId 项目ID
     * @param gitUrl Git地址
     * @param excludeId 排除的记录ID（用于更新时排除自己）
     * @return 重复的记录数
     */
    public int checkGitUrlExists(Long projectId, String gitUrl, Long excludeId);

    /**
     * 根据项目ID和Git地址查询记录
     * 
     * @param projectId 项目ID
     * @param gitUrl Git地址
     * @return Git仓库记录
     */
    public ProjectGitRepository selectByProjectIdAndGitUrl(Long projectId, String gitUrl);

    /**
     * 统计项目下的Git仓库数量
     * 
     * @param projectId 项目ID
     * @return 仓库数量
     */
    public int countByProjectId(Long projectId);

    /**
     * 根据编程语言统计仓库数量
     * 
     * @param projectId 项目ID
     * @return 语言统计结果
     */
    public List<Map<String, Object>> countByLanguage(Long projectId);
}
