package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.LogicDiagram;
import java.util.List;

/**
 * 业务逻辑图Mapper接口
 * 
 * @author ruoyi
 * @date 2025-01-16
 */
public interface LogicDiagramMapper {
    
    /**
     * 查询业务逻辑图
     * 
     * @param id 业务逻辑图主键
     * @return 业务逻辑图
     */
    LogicDiagram selectLogicDiagramById(String id);
    
    /**
     * 根据场景ID和项目ID查询业务逻辑图
     * 
     * @param scenarioId 场景ID
     * @param projectId 项目ID
     * @return 业务逻辑图
     */
    LogicDiagram selectByScenarioAndProject(Long scenarioId, Long projectId);
    
    /**
     * 查询业务逻辑图列表
     * 
     * @param logicDiagram 业务逻辑图
     * @return 业务逻辑图集合
     */
    List<LogicDiagram> selectLogicDiagramList(LogicDiagram logicDiagram);
    
    /**
     * 新增业务逻辑图
     * 
     * @param logicDiagram 业务逻辑图
     * @return 结果
     */
    int insertLogicDiagram(LogicDiagram logicDiagram);
    
    /**
     * 修改业务逻辑图
     * 
     * @param logicDiagram 业务逻辑图
     * @return 结果
     */
    int updateLogicDiagram(LogicDiagram logicDiagram);
    
    /**
     * 删除业务逻辑图
     * 
     * @param id 业务逻辑图主键
     * @return 结果
     */
    int deleteLogicDiagramById(String id);
    
    /**
     * 批量删除业务逻辑图
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteLogicDiagramByIds(String[] ids);
}
