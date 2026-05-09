package com.ruoyi.dev.service.impl.project;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.domain.*;
import com.ruoyi.dev.domain.dto.ReviewItemDTO;
import com.ruoyi.dev.enums.*;
import com.ruoyi.dev.mapper.*;
import com.ruoyi.dev.service.project.IProjectReviewItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * 项目评审项Service实现
 *
 * @author yxzz
 */
@Service
public class ProjectReviewItemServiceImpl implements IProjectReviewItemService {

    @Autowired
    private ProjectReviewItemMapper projectReviewItemMapper;

    @Autowired
    private ProjectReviewItemParticipantMapper projectReviewItemParticipantMapper;

    @Autowired
    private ProjectApplicationMapper projectApplicationMapper;
    
    @Autowired
    private ProjectReviewItemHistoryMapper projectReviewItemHistoryMapper;
    
    @Autowired
    private ProjectReviewItemHistoryParticipantMapper projectReviewItemHistoryParticipantMapper;

    @Override
    public List<ProjectReviewItem> getReviewItemsByApplicationId(Long applicationId) {
        List<ProjectReviewItem> reviewItems = projectReviewItemMapper.selectProjectReviewItemByApplicationId(applicationId);
        // 查询参与人
        for (ProjectReviewItem reviewItem : reviewItems) {
            List<ProjectReviewItemParticipant> participants = 
                projectReviewItemParticipantMapper.selectProjectReviewItemParticipantByReviewItemId(reviewItem.getId());
            reviewItem.setParticipants(participants);
        }
        return reviewItems;
    }

    @Override
    public ProjectReviewItem getReviewItemByTypeAndApp(Long applicationId, Long reviewTypeId) {
        ProjectReviewItem reviewItem = projectReviewItemMapper.selectProjectReviewItemByTypeAndApp(applicationId, reviewTypeId);
        if (reviewItem != null) {
            // 查询参与人
            List<ProjectReviewItemParticipant> participants =
                projectReviewItemParticipantMapper.selectProjectReviewItemParticipantByReviewItemId(reviewItem.getId());
            reviewItem.setParticipants(participants);
        }
        return reviewItem;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> saveOrUpdateReviewItem(ReviewItemDTO reviewItemDTO) {
        // 检查立项申请
        ProjectApplication application = projectApplicationMapper.selectById(reviewItemDTO.getApplicationId());
        if (application == null) {
            throw new RuntimeException("立项申请不存在");
        }
        
        // 检查评审类型
        ReviewType reviewType = ReviewType.getById(reviewItemDTO.getReviewTypeId());
        if (reviewType == null) {
            throw new RuntimeException("评审类型不存在");
        }
        
        // 查询评审项
        ProjectReviewItem reviewItem = null;
        if (reviewItemDTO.getId() != null) {
            reviewItem = projectReviewItemMapper.selectById(reviewItemDTO.getId());
        } else {
            reviewItem = projectReviewItemMapper.selectProjectReviewItemByTypeAndApp(
                reviewItemDTO.getApplicationId(), 
                reviewItemDTO.getReviewTypeId());
        }
        
        // 如果没有评审项，则创建一个
        if (reviewItem == null) {
            reviewItem = new ProjectReviewItem();
            reviewItem.setApplicationId(reviewItemDTO.getApplicationId());
            reviewItem.setReviewTypeId(reviewItemDTO.getReviewTypeId());
            reviewItem.setReviewTypeName(reviewType.getName());
            reviewItem.setStatus(reviewItemDTO.getStatus());
            reviewItem.setReviewMethod(reviewItemDTO.getReviewMethod());
            reviewItem.setReviewTime(reviewItemDTO.getReviewTime());
            reviewItem.setReviewComments(reviewItemDTO.getReviewComments());
            reviewItem.setReviewRound(1); // 默认第一轮评审
            reviewItem.setCreateBy(SecurityUtils.getUsername());
            reviewItem.setCreateUserId(SecurityUtils.getUserId().toString());
            reviewItem.setCreateTime(DateUtils.getNowDate());
            reviewItem.setUpdateBy(SecurityUtils.getUsername());
            reviewItem.setUpdateUserId(SecurityUtils.getUserId().toString());
            reviewItem.setUpdateTime(DateUtils.getNowDate());
            reviewItem.setDelFlag("0");
            
            // 保存评审项
            projectReviewItemMapper.insert(reviewItem);
            
            // 保存历史记录
            saveReviewItemHistory(reviewItem, reviewItemDTO.getParticipants());
        } else {
            // 更新评审项，增加评审轮次
            reviewItem.setStatus(reviewItemDTO.getStatus());
            reviewItem.setReviewMethod(reviewItemDTO.getReviewMethod());
            reviewItem.setReviewTime(reviewItemDTO.getReviewTime());
            reviewItem.setReviewComments(reviewItemDTO.getReviewComments());
            // 增加评审轮次
            if (reviewItem.getReviewRound() == null) {
                reviewItem.setReviewRound(1);
            } else {
                reviewItem.setReviewRound(reviewItem.getReviewRound() + 1);
            }
            reviewItem.setUpdateBy(SecurityUtils.getUsername());
            reviewItem.setUpdateUserId(SecurityUtils.getUserId().toString());
            reviewItem.setUpdateTime(DateUtils.getNowDate());
            
            projectReviewItemMapper.updateById(reviewItem);
            
            // 保存历史记录
            saveReviewItemHistory(reviewItem, reviewItemDTO.getParticipants());
        }
        
        // 处理参与人
        if (reviewItemDTO.getParticipants() != null && !reviewItemDTO.getParticipants().isEmpty()) {
            // 删除原有参与人
            projectReviewItemParticipantMapper.deleteProjectReviewItemParticipantByReviewItemId(reviewItem.getId());
            
            // 添加新的参与人
            List<ProjectReviewItemParticipant> participants = new ArrayList<>();
            for (ReviewItemDTO.Participant participantDto : reviewItemDTO.getParticipants()) {
                ProjectReviewItemParticipant participant = new ProjectReviewItemParticipant();
                participant.setReviewItemId(reviewItem.getId());
                participant.setUserId(participantDto.getUserId());
                participant.setUserName(participantDto.getName());
                participant.setPosition(participantDto.getPosition());
                participant.setCreateTime(DateUtils.getNowDate());
                participant.setUpdateTime(DateUtils.getNowDate());
                participants.add(participant);
            }
            projectReviewItemParticipantMapper.batchInsertProjectReviewItemParticipant(participants);
        }
        
        // 检查所有评审项是否都已通过，更新申请状态
        boolean allPassed = checkAllReviewItemsPassed(reviewItemDTO.getApplicationId());
        boolean hasRejected = checkHasRejectedReviewItems(reviewItemDTO.getApplicationId());
        
        // 判断是否是合同相关的评审类型
        boolean isContractReview = isContractReviewType(reviewType);
        
        // 更新立项申请的评审状态
        ProjectApplication updateApp = new ProjectApplication();
        updateApp.setId(application.getId());
        
        // 只有非合同类评审才更新常规的评审状态
        if (!isContractReview) {
            if (hasRejected) {
                updateApp.setReviewStatus(ReviewStatus.REJECTED.getCode());
            } else {
                updateApp.setReviewStatus(allPassed ? ReviewStatus.APPROVED.getCode() : ReviewStatus.IN_PROGRESS.getCode());
            }
            updateApp.setStage(ProjectStage.CONTRACT_APPLICATION.getCode());
        }
        // 处理合同评审状态
        else {
            // 检查合同相关评审项的状态
            String contractReviewStatusCode = determineContractReviewStatus(reviewItemDTO.getApplicationId());
            updateApp.setContractReviewStatus(contractReviewStatusCode);
            updateApp.setStage(ProjectStage.CONTRACT_REGISTRATION.getCode());
        }
        
        updateApp.setUpdateBy(SecurityUtils.getUsername());
        updateApp.setUpdateUserId(SecurityUtils.getUserId().toString());
        updateApp.setUpdateTime(DateUtils.getNowDate());
        projectApplicationMapper.updateById(updateApp);
        
        // 返回结果
        Map<String, Object> result = new HashMap<>();
        result.put("id", reviewItem.getId());
        result.put("applicationId", reviewItem.getApplicationId());
        result.put("reviewTypeId", reviewItem.getReviewTypeId());
        result.put("reviewTypeName", reviewItem.getReviewTypeName());
        result.put("status", reviewItem.getStatus());
        result.put("reviewMethod", reviewItem.getReviewMethod());
        result.put("reviewTime", reviewItem.getReviewTime());
        result.put("reviewComments", reviewItem.getReviewComments());
        result.put("allPassed", allPassed);
        if (isContractReview) {
            result.put("contractReviewStatus", determineContractReviewStatus(reviewItemDTO.getApplicationId()));
        }
        
        return result;
    }
    
    /**
     * 检查是否有评审项被拒绝
     * 
     * @param applicationId 立项申请ID
     * @return 是否有评审项被拒绝
     */
    private boolean checkHasRejectedReviewItems(Long applicationId) {
        // 查询所有评审项
        List<ProjectReviewItem> items = projectReviewItemMapper.selectProjectReviewItemByApplicationId(applicationId);
        
        // 检查是否有任何一项被拒绝
        for (ProjectReviewItem item : items) {
            if (ReviewItemStatus.REJECTED.getCode().equals(item.getStatus())) {
                return true;
            }
        }
        
        return false;
    }

    /**
     * 判断是否是合同相关的评审类型
     * 
     * @param reviewType 评审类型
     * @return 是否是合同相关的评审类型
     */
    private boolean isContractReviewType(ReviewType reviewType) {
        return reviewType == ReviewType.CONTRACT_QUOTATION ||
               reviewType == ReviewType.CONTRACT_TECHNICAL ||
               reviewType == ReviewType.CONTRACT_PAYMENT ||
               reviewType == ReviewType.CONTRACT_SCHEDULE ||
               reviewType == ReviewType.CONTRACT_DOCUMENT ||
               reviewType == ReviewType.CONTRACT_BENEFIT;
    }
    
    /**
     * 确定合同评审状态
     * 
     * @param applicationId 立项申请ID
     * @return 合同评审状态码
     */
    private String determineContractReviewStatus(Long applicationId) {
        // 获取所有合同评审项
        List<ProjectReviewItem> items = projectReviewItemMapper.selectProjectReviewItemByApplicationId(applicationId);
        
        boolean hasReviewing = false;
        boolean hasRejected = false;
        int contractReviewCount = 0;
        int passedCount = 0;
        
        for (ProjectReviewItem item : items) {
            // 只考虑合同相关的评审项
            if (isContractReviewType(ReviewType.getById(item.getReviewTypeId()))) {
                contractReviewCount++;
                
                if (ReviewItemStatus.PASSED.getCode().equals(item.getStatus())) {
                    passedCount++;
                } else if (ReviewItemStatus.REJECTED.getCode().equals(item.getStatus())) {
                    hasRejected = true;
                } else if (ReviewItemStatus.PENDING.getCode().equals(item.getStatus())) {
                    hasReviewing = true;
                }
            }
        }
        
        // 如果没有合同评审项，返回未评审
        if (contractReviewCount == 0) {
            return ContractReviewStatus.NOT_REVIEWED.getCode();
        }
        
        // 有任何一项被拒绝，整体状态就是拒绝
        if (hasRejected) {
            return ContractReviewStatus.REJECTED.getCode();
        }
        
        // 如果所有合同评审项都通过，状态是通过
        if (passedCount == contractReviewCount) {
            return ContractReviewStatus.APPROVED.getCode();
        }
        
        // 其他情况是评审中
        return ContractReviewStatus.REVIEWING.getCode();
    }
    
    /**
     * 保存评审项历史记录
     * 
     * @param reviewItem 评审项
     * @param participantDTOs 参与人DTO列表
     */
    private void saveReviewItemHistory(ProjectReviewItem reviewItem, List<ReviewItemDTO.Participant> participantDTOs) {
        // 创建历史记录
        ProjectReviewItemHistory history = new ProjectReviewItemHistory();
        history.setReviewItemId(reviewItem.getId());
        history.setApplicationId(reviewItem.getApplicationId());
        history.setReviewTypeId(reviewItem.getReviewTypeId());
        history.setReviewTypeName(reviewItem.getReviewTypeName());
        history.setStatus(reviewItem.getStatus());
        history.setReviewMethod(reviewItem.getReviewMethod());
        history.setReviewRound(reviewItem.getReviewRound());
        history.setReviewTime(reviewItem.getReviewTime());
        history.setReviewComments(reviewItem.getReviewComments());
        history.setCreateBy(SecurityUtils.getUsername());
        history.setCreateUserId(SecurityUtils.getUserId().toString());
        history.setCreateTime(DateUtils.getNowDate());
        
        // 保存历史记录
        projectReviewItemHistoryMapper.insert(history);
        
        // 保存参与人
        if (participantDTOs != null && !participantDTOs.isEmpty()) {
            List<ProjectReviewItemHistoryParticipant> participants = new ArrayList<>();
            for (ReviewItemDTO.Participant participantDto : participantDTOs) {
                ProjectReviewItemHistoryParticipant participant = new ProjectReviewItemHistoryParticipant();
                participant.setHistoryId(history.getId());
                participant.setUserId(participantDto.getUserId());
                participant.setUserName(participantDto.getName());
                participant.setPosition(participantDto.getPosition());
                participant.setCreateTime(DateUtils.getNowDate());
                participants.add(participant);
            }
            projectReviewItemHistoryParticipantMapper.batchInsertProjectReviewItemHistoryParticipant(participants);
        }
    }

    @Override
    public boolean checkAllReviewItemsPassed(Long applicationId) {
        // 查询所有评审项
        List<ProjectReviewItem> items = projectReviewItemMapper.selectProjectReviewItemByApplicationId(applicationId);
        
        // 如果没有评审项，则返回false
        if (items.isEmpty()) {
            return false;
        }
        
        // 检查是否有6个评审项，每个类型都要有
        if (items.size() < 6) {
            return false;
        }
        
        // 创建一个集合来跟踪已经评审的类型
        Set<Long> reviewedTypeIds = new HashSet<>();
        for (ProjectReviewItem item : items) {
            // 如果有任何一项不是PASSED状态，直接返回false
            if (!ReviewItemStatus.PASSED.getCode().equals(item.getStatus())) {
                return false;
            }
            reviewedTypeIds.add(item.getReviewTypeId());
        }
        
        // 检查是否所有6种评审类型都已评审
        return reviewedTypeIds.size() == 6;
    }
    
    @Override
    public List<ProjectReviewItemHistory> getHistoryByReviewItemId(Long reviewItemId) {
        List<ProjectReviewItemHistory> historyList = projectReviewItemHistoryMapper.selectHistoryByReviewItemId(reviewItemId);
        // 查询参与人
        for (ProjectReviewItemHistory history : historyList) {
            List<ProjectReviewItemHistoryParticipant> participants = 
                projectReviewItemHistoryParticipantMapper.selectProjectReviewItemHistoryParticipantByHistoryId(history.getId());
            history.setParticipants(participants);
        }
        return historyList;
    }
    
    @Override
    public List<ProjectReviewItemHistory> getHistoryByTypeAndApp(Long applicationId, Long reviewTypeId) {
        List<ProjectReviewItemHistory> historyList = projectReviewItemHistoryMapper.selectHistoryByTypeAndApp(applicationId, reviewTypeId);
        // 查询参与人
        for (ProjectReviewItemHistory history : historyList) {
            List<ProjectReviewItemHistoryParticipant> participants = 
                projectReviewItemHistoryParticipantMapper.selectProjectReviewItemHistoryParticipantByHistoryId(history.getId());
            history.setParticipants(participants);
        }
        return historyList;
    }
}