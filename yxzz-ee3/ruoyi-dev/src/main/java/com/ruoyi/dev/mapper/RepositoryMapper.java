package com.ruoyi.dev.mapper;

import java.util.List;
import com.ruoyi.dev.domain.Repository;
import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;

/**
 * 仓库信息Mapper接口 - 从库操作
 * 
 * @author ruoyi
 * @date 2025-01-27
 */
@DataSource(DataSourceType.SLAVE)
public interface RepositoryMapper 
{
    /**
     * 查询仓库信息
     * 
     * @param id 仓库信息主键
     * @return 仓库信息
     */
    public Repository selectRepositoryById(String id);

    /**
     * 查询仓库信息列表
     * 
     * @param repository 仓库信息
     * @return 仓库信息集合
     */
    public List<Repository> selectRepositoryList(Repository repository);

    /**
     * 新增仓库信息
     * 
     * @param repository 仓库信息
     * @return 结果
     */
    public int insertRepository(Repository repository);

    /**
     * 修改仓库信息
     * 
     * @param repository 仓库信息
     * @return 结果
     */
    public int updateRepository(Repository repository);

    /**
     * 删除仓库信息
     * 
     * @param id 仓库信息主键
     * @return 结果
     */
    public int deleteRepositoryById(String id);

    /**
     * 批量删除仓库信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteRepositoryByIds(String[] ids);

    /**
     * 根据仓库名称查询仓库信息
     * 
     * @param name 仓库名称
     * @return 仓库信息
     */
    public Repository selectRepositoryByName(String name);

    /**
     * 根据Git地址查询仓库信息
     * 
     * @param gitUrl Git地址
     * @return 仓库信息
     */
    public Repository selectRepositoryByGitUrl(String gitUrl);

    /**
     * 根据工作空间ID查询仓库列表
     * 
     * @param workspaceId 工作空间ID
     * @return 仓库信息集合
     */
    public List<Repository> selectRepositoryListByWorkspaceId(String workspaceId);

    /**
     * 检查仓库名称是否唯一
     * 
     * @param name 仓库名称
     * @return 结果
     */
    public int checkRepositoryNameUnique(String name);

    /**
     * 检查Git地址是否唯一
     * 
     * @param gitUrl Git地址
     * @return 结果
     */
    public int checkRepositoryGitUrlUnique(String gitUrl);

    /**
     * 根据分组查询仓库列表
     * 
     * @param group 分组名称
     * @return 仓库信息集合
     */
    public List<Repository> selectRepositoryListByGroup(String group);

    /**
     * 根据项目ID查询仓库列表
     * 
     * @param projectId 项目ID
     * @return 仓库信息集合
     */
    public List<Repository> selectRepositoryListByProjectId(Long projectId);
}
