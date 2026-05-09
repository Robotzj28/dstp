package com.ruoyi.dev.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.dev.mapper.AnalysisRequirementRelationMapper;
import com.ruoyi.dev.domain.AnalysisRequirementRelation;
import com.ruoyi.dev.domain.Requirement;
import com.ruoyi.dev.service.IAnalysisRequirementRelationService;
import com.ruoyi.dev.service.IRequirementService;

/**
 * 分析需求关联Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-01-19
 */
@Service
public class AnalysisRequirementRelationServiceImpl implements IAnalysisRequirementRelationService 
{
    @Autowired
    private AnalysisRequirementRelationMapper analysisRequirementRelationMapper;

    @Autowired
    private IRequirementService requirementService;

    /**
     * 查询分析需求关联
     * 
     * @param id 分析需求关联主键
     * @return 分析需求关联
     */
    @Override
    public AnalysisRequirementRelation selectAnalysisRequirementRelationById(Long id)
    {
        return analysisRequirementRelationMapper.selectAnalysisRequirementRelationById(id);
    }

    /**
     * 查询分析需求关联列表
     * 
     * @param analysisRequirementRelation 分析需求关联
     * @return 分析需求关联
     */
    @Override
    public List<AnalysisRequirementRelation> selectAnalysisRequirementRelationList(AnalysisRequirementRelation analysisRequirementRelation)
    {
        return analysisRequirementRelationMapper.selectAnalysisRequirementRelationList(analysisRequirementRelation);
    }

    /**
     * 根据分析ID查询关联的需求列表
     * 
     * @param analysisId 分析ID
     * @return 关联需求列表
     */
    @Override
    public List<AnalysisRequirementRelation> selectByAnalysisId(Long analysisId)
    {
        return analysisRequirementRelationMapper.selectByAnalysisId(analysisId);
    }

    /**
     * 根据需求ID查询关联的分析列表
     * 
     * @param requirementId 需求ID
     * @return 关联分析列表
     */
    @Override
    public List<AnalysisRequirementRelation> selectByRequirementId(Long requirementId)
    {
        return analysisRequirementRelationMapper.selectByRequirementId(requirementId);
    }

    /**
     * 新增分析需求关联
     * 
     * @param analysisRequirementRelation 分析需求关联
     * @return 结果
     */
    @Override
    public int insertAnalysisRequirementRelation(AnalysisRequirementRelation analysisRequirementRelation)
    {
        analysisRequirementRelation.setCreateTime(new Date());
        return analysisRequirementRelationMapper.insertAnalysisRequirementRelation(analysisRequirementRelation);
    }

    /**
     * 批量维护分析的关联需求
     * 
     * @param analysisId 分析ID
     * @param requirementIds 需求ID列表
     * @return 结果
     */
    @Override
    @Transactional
    public boolean maintainAnalysisRequirements(Long analysisId, Long[] requirementIds)
    {
        // 删除原有关联关系
        analysisRequirementRelationMapper.deleteByAnalysisId(analysisId);
        
        // 批量新增关联关系
        if (requirementIds != null && requirementIds.length > 0)
        {
            List<AnalysisRequirementRelation> relationList = new ArrayList<>();
            Date now = new Date();
            
            for (Long requirementId : requirementIds)
            {
                // 获取需求信息
                Requirement requirement = requirementService.detail(requirementId);
                if (requirement != null)
                {
                    AnalysisRequirementRelation relation = new AnalysisRequirementRelation();
                    relation.setAnalysisId(analysisId);
                    relation.setRequirementId(requirementId);
                    relation.setRequirementName(requirement.getTitle());
                    relation.setRelationType("primary");
                    relation.setCreateTime(now);
                    relationList.add(relation);
                }
            }
            
            if (!relationList.isEmpty())
            {
                return analysisRequirementRelationMapper.batchInsertAnalysisRequirementRelation(relationList) > 0;
            }
        }
        
        return true;
    }

    /**
     * 修改分析需求关联
     * 
     * @param analysisRequirementRelation 分析需求关联
     * @return 结果
     */
    @Override
    public int updateAnalysisRequirementRelation(AnalysisRequirementRelation analysisRequirementRelation)
    {
        return analysisRequirementRelationMapper.updateAnalysisRequirementRelation(analysisRequirementRelation);
    }

    /**
     * 批量删除分析需求关联
     * 
     * @param ids 需要删除的分析需求关联主键
     * @return 结果
     */
    @Override
    public int deleteAnalysisRequirementRelationByIds(Long[] ids)
    {
        return analysisRequirementRelationMapper.deleteAnalysisRequirementRelationByIds(ids);
    }

    /**
     * 删除分析需求关联信息
     * 
     * @param id 分析需求关联主键
     * @return 结果
     */
    @Override
    public int deleteAnalysisRequirementRelationById(Long id)
    {
        return analysisRequirementRelationMapper.deleteAnalysisRequirementRelationById(id);
    }

    /**
     * 根据分析ID删除关联关系
     * 
     * @param analysisId 分析ID
     * @return 结果
     */
    @Override
    public int deleteByAnalysisId(Long analysisId)
    {
        return analysisRequirementRelationMapper.deleteByAnalysisId(analysisId);
    }

    /**
     * 根据需求ID删除关联关系
     * 
     * @param requirementId 需求ID
     * @return 结果
     */
    @Override
    public int deleteByRequirementId(Long requirementId)
    {
        return analysisRequirementRelationMapper.deleteByRequirementId(requirementId);
    }

    /**
     * 根据需求ID更新需求名称
     * 
     * @param requirementId 需求ID
     * @param requirementName 需求名称
     * @return 结果
     */
    @Override
    public int updateRequirementNameByRequirementId(Long requirementId, String requirementName)
    {
        return analysisRequirementRelationMapper.updateRequirementNameByRequirementId(requirementId, requirementName);
    }

    /**
     * 批量保存分析需求关联关系（包含需求名称）
     * 
     * @param analysisId 分析ID
     * @param relations 关联关系列表
     * @param deleteExisting 是否先删除已有关联
     * @return 结果
     */
    @Override
    @Transactional
    public boolean batchSaveAnalysisRequirements(Long analysisId, List<AnalysisRequirementRelation> relations, boolean deleteExisting)
    {
        if (analysisId == null) {
            throw new IllegalArgumentException("analysisId cannot be null");
        }
        
        try {
            // 如果需要先删除已有的关联关系
            if (deleteExisting) {
                deleteByAnalysisId(analysisId);
            }
            
            // 如果有新的关联关系，则批量插入
            if (relations != null && !relations.isEmpty()) {
                Date now = new Date();
                for (AnalysisRequirementRelation relation : relations) {
                    relation.setAnalysisId(analysisId);
                    relation.setCreateTime(now);
                    if (relation.getRelationType() == null || relation.getRelationType().trim().isEmpty()) {
                        relation.setRelationType("primary");
                    }
                    insertAnalysisRequirementRelation(relation);
                }
            }
            
            return true;
        } catch (Exception e) {
            throw new RuntimeException("批量保存分析需求关联关系失败", e);
        }
    }
}
