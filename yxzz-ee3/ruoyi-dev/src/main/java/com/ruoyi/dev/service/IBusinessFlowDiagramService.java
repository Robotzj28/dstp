package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.BusinessFlowDiagram;

import java.util.List;
import java.util.Map;

/**
 * 业务流程图Service接口
 * 
 * @author ruoyi
 */
public interface IBusinessFlowDiagramService {
    
    /**
     * 查询业务流程图
     * 
     * @param id 业务流程图主键
     * @return 业务流程图
     */
    public BusinessFlowDiagram selectBusinessFlowDiagramById(Long id);

    /**
     * 根据条件查询业务流程图（带权限验证）
     * 
     * @param id 业务流程图主键
     * @param projectId 项目ID
     * @param functionListId 功能清单ID
     * @return 业务流程图
     */
    public BusinessFlowDiagram selectBusinessFlowDiagramByIdAndAuth(Long projectId, Long functionListId);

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
     * 批量删除业务流程图
     * 
     * @param ids 需要删除的业务流程图主键集合
     * @return 结果
     */
    public int deleteBusinessFlowDiagramByIds(Long[] ids);

    /**
     * 删除业务流程图信息
     * 
     * @param id 业务流程图主键
     * @return 结果
     */
    public int deleteBusinessFlowDiagramById(Long id);

    /**
     * 验证功能清单与项目的关联关系
     * 
     * @param projectId 项目ID
     * @param functionListId 功能清单ID
     * @return 是否关联
     */
    public boolean validateFunctionListProjectRelation(Long projectId, Long functionListId);

    /**
     * 验证用户对项目的访问权限（预留接口，具体实现根据权限系统调整）
     * 
     * @param projectId 项目ID
     * @param userId 用户ID
     * @return 是否有权限
     */
    public boolean validateProjectAccess(Long projectId, Long userId);

    /**
     * 验证用户对功能清单的访问权限（预留接口，具体实现根据权限系统调整）
     * 
     * @param functionListId 功能清单ID
     * @param userId 用户ID
     * @return 是否有权限
     */
    public boolean validateFunctionListAccess(Long functionListId, Long userId);
}
