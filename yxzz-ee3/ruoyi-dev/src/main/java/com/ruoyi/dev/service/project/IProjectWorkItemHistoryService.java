package com.ruoyi.dev.service.project;

import com.ruoyi.dev.domain.ProjectWorkItemHistory;

import java.util.List;

/**
 * 项目工作项历史Service接口
 *
 * @author yxzz
 */
public interface IProjectWorkItemHistoryService {

    /**
     * 查询项目工作项历史列表
     *
     * @param projectWorkItemHistory 项目工作项历史
     * @return 项目工作项历史集合
     */
    List<ProjectWorkItemHistory> selectHistoryList(ProjectWorkItemHistory projectWorkItemHistory);

    /**
     * 查询项目工作项历史详情
     *
     * @param id 项目工作项历史ID
     * @return 项目工作项历史
     */
    ProjectWorkItemHistory selectHistoryById(Long id);

    /**
     * 查询立项申请关联的工作项历史记录
     *
     * @param applicationId 立项申请ID
     * @return 项目工作项历史集合
     */
    List<ProjectWorkItemHistory> selectHistoryByApplicationId(Long applicationId);

    /**
     * 查询评估批次关联的工作项历史记录
     *
     * @param assessmentBatchNo 评估批次号
     * @return 项目工作项历史集合
     */
    List<ProjectWorkItemHistory> selectHistoryByBatchNo(String assessmentBatchNo);

    /**
     * 新增项目工作项历史
     *
     * @param projectWorkItemHistory 项目工作项历史
     * @return 结果
     */
    boolean insertHistory(ProjectWorkItemHistory projectWorkItemHistory);

    /**
     * 批量新增项目工作项历史
     *
     * @param histories 项目工作项历史集合
     * @return 结果
     */
    boolean batchInsertHistory(List<ProjectWorkItemHistory> histories);

    /**
     * 修改项目工作项历史
     *
     * @param projectWorkItemHistory 项目工作项历史
     * @return 结果
     */
    boolean updateById(ProjectWorkItemHistory projectWorkItemHistory);

    /**
     * 删除项目工作项历史信息
     *
     * @param id 项目工作项历史ID
     * @return 结果
     */
    boolean deleteHistoryById(Long id);

    /**
     * 批量删除项目工作项历史信息
     *
     * @param ids 需要删除的项目工作项历史ID
     * @return 结果
     */
    boolean deleteHistoryByIds(Long[] ids);

    /**
     * 删除评估批次关联的工作项历史
     *
     * @param assessmentBatchNo 评估批次号
     * @return 结果
     */
    boolean deleteHistoryByBatchNo(String assessmentBatchNo);
}