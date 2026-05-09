package com.ruoyi.dev.service.impl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.dev.domain.RequirementAnalysisAttachment;
import com.ruoyi.dev.mapper.RequirementAnalysisAttachmentMapper;
import com.ruoyi.dev.service.IRequirementAnalysisAttachmentService;

/**
 * 需求分析附件Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-01-16
 */
@Service
public class RequirementAnalysisAttachmentServiceImpl implements IRequirementAnalysisAttachmentService {
    
    @Autowired
    private RequirementAnalysisAttachmentMapper requirementAnalysisAttachmentMapper;

    /**
     * 查询需求分析附件
     * 
     * @param id 需求分析附件主键
     * @return 需求分析附件
     */
    @Override
    public RequirementAnalysisAttachment selectRequirementAnalysisAttachmentById(Long id) {
        return requirementAnalysisAttachmentMapper.selectRequirementAnalysisAttachmentById(id);
    }

    /**
     * 查询需求分析附件列表
     * 
     * @param analysisId 需求分析ID
     * @return 需求分析附件
     */
    @Override
    public List<RequirementAnalysisAttachment> selectRequirementAnalysisAttachmentList(Long analysisId) {
        return requirementAnalysisAttachmentMapper.selectRequirementAnalysisAttachmentList(analysisId);
    }

    /**
     * 新增需求分析附件
     * 
     * @param requirementAnalysisAttachment 需求分析附件
     * @return 结果
     */
    @Override
    public int insertRequirementAnalysisAttachment(RequirementAnalysisAttachment requirementAnalysisAttachment) {
        // 设置创建信息
        requirementAnalysisAttachment.setCreateBy(SecurityUtils.getNickName());
        requirementAnalysisAttachment.setCreateTime(DateUtils.getNowDate());
        requirementAnalysisAttachment.setDelFlag("0");
        
        // 设置上传信息
        if (requirementAnalysisAttachment.getUploadUserId() == null) {
            requirementAnalysisAttachment.setUploadUserId(SecurityUtils.getUserId());
        }
        if (requirementAnalysisAttachment.getUploadTime() == null) {
            requirementAnalysisAttachment.setUploadTime(new Date());
        }
        
        return requirementAnalysisAttachmentMapper.insertRequirementAnalysisAttachment(requirementAnalysisAttachment);
    }

    /**
     * 批量保存需求分析附件
     * 
     * @param analysisId 需求分析ID
     * @param attachments 附件列表
     * @return 结果
     */
    @Override
    @Transactional
    public int batchSaveAttachments(Long analysisId, List<RequirementAnalysisAttachment> attachments) {
        if (attachments == null || attachments.isEmpty()) {
            return 0;
        }
        
        // 设置需求分析ID和创建信息
        String currentUser = SecurityUtils.getNickName();
        Long currentUserId = SecurityUtils.getUserId();
        Date currentTime = DateUtils.getNowDate();
        
        for (RequirementAnalysisAttachment attachment : attachments) {
            attachment.setAnalysisId(analysisId);
            attachment.setCreateBy(currentUser);
            attachment.setCreateTime(currentTime);
            attachment.setDelFlag("0");
            
            if (attachment.getUploadUserId() == null) {
                attachment.setUploadUserId(currentUserId);
            }
            if (attachment.getUploadTime() == null) {
                attachment.setUploadTime(currentTime);
            }
        }
        
        return requirementAnalysisAttachmentMapper.batchInsertRequirementAnalysisAttachments(attachments);
    }

    /**
     * 修改需求分析附件
     * 
     * @param requirementAnalysisAttachment 需求分析附件
     * @return 结果
     */
    @Override
    public int updateRequirementAnalysisAttachment(RequirementAnalysisAttachment requirementAnalysisAttachment) {
        requirementAnalysisAttachment.setUpdateBy(SecurityUtils.getNickName());
        requirementAnalysisAttachment.setUpdateTime(DateUtils.getNowDate());
        return requirementAnalysisAttachmentMapper.updateRequirementAnalysisAttachment(requirementAnalysisAttachment);
    }

    /**
     * 批量删除需求分析附件
     * 
     * @param ids 需要删除的需求分析附件主键
     * @return 结果
     */
    @Override
    public int deleteRequirementAnalysisAttachmentByIds(Long[] ids) {
        return requirementAnalysisAttachmentMapper.deleteRequirementAnalysisAttachmentByIds(ids);
    }

    /**
     * 删除需求分析附件信息
     * 
     * @param id 需求分析附件主键
     * @return 结果
     */
    @Override
    public int deleteRequirementAnalysisAttachmentById(Long id) {
        return requirementAnalysisAttachmentMapper.deleteRequirementAnalysisAttachmentById(id);
    }

    /**
     * 根据需求分析ID删除所有附件
     * 
     * @param analysisId 需求分析ID
     * @return 结果
     */
    @Override
    public int deleteAttachmentsByAnalysisId(Long analysisId) {
        return requirementAnalysisAttachmentMapper.deleteAttachmentsByAnalysisId(analysisId);
    }

    /**
     * 统计需求分析的附件数量
     * 
     * @param analysisId 需求分析ID
     * @return 附件数量
     */
    @Override
    public int countAttachmentsByAnalysisId(Long analysisId) {
        return requirementAnalysisAttachmentMapper.countAttachmentsByAnalysisId(analysisId);
    }
} 