package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.TechnicalDesign;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 技术设计Mapper接口
 * 
 * @author ruoyi
 */
public interface TechnicalDesignMapper {
    
    /**
     * 查询技术设计
     * 
     * @param id 技术设计主键
     * @return 技术设计
     */
    public TechnicalDesign selectTechnicalDesignById(Long id);

    /**
     * 根据条件查询技术设计（用于权限验证）
     * 
     * @param projectId 项目ID
     * @param functionListId 功能清单ID
     * @param type
     * @return 技术设计
     */
    public TechnicalDesign selectTechnicalDesignByAuth(@Param("projectId") Long projectId,
                                                       @Param("functionListId") Long functionListId, @Param("type") Integer type);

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
     * 删除技术设计
     * 
     * @param id 技术设计主键
     * @return 结果
     */
    public int deleteTechnicalDesignById(Long id);

    /**
     * 批量删除技术设计
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTechnicalDesignByIds(Long[] ids);

    /**
     * 验证功能清单与项目的关联关系
     * 
     * @param projectId 项目ID
     * @param functionListId 功能清单ID
     * @return 关联数量
     */
    public int validateFunctionListProjectRelation(@Param("projectId") Long projectId, 
                                                   @Param("functionListId") Long functionListId);

    /**
     * 根据项目ID和功能清单ID删除技术设计
     * 
     * @param projectId 项目ID
     * @param functionListId 功能清单ID
     * @param updateBy 更新人
     * @param updateTime 更新时间
     * @return 结果
     */
    public int deleteTechnicalDesignByProjectAndFunction(@Param("projectId") Long projectId, 
                                                        @Param("functionListId") Long functionListId,
                                                        @Param("updateBy") String updateBy,
                                                        @Param("updateTime") java.util.Date updateTime);

    /**
     * 根据项目ID、功能清单ID和设计名称更新技术设计
     * 
     * @param params 更新参数
     * @return 结果
     */
    public int updateTechnicalDesignByProjectAndFunction(Map<String, Object> params);

}