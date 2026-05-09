package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.SysLogicDiagram;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 系统开发-逻辑图 Mapper
 */
public interface SysLogicDiagramMapper {

    /**
     * 查询列表
     */
    List<SysLogicDiagram> selectSysLogicDiagramList(SysLogicDiagram filter);

    /**
     * 根据参数查询列表（支持关键词等）
     */
    List<SysLogicDiagram> selectSysLogicDiagramListWithParams(Map<String, Object> params);

    /**
     * 详情（按主键与项目）
     */
    SysLogicDiagram selectByIdAndProject(@Param("id") Long id, @Param("projectId") Long projectId);

    /**
     * 新增
     */
    int insertSysLogicDiagram(SysLogicDiagram entity);

    /**
     * 更新（按主键）
     */
    int updateSysLogicDiagram(SysLogicDiagram entity);

    /**
     * 删除（物理删除，按主键与项目）
     */
    int deleteByIdAndProject(@Param("id") Long id, @Param("projectId") Long projectId);
}