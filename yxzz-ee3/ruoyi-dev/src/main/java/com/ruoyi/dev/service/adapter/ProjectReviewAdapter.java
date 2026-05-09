package com.ruoyi.dev.service.adapter;

import com.ruoyi.dev.domain.ProjectReviewItem;
import com.ruoyi.dev.domain.ProjectReviewItemHistory;
import com.ruoyi.dev.domain.vo.ProjectReviewItemHistoryVO;
import com.ruoyi.dev.domain.vo.ProjectReviewItemVO;
import com.ruoyi.dev.enums.ReviewItemStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 项目评审数据适配器
 *
 * @author yxzz
 */
public class ProjectReviewAdapter {

    /**
     * 将评审项转换为视图对象
     * 
     * @param reviewItem 评审项
     * @return 评审项视图对象
     */
    public static ProjectReviewItemVO toReviewItemVO(ProjectReviewItem reviewItem) {
        if (reviewItem == null) {
            return null;
        }
        
        ProjectReviewItemVO itemVO = new ProjectReviewItemVO();
        itemVO.setId(reviewItem.getId());
        itemVO.setApplicationId(reviewItem.getApplicationId());
        itemVO.setReviewTypeId(reviewItem.getReviewTypeId());
        itemVO.setReviewTypeName(reviewItem.getReviewTypeName());
        itemVO.setStatus(reviewItem.getStatus());
        
        // 设置状态文本
        if (ReviewItemStatus.PASSED.getCode().equals(reviewItem.getStatus())) {
            itemVO.setStatusText(ReviewItemStatus.PASSED.getInfo());
        } else if (ReviewItemStatus.REJECTED.getCode().equals(reviewItem.getStatus())) {
            itemVO.setStatusText(ReviewItemStatus.REJECTED.getInfo());
        } else {
            itemVO.setStatusText(ReviewItemStatus.PENDING.getInfo());
        }
        
        itemVO.setReviewMethod(reviewItem.getReviewMethod());
        itemVO.setReviewRound(reviewItem.getReviewRound());
        itemVO.setReviewTime(reviewItem.getReviewTime());
        itemVO.setReviewComments(reviewItem.getReviewComments());
        itemVO.setCreateBy(reviewItem.getCreateBy());
        itemVO.setCreateTime(reviewItem.getCreateTime());
        itemVO.setUpdateBy(reviewItem.getUpdateBy());
        itemVO.setUpdateTime(reviewItem.getUpdateTime());
        
        // 转换参与人列表
        if (reviewItem.getParticipants() != null && !reviewItem.getParticipants().isEmpty()) {
            List<ProjectReviewItemVO.ReviewParticipant> participantVOs = reviewItem.getParticipants().stream()
                .map(p -> {
                    ProjectReviewItemVO.ReviewParticipant participantVO = new ProjectReviewItemVO.ReviewParticipant();
                    participantVO.setUserId(p.getUserId());
                    participantVO.setName(p.getUserName());
                    participantVO.setPosition(p.getPosition());
                    return participantVO;
                })
                .collect(Collectors.toList());
            itemVO.setParticipants(participantVOs);
        } else {
            itemVO.setParticipants(new ArrayList<>());
        }
        
        return itemVO;
    }
    
    /**
     * 将评审项列表转换为视图对象列表
     * 
     * @param reviewItems 评审项列表
     * @return 评审项视图对象列表
     */
    public static List<ProjectReviewItemVO> toReviewItemVOList(List<ProjectReviewItem> reviewItems) {
        if (reviewItems == null || reviewItems.isEmpty()) {
            return new ArrayList<>();
        }
        
        return reviewItems.stream()
            .map(ProjectReviewAdapter::toReviewItemVO)
            .collect(Collectors.toList());
    }
    
    /**
     * 将评审项历史记录转换为视图对象
     * 
     * @param history 评审项历史记录
     * @return 评审项历史记录视图对象
     */
    public static ProjectReviewItemHistoryVO toReviewItemHistoryVO(ProjectReviewItemHistory history) {
        if (history == null) {
            return null;
        }
        
        ProjectReviewItemHistoryVO historyVO = new ProjectReviewItemHistoryVO();
        historyVO.setId(history.getId());
        historyVO.setReviewItemId(history.getReviewItemId());
        historyVO.setApplicationId(history.getApplicationId());
        historyVO.setReviewTypeId(history.getReviewTypeId());
        historyVO.setReviewTypeName(history.getReviewTypeName());
        historyVO.setStatus(history.getStatus());
        
        // 设置状态文本
        if (ReviewItemStatus.PASSED.getCode().equals(history.getStatus())) {
            historyVO.setStatusText(ReviewItemStatus.PASSED.getInfo());
        } else if (ReviewItemStatus.REJECTED.getCode().equals(history.getStatus())) {
            historyVO.setStatusText(ReviewItemStatus.REJECTED.getInfo());
        } else {
            historyVO.setStatusText(ReviewItemStatus.PENDING.getInfo());
        }
        
        historyVO.setReviewMethod(history.getReviewMethod());
        historyVO.setReviewRound(history.getReviewRound());
        historyVO.setReviewTime(history.getReviewTime());
        historyVO.setReviewComments(history.getReviewComments());
        historyVO.setCreateBy(history.getCreateBy());
        historyVO.setCreateTime(history.getCreateTime());
        
        // 转换参与人列表
        if (history.getParticipants() != null && !history.getParticipants().isEmpty()) {
            List<ProjectReviewItemHistoryVO.ReviewParticipant> participantVOs = history.getParticipants().stream()
                .map(p -> {
                    ProjectReviewItemHistoryVO.ReviewParticipant participantVO = new ProjectReviewItemHistoryVO.ReviewParticipant();
                    participantVO.setUserId(p.getUserId());
                    participantVO.setName(p.getUserName());
                    participantVO.setPosition(p.getPosition());
                    return participantVO;
                })
                .collect(Collectors.toList());
            historyVO.setParticipants(participantVOs);
        } else {
            historyVO.setParticipants(new ArrayList<>());
        }
        
        return historyVO;
    }
    
    /**
     * 将评审项历史记录列表转换为视图对象列表
     * 
     * @param historyList 评审项历史记录列表
     * @return 评审项历史记录视图对象列表
     */
    public static List<ProjectReviewItemHistoryVO> toReviewItemHistoryVOList(List<ProjectReviewItemHistory> historyList) {
        if (historyList == null || historyList.isEmpty()) {
            return new ArrayList<>();
        }
        
        return historyList.stream()
            .map(ProjectReviewAdapter::toReviewItemHistoryVO)
            .collect(Collectors.toList());
    }
}