package com.ruoyi.dev.service.impl;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.domain.SysLogicDiagram;
import com.ruoyi.dev.mapper.SysLogicDiagramMapper;
import com.ruoyi.dev.service.ISysLogicDiagramService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class SysLogicDiagramServiceImpl implements ISysLogicDiagramService {

    @Autowired
    private SysLogicDiagramMapper mapper;

    @Override
    public List<SysLogicDiagram> selectSysLogicDiagramList(SysLogicDiagram filter) {
        return mapper.selectSysLogicDiagramList(filter);
    }

    @Override
    public List<SysLogicDiagram> selectSysLogicDiagramListWithParams(Map<String, Object> params) {
        return mapper.selectSysLogicDiagramListWithParams(params);
    }

    @Override
    public SysLogicDiagram selectByIdAndProject(Long id, Long projectId) {
        return mapper.selectByIdAndProject(id, projectId);
    }

    @Override
    public int insertSysLogicDiagram(SysLogicDiagram entity) {
        entity.setCreateTime(DateUtils.getNowDate());
        entity.setCreateBy(SecurityUtils.getNickName());
        return mapper.insertSysLogicDiagram(entity);
    }

    @Override
    public int updateSysLogicDiagram(SysLogicDiagram entity) {
        entity.setUpdateTime(DateUtils.getNowDate());
        return mapper.updateSysLogicDiagram(entity);
    }

    @Override
    public int deleteByIdAndProject(Long id, Long projectId) {
        return mapper.deleteByIdAndProject(id, projectId);
    }
}