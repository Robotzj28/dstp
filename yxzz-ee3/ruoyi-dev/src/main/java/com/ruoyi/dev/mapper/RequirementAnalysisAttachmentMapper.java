package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.RequirementAnalysisAttachment;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 需求分析附件Mapper接口
 * 
 * @author ruoyi
 * @date 2025-01-16
 */
public interface RequirementAnalysisAttachmentMapper {
    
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
    public List<RequirementAnalysisAttachment> selectRequirementAnalysisAttachmentList(@Param("analysisId") Long analysisId);

    /**
     * 新增需求分析附件
     * 
     * @param requirementAnalysisAttachment 需求分析附件
     * @return 结果
     */
    public int insertRequirementAnalysisAttachment(RequirementAnalysisAttachment requirementAnalysisAttachment);

    /**
     * 批量新增需求分析附件
     * 
     * @param attachments 需求分析附件列表
     * @return 结果
     */
    public int batchInsertRequirementAnalysisAttachments(@Param("attachments") List<RequirementAnalysisAttachment> attachments);

    /**
     * 修改需求分析附件
     * 
     * @param requirementAnalysisAttachment 需求分析附件
     * @return 结果
     */
    public int updateRequirementAnalysisAttachment(RequirementAnalysisAttachment requirementAnalysisAttachment);

    /**
     * 删除需求分析附件
     * 
     * @param id 需求分析附件主键
     * @return 结果
     */
    public int deleteRequirementAnalysisAttachmentById(Long id);

    /**
     * 批量删除需求分析附件
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteRequirementAnalysisAttachmentByIds(Long[] ids);

    /**
     * 根据需求分析ID删除所有附件
     * 
     * @param analysisId 需求分析ID
     * @return 结果
     */
    public int deleteAttachmentsByAnalysisId(@Param("analysisId") Long analysisId);

    /**
     * 统计需求分析的附件数量
     * 
     * @param analysisId 需求分析ID
     * @return 附件数量
     */
    public int countAttachmentsByAnalysisId(@Param("analysisId") Long analysisId);
} 