package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.ProjectGoal;
import java.util.List;
import java.util.Map;

/**
 * 项目目标管理Service接口
 * 
 * @author ruoyi
 */
public interface IProjectGoalService 
{
    /**
     * 查询项目目标管理
     * 
     * @param id 项目目标管理主键
     * @return 项目目标管理
     */
    public ProjectGoal selectProjectGoalById(Long id);

    /**
     * 根据项目ID查询项目目标详情（包含附件列表）
     * 
     * @param projectId 项目ID
     * @return 项目目标管理
     */
    public ProjectGoal selectProjectGoalDetailByProjectId(Long projectId);

    /**
     * 查询项目目标管理列表
     * 
     * @param projectGoal 项目目标管理
     * @return 项目目标管理集合
     */
    public List<ProjectGoal> selectProjectGoalList(ProjectGoal projectGoal);

    /**
     * 分页查询项目目标管理列表
     * 
     * @param query 查询条件
     * @return 项目目标管理集合
     */
    public List<ProjectGoal> page(Map<String, Object> query);

    /**
     * 新增项目目标管理
     * 
     * @param projectGoal 项目目标管理
     * @return 项目目标ID
     */
    public Long insertProjectGoal(ProjectGoal projectGoal);

    /**
     * 修改项目目标管理
     * 
     * @param projectGoal 项目目标管理
     * @return 影响行数
     */
    public void updateProjectGoal(ProjectGoal projectGoal);

    /**
     * 批量删除项目目标管理
     * 
     * @param ids 需要删除的项目目标管理主键集合
     * @return 结果
     */
    public int deleteProjectGoalByIds(Long[] ids);

    /**
     * 删除项目目标管理信息
     * 
     * @param id 项目目标管理主键
     * @return 结果
     */
    public int deleteProjectGoalById(Long id);

    /**
     * 检查项目是否已存在目标记录
     * 
     * @param projectId 项目ID
     * @param excludeId 排除的记录ID（用于更新时排除自身）
     * @return 是否存在
     */
    public boolean checkProjectGoalExists(Long projectId, Long excludeId);

    /**
     * 验证项目ID的有效性
     * 
     * @param projectId 项目ID
     * @return 是否有效
     */
    public boolean validateProjectId(Long projectId);

    /**
     * 统计项目目标数量
     * 
     * @param query 查询条件
     * @return 数量
     */
    public long countProjectGoals(Map<String, Object> query);
}
