package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.FunctionLogicDiagram;

import java.util.List;
import java.util.Map;

/**
 * 功能逻辑图Service接口
 * 
 * @author ruoyi
 */
public interface IFunctionLogicDiagramService {
    
    /**
     * 查询功能逻辑图
     * 
     * @param id 功能逻辑图主键
     * @return 功能逻辑图
     */
    public FunctionLogicDiagram selectFunctionLogicDiagramById(Long id);

    /**
     * 根据条件查询功能逻辑图（带权限验证）
     * 
     * @param id 功能逻辑图主键
     * @param projectId 项目ID
     * @param functionListId 功能清单ID
     * @return 功能逻辑图
     */
    public FunctionLogicDiagram selectFunctionLogicDiagramByIdAndAuth(Long projectId, Long functionListId);

    /**
     * 查询功能逻辑图列表
     * 
     * @param functionLogicDiagram 功能逻辑图
     * @return 功能逻辑图集合
     */
    public List<FunctionLogicDiagram> selectFunctionLogicDiagramList(FunctionLogicDiagram functionLogicDiagram);

    /**
     * 根据参数查询功能逻辑图列表（支持关键字搜索和排序）
     * 
     * @param params 查询参数
     * @return 功能逻辑图集合
     */
    public List<FunctionLogicDiagram> selectFunctionLogicDiagramListWithParams(Map<String, Object> params);

    /**
     * 新增功能逻辑图
     * 
     * @param functionLogicDiagram 功能逻辑图
     * @return 结果
     */
    public int insertFunctionLogicDiagram(FunctionLogicDiagram functionLogicDiagram);

    /**
     * 修改功能逻辑图
     * 
     * @param functionLogicDiagram 功能逻辑图
     * @return 结果
     */
    public int updateFunctionLogicDiagram(FunctionLogicDiagram functionLogicDiagram);

    /**
     * 批量删除功能逻辑图
     * 
     * @param ids 需要删除的功能逻辑图主键集合
     * @return 结果
     */
    public int deleteFunctionLogicDiagramByIds(Long[] ids);

    /**
     * 删除功能逻辑图信息
     * 
     * @param id 功能逻辑图主键
     * @return 结果
     */
    public int deleteFunctionLogicDiagramById(Long id);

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
