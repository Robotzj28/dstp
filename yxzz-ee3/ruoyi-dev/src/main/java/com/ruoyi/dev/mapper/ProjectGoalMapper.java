package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectGoal;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 项目目标管理Mapper接口
 * 
 * @author ruoyi
 */
public interface ProjectGoalMapper 
{
    /**
     * 查询项目目标管理
     * 
     * @param id 项目目标管理主键
     * @return 项目目标管理
     */
    public ProjectGoal selectProjectGoalById(Long id);

    /**
     * 根据项目ID查询项目目标
     * 
     * @param projectId 项目ID
     * @return 项目目标管理
     */
    public ProjectGoal selectProjectGoalByProjectId(Long projectId);

    /**
     * 查询项目目标管理列表
     * 
     * @param projectGoal 项目目标管理
     * @return 项目目标管理集合
     */
    public List<ProjectGoal> selectProjectGoalList(ProjectGoal projectGoal);

    /**
     * 根据参数查询项目目标管理列表
     * 
     * @param projectGoal 项目目标基础信息
     * @param params 查询参数
     * @return 项目目标管理集合
     */
    public List<ProjectGoal> selectProjectGoalListWithParams(@Param("projectGoal") ProjectGoal projectGoal, 
                                                           @Param("params") Map<String, Object> params);

    /**
     * 新增项目目标管理
     * 
     * @param projectGoal 项目目标管理
     * @return 结果
     */
    public int insertProjectGoal(ProjectGoal projectGoal);

    /**
     * 修改项目目标管理
     * 
     * @param projectGoal 项目目标管理
     * @return 结果
     */
    public int updateProjectGoal(ProjectGoal projectGoal);

    /**
     * 删除项目目标管理
     * 
     * @param id 项目目标管理主键
     * @return 结果
     */
    public int deleteProjectGoalById(Long id);

    /**
     * 批量删除项目目标管理
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteProjectGoalByIds(Long[] ids);

    /**
     * 检查项目是否已存在目标记录
     * 
     * @param projectId 项目ID
     * @param excludeId 排除的记录ID（用于更新时排除自身）
     * @return 记录数量
     */
    public int checkProjectGoalExists(@Param("projectId") Long projectId, @Param("excludeId") Long excludeId);
}
