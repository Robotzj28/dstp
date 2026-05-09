package com.ruoyi.dev.mapper;

import java.util.List;
import com.ruoyi.dev.domain.ProjectFollow;
import org.apache.ibatis.annotations.Param;

/**
 * 项目关注Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-15
 */
public interface ProjectFollowMapper 
{
    /**
     * 查询项目关注
     * 
     * @param id 项目关注主键
     * @return 项目关注
     */
    public ProjectFollow selectProjectFollowById(Long id);

    /**
     * 查询项目关注列表
     * 
     * @param projectFollow 项目关注
     * @return 项目关注集合
     */
    public List<ProjectFollow> selectProjectFollowList(ProjectFollow projectFollow);

    /**
     * 新增项目关注
     * 
     * @param projectFollow 项目关注
     * @return 结果
     */
    public int insertProjectFollow(ProjectFollow projectFollow);

    /**
     * 修改项目关注
     * 
     * @param projectFollow 项目关注
     * @return 结果
     */
    public int updateProjectFollow(ProjectFollow projectFollow);

    /**
     * 删除项目关注
     * 
     * @param id 项目关注主键
     * @return 结果
     */
    public int deleteProjectFollowById(Long id);

    /**
     * 批量删除项目关注
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProjectFollowByIds(Long[] ids);

    /**
     * 根据项目ID和用户ID查询关注记录
     * 
     * @param projectId 项目ID
     * @param userId 用户ID
     * @return 项目关注
     */
    public ProjectFollow selectFollowByProjectIdAndUserId(@Param("projectId") Long projectId, @Param("userId") Long userId);

    /**
     * 根据用户ID查询关注的项目列表
     * 
     * @param userId 用户ID
     * @return 关注集合
     */
    public List<ProjectFollow> selectFollowsByUserId(@Param("userId") Long userId);

    /**
     * 根据项目ID查询关注列表
     * 
     * @param projectId 项目ID
     * @return 关注集合
     */
    public List<ProjectFollow> selectFollowsByProjectId(@Param("projectId") Long projectId);

    /**
     * 检查用户是否关注项目
     * 
     * @param projectId 项目ID
     * @param userId 用户ID
     * @return 结果
     */
    public int checkFollowExists(@Param("projectId") Long projectId, @Param("userId") Long userId);

    /**
     * 统计项目关注数量
     * 
     * @param projectId 项目ID
     * @return 关注数量
     */
    public int countFollowsByProjectId(@Param("projectId") Long projectId);

    /**
     * 统计用户关注的项目数量
     * 
     * @param userId 用户ID
     * @return 关注数量
     */
    public int countFollowsByUserId(@Param("userId") Long userId);

    /**
     * 根据项目ID和用户ID删除关注
     * 
     * @param projectId 项目ID
     * @param userId 用户ID
     * @return 结果
     */
    public int deleteByProjectIdAndUserId(@Param("projectId") Long projectId, @Param("userId") Long userId);

    /**
     * 根据项目ID删除所有关注
     * 
     * @param projectId 项目ID
     * @return 结果
     */
    public int deleteByProjectId(@Param("projectId") Long projectId);

    /**
     * 将已软删除的关注记录恢复为有效
     *
     * @param projectId 项目ID
     * @param userId 用户ID
     * @return 结果
     */
    public int reactivateByProjectIdAndUserId(@Param("projectId") Long projectId, @Param("userId") Long userId);
} 