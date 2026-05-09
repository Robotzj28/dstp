package com.ruoyi.dev.service.impl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.dev.domain.RequirementAttachment;
import com.ruoyi.dev.mapper.RequirementAttachmentMapper;
import com.ruoyi.dev.service.IRequirementAttachmentService;

/**
 * 需求附件Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-01-16
 */
@Service
public class RequirementAttachmentServiceImpl implements IRequirementAttachmentService {
    
    @Autowired
    private RequirementAttachmentMapper requirementAttachmentMapper;

    /**
     * 查询需求附件
     * 
     * @param id 需求附件主键
     * @return 需求附件
     */
    @Override
    public RequirementAttachment selectRequirementAttachmentById(Long id) {
        return requirementAttachmentMapper.selectRequirementAttachmentById(id);
    }

    /**
     * 查询需求附件列表
     * 
     * @param requirementId 需求ID
     * @return 需求附件
     */
    @Override
    public List<RequirementAttachment> selectRequirementAttachmentList(Long requirementId) {
        return requirementAttachmentMapper.selectRequirementAttachmentList(requirementId);
    }

    /**
     * 新增需求附件
     * 
     * @param requirementAttachment 需求附件
     * @return 结果
     */
    @Override
    public int insertRequirementAttachment(RequirementAttachment requirementAttachment) {
        // 设置创建信息
        requirementAttachment.setCreateBy(SecurityUtils.getNickName());
        requirementAttachment.setCreateTime(DateUtils.getNowDate());
        requirementAttachment.setDelFlag("0");
        
        // 设置上传信息
        if (requirementAttachment.getUploadUserId() == null) {
            requirementAttachment.setUploadUserId(SecurityUtils.getUserId());
        }
        if (requirementAttachment.getUploadTime() == null) {
            requirementAttachment.setUploadTime(new Date());
        }
        
        return requirementAttachmentMapper.insertRequirementAttachment(requirementAttachment);
    }

    /**
     * 批量保存需求附件
     * 
     * @param requirementId 需求ID
     * @param attachments 附件列表
     * @return 结果
     */
    @Override
    @Transactional
    public int batchSaveAttachments(Long requirementId, List<RequirementAttachment> attachments) {
        if (attachments == null || attachments.isEmpty()) {
            return 0;
        }
        
        // 设置需求ID和创建信息
        String currentUser = SecurityUtils.getNickName();
        Long currentUserId = SecurityUtils.getUserId();
        Date currentTime = DateUtils.getNowDate();
        
        for (RequirementAttachment attachment : attachments) {
            attachment.setRequirementId(requirementId);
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
        
        return requirementAttachmentMapper.batchInsertRequirementAttachments(attachments);
    }

    /**
     * 修改需求附件
     * 
     * @param requirementAttachment 需求附件
     * @return 结果
     */
    @Override
    public int updateRequirementAttachment(RequirementAttachment requirementAttachment) {
        requirementAttachment.setUpdateBy(SecurityUtils.getNickName());
        requirementAttachment.setUpdateTime(DateUtils.getNowDate());
        return requirementAttachmentMapper.updateRequirementAttachment(requirementAttachment);
    }

    /**
     * 批量删除需求附件
     * 
     * @param ids 需要删除的需求附件主键
     * @return 结果
     */
    @Override
    public int deleteRequirementAttachmentByIds(Long[] ids) {
        return requirementAttachmentMapper.deleteRequirementAttachmentByIds(ids);
    }

    /**
     * 删除需求附件信息
     * 
     * @param id 需求附件主键
     * @return 结果
     */
    @Override
    public int deleteRequirementAttachmentById(Long id) {
        return requirementAttachmentMapper.deleteRequirementAttachmentById(id);
    }

    /**
     * 根据需求ID删除所有附件
     * 
     * @param requirementId 需求ID
     * @return 结果
     */
    @Override
    public int deleteAttachmentsByRequirementId(Long requirementId) {
        return requirementAttachmentMapper.deleteAttachmentsByRequirementId(requirementId);
    }

    /**
     * 统计需求的附件数量
     * 
     * @param requirementId 需求ID
     * @return 附件数量
     */
    @Override
    public int countAttachmentsByRequirementId(Long requirementId) {
        return requirementAttachmentMapper.countAttachmentsByRequirementId(requirementId);
    }
} 