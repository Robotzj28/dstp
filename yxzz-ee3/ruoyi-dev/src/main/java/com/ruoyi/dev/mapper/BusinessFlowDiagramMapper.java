package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.BusinessFlowDiagram;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 业务流程图Mapper接口
 * 
 * @author ruoyi
 */
public interface BusinessFlowDiagramMapper {
    
    /**
     * 查询业务流程图
     * 
     * @param id 业务流程图主键
     * @return 业务流程图
     */
    public BusinessFlowDiagram selectBusinessFlowDiagramById(Long id);

    /**
     * 根据条件查询业务流程图（用于权限验证）
     * 
     * @param id 业务流程图主键
     * @param projectId 项目ID
     * @param functionListId 功能清单ID
     * @return 业务流程图
     */
    public BusinessFlowDiagram selectBusinessFlowDiagramByIdAndAuth(
                                                                    @Param("projectId") Long projectId, 
                                                                    @Param("functionListId") Long functionListId);

    /**
     * 查询业务流程图列表
     * 
     * @param businessFlowDiagram 业务流程图
     * @return 业务流程图集合
     */
    public List<BusinessFlowDiagram> selectBusinessFlowDiagramList(BusinessFlowDiagram businessFlowDiagram);

    /**
     * 根据参数查询业务流程图列表（支持关键字搜索、分类筛选和排序）
     * 
     * @param params 查询参数
     * @return 业务流程图集合
     */
    public List<BusinessFlowDiagram> selectBusinessFlowDiagramListWithParams(Map<String, Object> params);

    /**
     * 新增业务流程图
     * 
     * @param businessFlowDiagram 业务流程图
     * @return 结果
     */
    public int insertBusinessFlowDiagram(BusinessFlowDiagram businessFlowDiagram);

    /**
     * 修改业务流程图
     * 
     * @param businessFlowDiagram 业务流程图
     * @return 结果
     */
    public int updateBusinessFlowDiagram(BusinessFlowDiagram businessFlowDiagram);

    /**
     * 删除业务流程图
     * 
     * @param id 业务流程图主键
     * @return 结果
     */
    public int deleteBusinessFlowDiagramById(Long id);

    /**
     * 批量删除业务流程图
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBusinessFlowDiagramByIds(Long[] ids);

    /**
     * 验证功能清单与项目的关联关系
     * 
     * @param projectId 项目ID
     * @param functionListId 功能清单ID
     * @return 关联数量
     */
    public int validateFunctionListProjectRelation(@Param("projectId") Long projectId, 
                                                  @Param("functionListId") Long functionListId);
}
