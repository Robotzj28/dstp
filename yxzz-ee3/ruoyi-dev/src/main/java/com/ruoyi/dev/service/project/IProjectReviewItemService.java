package com.ruoyi.dev.service.project;

import com.ruoyi.dev.domain.ProjectReviewItem;
import com.ruoyi.dev.domain.ProjectReviewItemHistory;
import com.ruoyi.dev.domain.dto.ReviewItemDTO;

import java.util.List;
import java.util.Map;

/**
 * 项目评审项Service接口
 *
 * @author yxzz
 */
public interface IProjectReviewItemService {

    /**
     * 获取项目评审项列表
     *
     * @param applicationId 立项申请ID
     * @return 评审项列表
     */
    List<ProjectReviewItem> getReviewItemsByApplicationId(Long applicationId);

    /**
     * 获取项目指定类型的评审项
     *
     * @param applicationId 立项申请ID
     * @param reviewTypeId 评审类型ID
     * @return 评审项
     */
    ProjectReviewItem getReviewItemByTypeAndApp(Long applicationId, Long reviewTypeId);

    /**
     * 创建或更新评审项
     *
     * @param reviewItemDTO 评审项DTO
     * @return 结果
     */
    Map<String, Object> saveOrUpdateReviewItem(ReviewItemDTO reviewItemDTO);

    /**
     * 检查项目评审状态
     * 
     * @param applicationId 立项申请ID
     * @return 是否全部通过
     */
    boolean checkAllReviewItemsPassed(Long applicationId);
    
    /**
     * 获取评审项历史记录列表
     *
     * @param reviewItemId 评审项ID
     * @return 历史记录列表
     */
    List<ProjectReviewItemHistory> getHistoryByReviewItemId(Long reviewItemId);
    
    /**
     * 获取评审项历史记录列表
     *
     * @param applicationId 立项申请ID
     * @param reviewTypeId 评审类型ID
     * @return 历史记录列表
     */
    List<ProjectReviewItemHistory> getHistoryByTypeAndApp(Long applicationId, Long reviewTypeId);
}