package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.FunctionLogicDiagram;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 功能逻辑图Mapper接口
 * 
 * @author ruoyi
 */
public interface FunctionLogicDiagramMapper {
    
    /**
     * 查询功能逻辑图
     * 
     * @param id 功能逻辑图主键
     * @return 功能逻辑图
     */
    public FunctionLogicDiagram selectFunctionLogicDiagramById(Long id);

    /**
     * 根据条件查询功能逻辑图（用于权限验证）
     * 
     * @param id 功能逻辑图主键
     * @param projectId 项目ID
     * @param functionListId 功能清单ID
     * @return 功能逻辑图
     */
    public FunctionLogicDiagram selectFunctionLogicDiagramByIdAndAuth(
                                                                      @Param("projectId") Long projectId, 
                                                                      @Param("functionListId") Long functionListId);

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
     * 删除功能逻辑图
     * 
     * @param id 功能逻辑图主键
     * @return 结果
     */
    public int deleteFunctionLogicDiagramById(Long id);

    /**
     * 批量删除功能逻辑图
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteFunctionLogicDiagramByIds(Long[] ids);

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
