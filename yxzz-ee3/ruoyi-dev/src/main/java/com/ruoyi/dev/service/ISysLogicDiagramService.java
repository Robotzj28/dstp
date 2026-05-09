package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.SysLogicDiagram;

import java.util.List;
import java.util.Map;

/**
 * 系统开发-逻辑图 Service 接口
 */
public interface ISysLogicDiagramService {

    List<SysLogicDiagram> selectSysLogicDiagramList(SysLogicDiagram filter);

    List<SysLogicDiagram> selectSysLogicDiagramListWithParams(Map<String, Object> params);

    SysLogicDiagram selectByIdAndProject(Long id, Long projectId);

    int insertSysLogicDiagram(SysLogicDiagram entity);

    int updateSysLogicDiagram(SysLogicDiagram entity);

    int deleteByIdAndProject(Long id, Long projectId);
}