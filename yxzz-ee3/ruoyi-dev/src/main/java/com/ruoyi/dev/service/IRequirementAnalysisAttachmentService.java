package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.RequirementAnalysisAttachment;
import java.util.List;

/**
 * 需求分析附件Service接口
 * 
 * @author ruoyi
 * @date 2025-01-16
 */
public interface IRequirementAnalysisAttachmentService {
    
    /**
     * 查询需求分析附件
     * 
     * @param id 需求分析附件主键
     * @return 需求分析附件
     */
    public RequirementAnalysisAttachment selectRequirementAnalysisAttachmentById(Long id);

    /**
     * 查询需求分析附件列表
     * 
     * @param analysisId 需求分析ID
     * @return 需求分析附件集合
     */
    public List<RequirementAnalysisAttachment> selectRequirementAnalysisAttachmentList(Long analysisId);

    /**
     * 新增需求分析附件
     * 
     * @param requirementAnalysisAttachment 需求分析附件
     * @return 结果
     */
    public int insertRequirementAnalysisAttachment(RequirementAnalysisAttachment requirementAnalysisAttachment);

    /**
     * 批量保存需求分析附件
     * 
     * @param analysisId 需求分析ID
     * @param attachments 附件列表
     * @return 结果
     */
    public int batchSaveAttachments(Long analysisId, List<RequirementAnalysisAttachment> attachments);

    /**
     * 修改需求分析附件
     * 
     * @param requirementAnalysisAttachment 需求分析附件
     * @return 结果
     */
    public int updateRequirementAnalysisAttachment(RequirementAnalysisAttachment requirementAnalysisAttachment);

    /**
     * 批量删除需求分析附件
     * 
     * @param ids 需要删除的需求分析附件主键集合
     * @return 结果
     */
    public int deleteRequirementAnalysisAttachmentByIds(Long[] ids);

    /**
     * 删除需求分析附件信息
     * 
     * @param id 需求分析附件主键
     * @return 结果
     */
    public int deleteRequirementAnalysisAttachmentById(Long id);

    /**
     * 根据需求分析ID删除所有附件
     * 
     * @param analysisId 需求分析ID
     * @return 结果
     */
    public int deleteAttachmentsByAnalysisId(Long analysisId);

    /**
     * 统计需求分析的附件数量
     * 
     * @param analysisId 需求分析ID
     * @return 附件数量
     */
    public int countAttachmentsByAnalysisId(Long analysisId);
} 