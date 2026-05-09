package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.RequirementAttachment;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 需求附件Mapper接口
 * 
 * @author ruoyi
 * @date 2025-01-16
 */
public interface RequirementAttachmentMapper {
    
    /**
     * 查询需求附件
     * 
     * @param id 需求附件主键
     * @return 需求附件
     */
    public RequirementAttachment selectRequirementAttachmentById(Long id);

    /**
     * 查询需求附件列表
     * 
     * @param requirementId 需求ID
     * @return 需求附件集合
     */
    public List<RequirementAttachment> selectRequirementAttachmentList(@Param("requirementId") Long requirementId);

    /**
     * 新增需求附件
     * 
     * @param requirementAttachment 需求附件
     * @return 结果
     */
    public int insertRequirementAttachment(RequirementAttachment requirementAttachment);

    /**
     * 批量新增需求附件
     * 
     * @param attachments 需求附件列表
     * @return 结果
     */
    public int batchInsertRequirementAttachments(@Param("attachments") List<RequirementAttachment> attachments);

    /**
     * 修改需求附件
     * 
     * @param requirementAttachment 需求附件
     * @return 结果
     */
    public int updateRequirementAttachment(RequirementAttachment requirementAttachment);

    /**
     * 删除需求附件
     * 
     * @param id 需求附件主键
     * @return 结果
     */
    public int deleteRequirementAttachmentById(Long id);

    /**
     * 批量删除需求附件
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteRequirementAttachmentByIds(Long[] ids);

    /**
     * 根据需求ID删除所有附件
     * 
     * @param requirementId 需求ID
     * @return 结果
     */
    public int deleteAttachmentsByRequirementId(@Param("requirementId") Long requirementId);

    /**
     * 统计需求的附件数量
     * 
     * @param requirementId 需求ID
     * @return 附件数量
     */
    public int countAttachmentsByRequirementId(@Param("requirementId") Long requirementId);
} 