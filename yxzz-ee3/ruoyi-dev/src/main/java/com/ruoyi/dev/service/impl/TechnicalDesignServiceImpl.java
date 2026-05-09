package com.ruoyi.dev.service.impl;

import com.ruoyi.dev.domain.TechnicalDesign;
import com.ruoyi.dev.mapper.TechnicalDesignMapper;
import com.ruoyi.dev.service.ITechnicalDesignService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 技术设计Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class TechnicalDesignServiceImpl implements ITechnicalDesignService {
    
    @Autowired
    private TechnicalDesignMapper technicalDesignMapper;

    /**
     * 查询技术设计
     * 
     * @param id 技术设计主键
     * @return 技术设计
     */
    @Override
    public TechnicalDesign selectTechnicalDesignById(Long id) {
        return technicalDesignMapper.selectTechnicalDesignById(id);
    }

    /**
     * 根据条件查询技术设计（带权限验证）
     * 
     * @param projectId 项目ID
     * @param functionListId 功能清单ID
     * @param type
     * @return 技术设计
     */
    @Override
    public TechnicalDesign selectTechnicalDesignByAuth(Long projectId, Long functionListId, Integer type) {
        // 验证必要参数
        if (projectId == null) {
            throw new RuntimeException("项目ID不能为空");
        }
        if (functionListId == null) {
            throw new RuntimeException("功能清单ID不能为空");
        }
        return technicalDesignMapper.selectTechnicalDesignByAuth(projectId, functionListId, type);
    }

    /**
     * 查询技术设计列表
     * 
     * @param technicalDesign 技术设计
     * @return 技术设计
     */
    @Override
    public List<TechnicalDesign> selectTechnicalDesignList(TechnicalDesign technicalDesign) {
        return technicalDesignMapper.selectTechnicalDesignList(technicalDesign);
    }

    /**
     * 根据参数查询技术设计列表（支持关键字搜索和排序）
     * 
     * @param params 查询参数
     * @return 技术设计集合
     */
    @Override
    public List<TechnicalDesign> selectTechnicalDesignListWithParams(Map<String, Object> params) {
        // 验证必要参数
        Long projectId = (Long) params.get("projectId");
        if (projectId == null) {
            throw new RuntimeException("项目ID不能为空");
        }

        return technicalDesignMapper.selectTechnicalDesignListWithParams(params);
    }

    /**
     * 新增技术设计
     * 
     * @param technicalDesign 技术设计
     * @return 结果
     */
    @Override
    public int insertTechnicalDesign(TechnicalDesign technicalDesign) {
        // 验证必要参数
        if (technicalDesign.getProjectId() == null) {
            throw new RuntimeException("项目ID不能为空");
        }
        if (technicalDesign.getFunctionListId() == null) {
            throw new RuntimeException("功能清单ID不能为空");
        }
        return technicalDesignMapper.insertTechnicalDesign(technicalDesign);
    }

    /**
     * 修改技术设计
     * 
     * @param technicalDesign 技术设计
     * @return 结果
     */
    @Override
    public int updateTechnicalDesign(TechnicalDesign technicalDesign) {
        return technicalDesignMapper.updateTechnicalDesign(technicalDesign);
    }

    /**
     * 批量删除技术设计
     * 
     * @param ids 需要删除的技术设计主键
     * @return 结果
     */
    @Override
    public int deleteTechnicalDesignByIds(Long[] ids) {
        return technicalDesignMapper.deleteTechnicalDesignByIds(ids);
    }

    /**
     * 删除技术设计信息
     * 
     * @param id 技术设计主键
     * @return 结果
     */
    @Override
    public int deleteTechnicalDesignById(Long id) {
        return technicalDesignMapper.deleteTechnicalDesignById(id);
    }

    /**
     * 根据项目ID和功能清单ID删除技术设计
     * 
     * @param projectId 项目ID
     * @param functionListId 功能清单ID
     * @param type
     * @return 结果
     */
    @Override
    public int deleteTechnicalDesignByProjectAndFunction(Long projectId, Long functionListId, Integer type) {
        // 验证必要参数
        if (projectId == null) {
            throw new RuntimeException("项目ID不能为空");
        }
        if (functionListId == null) {
            throw new RuntimeException("功能清单ID不能为空");
        }
        
        // 查询要删除的技术设计
        TechnicalDesign technicalDesign = technicalDesignMapper.selectTechnicalDesignByAuth(projectId, functionListId, type);
        if (technicalDesign == null) {
            throw new RuntimeException("技术设计不存在");
        }
        
        // 逻辑删除
        technicalDesign.setDelFlag("2");
        return technicalDesignMapper.updateTechnicalDesign(technicalDesign);
    }

    /**
     * 根据项目ID、功能清单ID和设计名称更新技术设计
     * @param technicalDesign 更新的技术设计信息
     * @return 结果
     */
    @Override
    public int updateTechnicalDesignByProjectAndFunction( TechnicalDesign technicalDesign) {
        Long projectId = technicalDesign.getProjectId();
        Long functionListId = technicalDesign.getFunctionListId();
        Integer type = technicalDesign.getType();

        // 验证必要参数
        if (projectId == null) {
            throw new RuntimeException("项目ID不能为空");
        }
        if (functionListId == null) {
            throw new RuntimeException("功能清单ID不能为空");
        }
        // 查询要更新的技术设计
        TechnicalDesign existingDesign = technicalDesignMapper.selectTechnicalDesignByAuth(
            projectId, functionListId, type);
        if (existingDesign == null) {
            throw new RuntimeException("技术设计不存在");
        }
        // 设置ID和基础信息
        technicalDesign.setId(existingDesign.getId());
        return technicalDesignMapper.updateTechnicalDesign(technicalDesign);
    }
}