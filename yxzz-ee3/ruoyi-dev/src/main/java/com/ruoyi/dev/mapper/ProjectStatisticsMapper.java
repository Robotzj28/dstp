package com.ruoyi.dev.mapper;

import java.util.List;
import com.ruoyi.dev.domain.ProjectStatistics;
import org.apache.ibatis.annotations.Param;

/**
 * 项目统计Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-15
 */
public interface ProjectStatisticsMapper 
{
    /**
     * 查询项目统计
     * 
     * @param id 项目统计主键
     * @return 项目统计
     */
    public ProjectStatistics selectProjectStatisticsById(Long id);

    /**
     * 查询项目统计列表
     * 
     * @param projectStatistics 项目统计
     * @return 项目统计集合
     */
    public List<ProjectStatistics> selectProjectStatisticsList(ProjectStatistics projectStatistics);

    /**
     * 新增项目统计
     * 
     * @param projectStatistics 项目统计
     * @return 结果
     */
    public int insertProjectStatistics(ProjectStatistics projectStatistics);

    /**
     * 修改项目统计
     * 
     * @param projectStatistics 项目统计
     * @return 结果
     */
    public int updateProjectStatistics(ProjectStatistics projectStatistics);

    /**
     * 删除项目统计
     * 
     * @param id 项目统计主键
     * @return 结果
     */
    public int deleteProjectStatisticsById(Long id);

    /**
     * 批量删除项目统计
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProjectStatisticsByIds(Long[] ids);

    /**
     * 根据项目ID查询统计信息
     * 
     * @param projectId 项目ID
     * @return 项目统计
     */
    public ProjectStatistics selectStatisticsByProjectId(@Param("projectId") Long projectId);

    /**
     * 根据项目ID删除统计信息
     * 
     * @param projectId 项目ID
     * @return 结果
     */
    public int deleteByProjectId(@Param("projectId") Long projectId);

    /**
     * 更新成员数量
     * 
     * @param projectId 项目ID
     * @param memberCount 成员数量
     * @return 结果
     */
    public int updateMemberCount(@Param("projectId") Long projectId, @Param("memberCount") Integer memberCount);

    /**
     * 更新文档数量
     * 
     * @param projectId 项目ID
     * @param documentCount 文档数量
     * @return 结果
     */
    public int updateDocumentCount(@Param("projectId") Long projectId, @Param("documentCount") Integer documentCount);

    /**
     * 更新分享次数
     * 
     * @param projectId 项目ID
     * @param increment 增量
     * @return 结果
     */
    public int updateShareCount(@Param("projectId") Long projectId, @Param("increment") Integer increment);

    /**
     * 更新关注次数
     * 
     * @param projectId 项目ID
     * @param increment 增量
     * @return 结果
     */
    public int updateFollowCount(@Param("projectId") Long projectId, @Param("increment") Integer increment);

    /**
     * 更新查看次数
     * 
     * @param projectId 项目ID
     * @param increment 增量
     * @return 结果
     */
    public int updateViewCount(@Param("projectId") Long projectId, @Param("increment") Integer increment);

    /**
     * 更新最后活动时间
     * 
     * @param projectId 项目ID
     * @return 结果
     */
    public int updateLastActivityTime(@Param("projectId") Long projectId);

    /**
     * 更新最后活动时间（指定时间）
     * 
     * @param projectId 项目ID
     * @param lastActivityTime 最后活动时间
     * @return 结果
     */
    public int updateLastActivityTime(@Param("projectId") Long projectId, @Param("lastActivityTime") java.util.Date lastActivityTime);

    /**
     * 增加成员数量
     *
     * @param projectId 项目ID
     * @param count 增加数量
     * @return 结果
     */
    public int incrementMemberCount(@Param("projectId") Long projectId, @Param("count") int count);

    /**
     * 减少成员数量
     *
     * @param projectId 项目ID
     * @param count 减少数量
     * @return 结果
     */
    public int decrementMemberCount(@Param("projectId") Long projectId, @Param("count") int count);

    /**
     * 增加分享次数
     *
     * @param projectId 项目ID
     * @param count 增加数量
     * @return 结果
     */
    public int incrementShareCount(@Param("projectId") Long projectId, @Param("count") int count);

    /**
     * 增加关注次数
     *
     * @param projectId 项目ID
     * @param count 增加数量
     * @return 结果
     */
    public int incrementFollowCount(@Param("projectId") Long projectId, @Param("count") int count);

    /**
     * 减少关注次数
     *
     * @param projectId 项目ID
     * @param count 减少数量
     * @return 结果
     */
    public int decrementFollowCount(@Param("projectId") Long projectId, @Param("count") int count);

    /**
     * 增加查看次数
     *
     * @param projectId 项目ID
     * @param count 增加数量
     * @return 结果
     */
    public int incrementViewCount(@Param("projectId") Long projectId, @Param("count") int count);

    /**
     * 初始化项目统计数据
     * 
     * @param projectId 项目ID
     * @return 结果
     */
    public int initProjectStatistics(@Param("projectId") Long projectId);

    /**
     * 刷新项目统计数据
     * 
     * @param projectId 项目ID
     * @return 结果
     */
    public int refreshProjectStatistics(@Param("projectId") Long projectId);

    /**
     * 批量刷新所有项目统计数据
     * 
     * @return 结果
     */
    public int refreshAllProjectStatistics();
} 