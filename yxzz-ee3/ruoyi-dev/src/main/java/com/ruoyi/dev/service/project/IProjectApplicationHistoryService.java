package com.ruoyi.dev.service.project;

import com.ruoyi.dev.domain.ProjectApplicationHistory;

import java.util.List;

/**
 * 立项申请历史Service接口
 *
 * @author yxzz
 */
public interface IProjectApplicationHistoryService {

    /**
     * 查询立项申请历史列表
     *
     * @param projectApplicationHistory 立项申请历史
     * @return 立项申请历史集合
     */
    List<ProjectApplicationHistory> selectHistoryList(ProjectApplicationHistory projectApplicationHistory);

    /**
     * 查询立项申请历史详情
     *
     * @param id 立项申请历史ID
     * @return 立项申请历史
     */
    ProjectApplicationHistory selectHistoryById(Long id);

    /**
     * 查询原立项申请最新的历史记录
     *
     * @param originalApplicationId 原立项申请ID
     * @return 立项申请历史
     */
    ProjectApplicationHistory selectLatestByOriginalId(Long originalApplicationId);

    /**
     * 查询评估批次的历史记录
     *
     * @param assessmentBatchNo 评估批次号
     * @return 立项申请历史
     */
    ProjectApplicationHistory selectByBatchNo(String assessmentBatchNo);

    /**
     * 新增立项申请历史
     *
     * @param projectApplicationHistory 立项申请历史
     * @return 结果
     */
    boolean insertHistory(ProjectApplicationHistory projectApplicationHistory);

    /**
     * 修改立项申请历史
     *
     * @param projectApplicationHistory 立项申请历史
     * @return 结果
     */
    boolean updateById(ProjectApplicationHistory projectApplicationHistory);

    /**
     * 删除立项申请历史信息
     *
     * @param id 立项申请历史ID
     * @return 结果
     */
    boolean deleteHistoryById(Long id);

    /**
     * 批量删除立项申请历史信息
     *
     * @param ids 需要删除的立项申请历史ID
     * @return 结果
     */
    boolean deleteHistoryByIds(Long[] ids);
}