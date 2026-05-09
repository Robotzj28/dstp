package com.ruoyi.dev.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.dev.domain.AnalysisRequirementRelation;

/**
 * 分析需求关联Mapper接口
 * 
 * @author ruoyi
 * @date 2025-01-19
 */
public interface AnalysisRequirementRelationMapper 
{
    /**
     * 查询分析需求关联
     * 
     * @param id 分析需求关联主键
     * @return 分析需求关联
     */
    public AnalysisRequirementRelation selectAnalysisRequirementRelationById(Long id);

    /**
     * 查询分析需求关联列表
     * 
     * @param analysisRequirementRelation 分析需求关联
     * @return 分析需求关联集合
     */
    public List<AnalysisRequirementRelation> selectAnalysisRequirementRelationList(AnalysisRequirementRelation analysisRequirementRelation);

    /**
     * 根据分析ID查询关联的需求列表
     * 
     * @param analysisId 分析ID
     * @return 关联需求列表
     */
    public List<AnalysisRequirementRelation> selectByAnalysisId(Long analysisId);

    /**
     * 根据需求ID查询关联的分析列表
     * 
     * @param requirementId 需求ID
     * @return 关联分析列表
     */
    public List<AnalysisRequirementRelation> selectByRequirementId(Long requirementId);

    /**
     * 新增分析需求关联
     * 
     * @param analysisRequirementRelation 分析需求关联
     * @return 结果
     */
    public int insertAnalysisRequirementRelation(AnalysisRequirementRelation analysisRequirementRelation);

    /**
     * 批量新增分析需求关联
     * 
     * @param relationList 关联列表
     * @return 结果
     */
    public int batchInsertAnalysisRequirementRelation(List<AnalysisRequirementRelation> relationList);

    /**
     * 修改分析需求关联
     * 
     * @param analysisRequirementRelation 分析需求关联
     * @return 结果
     */
    public int updateAnalysisRequirementRelation(AnalysisRequirementRelation analysisRequirementRelation);

    /**
     * 删除分析需求关联
     * 
     * @param id 分析需求关联主键
     * @return 结果
     */
    public int deleteAnalysisRequirementRelationById(Long id);

    /**
     * 批量删除分析需求关联
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAnalysisRequirementRelationByIds(Long[] ids);

    /**
     * 根据分析ID删除关联关系
     * 
     * @param analysisId 分析ID
     * @return 结果
     */
    public int deleteByAnalysisId(Long analysisId);

    /**
     * 根据需求ID删除关联关系
     * 
     * @param requirementId 需求ID
     * @return 结果
     */
    public int deleteByRequirementId(Long requirementId);

    /**
     * 根据需求ID更新需求名称
     * 
     * @param requirementId 需求ID
     * @param requirementName 需求名称
     * @return 结果
     */
    public int updateRequirementNameByRequirementId(@Param("requirementId") Long requirementId, @Param("requirementName") String requirementName);
}
