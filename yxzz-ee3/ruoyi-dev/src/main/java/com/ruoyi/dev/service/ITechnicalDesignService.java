package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.TechnicalDesign;

import java.util.List;
import java.util.Map;

/**
 * 技术设计Service接口
 * 
 * @author ruoyi
 */
public interface ITechnicalDesignService {
    
    /**
     * 查询技术设计
     * 
     * @param id 技术设计主键
     * @return 技术设计
     */
    public TechnicalDesign selectTechnicalDesignById(Long id);

    /**
     * 根据条件查询技术设计（带权限验证）
     * 
     * @param projectId 项目ID
     * @param functionListId 功能清单ID
     * @param type
     * @return 技术设计
     */
    public TechnicalDesign selectTechnicalDesignByAuth(Long projectId, Long functionListId, Integer type);

    /**
     * 查询技术设计列表
     * 
     * @param technicalDesign 技术设计
     * @return 技术设计集合
     */
    public List<TechnicalDesign> selectTechnicalDesignList(TechnicalDesign technicalDesign);

    /**
     * 根据参数查询技术设计列表（支持关键字搜索和排序）
     * 
     * @param params 查询参数
     * @return 技术设计集合
     */
    public List<TechnicalDesign> selectTechnicalDesignListWithParams(Map<String, Object> params);

    /**
     * 新增技术设计
     * 
     * @param technicalDesign 技术设计
     * @return 结果
     */
    public int insertTechnicalDesign(TechnicalDesign technicalDesign);

    /**
     * 修改技术设计
     * 
     * @param technicalDesign 技术设计
     * @return 结果
     */
    public int updateTechnicalDesign(TechnicalDesign technicalDesign);

    /**
     * 批量删除技术设计
     * 
     * @param ids 需要删除的技术设计主键集合
     * @return 结果
     */
    public int deleteTechnicalDesignByIds(Long[] ids);

    /**
     * 删除技术设计信息
     * 
     * @param id 技术设计主键
     * @return 结果
     */
    public int deleteTechnicalDesignById(Long id);

    /**
     * 根据项目ID和功能清单ID删除技术设计
     * 
     * @param projectId 项目ID
     * @param functionListId 功能清单ID
     * @param type
     * @return 结果
     */
    public int deleteTechnicalDesignByProjectAndFunction(Long projectId, Long functionListId, Integer type);

    /**
     * 根据项目ID、功能清单ID和设计名称更新技术设计
     * 
     * @param projectId 项目ID
     * @param functionListId 功能清单ID
     * @param designName 当前设计名称
     * @param technicalDesign 更新的技术设计信息
     * @return 结果
     */
    public int updateTechnicalDesignByProjectAndFunction(TechnicalDesign technicalDesign);
}