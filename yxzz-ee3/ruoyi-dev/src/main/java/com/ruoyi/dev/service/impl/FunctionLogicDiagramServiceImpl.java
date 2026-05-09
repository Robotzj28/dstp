package com.ruoyi.dev.service.impl;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.domain.FunctionLogicDiagram;
import com.ruoyi.dev.mapper.FunctionLogicDiagramMapper;
import com.ruoyi.dev.service.IFunctionLogicDiagramService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 功能逻辑图Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class FunctionLogicDiagramServiceImpl implements IFunctionLogicDiagramService {
    
    @Autowired
    private FunctionLogicDiagramMapper functionLogicDiagramMapper;

    /**
     * 查询功能逻辑图
     * 
     * @param id 功能逻辑图主键
     * @return 功能逻辑图
     */
    @Override
    public FunctionLogicDiagram selectFunctionLogicDiagramById(Long id) {
        return functionLogicDiagramMapper.selectFunctionLogicDiagramById(id);
    }

    /**
     * 根据条件查询功能逻辑图（带权限验证）
     * 
     * @param projectId 项目ID
     * @param functionListId 功能清单ID
     * @return 功能逻辑图
     */
    @Override
    public FunctionLogicDiagram selectFunctionLogicDiagramByIdAndAuth(Long projectId, Long functionListId) {
        // 验证功能清单与项目的关联关系
        if (functionListId == null) {
            throw new RuntimeException("功能清单id不能为空");
        }
        
        return functionLogicDiagramMapper.selectFunctionLogicDiagramByIdAndAuth(projectId, functionListId);
    }

    /**
     * 查询功能逻辑图列表
     * 
     * @param functionLogicDiagram 功能逻辑图
     * @return 功能逻辑图
     */
    @Override
    public List<FunctionLogicDiagram> selectFunctionLogicDiagramList(FunctionLogicDiagram functionLogicDiagram) {
        List<FunctionLogicDiagram> result = functionLogicDiagramMapper.selectFunctionLogicDiagramList(functionLogicDiagram);
        // 确保永远不返回null，避免空指针异常
        return result != null ? result : new ArrayList<>();
    }

    /**
     * 根据参数查询功能逻辑图列表（支持关键字搜索和排序）
     * 
     * @param params 查询参数
     * @return 功能逻辑图集合
     */
    @Override
    public List<FunctionLogicDiagram> selectFunctionLogicDiagramListWithParams(Map<String, Object> params) {
        // 验证必要参数
        Long projectId = (Long) params.get("projectId");
        Long functionListId = (Long) params.get("functionListId");
        
        if (projectId == null) {
            throw new RuntimeException("项目ID不能为空");
        }
        
        // 验证功能清单与项目的关联关系
        if (functionListId == null) {
            throw new RuntimeException("功能清单id不能为空");
        }
        
        List<FunctionLogicDiagram> result = functionLogicDiagramMapper.selectFunctionLogicDiagramListWithParams(params);
        // 确保永远不返回null，避免空指针异常
        return result != null ? result : new ArrayList<>();
    }

    /**
     * 新增功能逻辑图
     * 
     * @param functionLogicDiagram 功能逻辑图
     * @return 结果
     */
    @Override
    public int insertFunctionLogicDiagram(FunctionLogicDiagram functionLogicDiagram) {
        // 参数验证
        if (functionLogicDiagram.getProjectId() == null) {
            throw new RuntimeException("项目ID不能为空");
        }
        
        if (functionLogicDiagram.getFunctionListId() == null) {
            throw new RuntimeException("功能清单ID不能为空");
        }
        // 设置创建信息
        functionLogicDiagram.setCreateBy(SecurityUtils.getNickName());
        functionLogicDiagram.setCreateTime(DateUtils.getNowDate());
        functionLogicDiagram.setUpdateBy(SecurityUtils.getNickName());
        functionLogicDiagram.setUpdateTime(DateUtils.getNowDate());
        functionLogicDiagram.setDelFlag("0");
        
        return functionLogicDiagramMapper.insertFunctionLogicDiagram(functionLogicDiagram);
    }

    /**
     * 修改功能逻辑图
     * 
     * @param functionLogicDiagram 功能逻辑图
     * @return 结果
     */
    @Override
    public int updateFunctionLogicDiagram(FunctionLogicDiagram functionLogicDiagram) {
        // 参数验证
        if (functionLogicDiagram.getId() == null) {
            throw new RuntimeException("图ID不能为空");
        }
        
        if (functionLogicDiagram.getProjectId() == null) {
            throw new RuntimeException("项目ID不能为空");
        }
        
        if (functionLogicDiagram.getFunctionListId() == null) {
            throw new RuntimeException("功能清单ID不能为空");
        }

        // 验证图是否存在并属于指定项目和功能清单
        FunctionLogicDiagram existing = selectFunctionLogicDiagramByIdAndAuth(
            functionLogicDiagram.getProjectId(),
            functionLogicDiagram.getFunctionListId()
        );
        if (existing == null) {
            throw new RuntimeException("图形不存在或无权限访问");
        }
        
        // 设置更新信息
        functionLogicDiagram.setUpdateBy(SecurityUtils.getNickName());
        functionLogicDiagram.setUpdateTime(DateUtils.getNowDate());
        
        return functionLogicDiagramMapper.updateFunctionLogicDiagram(functionLogicDiagram);
    }

    /**
     * 批量删除功能逻辑图
     * 
     * @param ids 需要删除的功能逻辑图主键
     * @return 结果
     */
    @Override
    public int deleteFunctionLogicDiagramByIds(Long[] ids) {
        return functionLogicDiagramMapper.deleteFunctionLogicDiagramByIds(ids);
    }

    /**
     * 删除功能逻辑图信息
     * 
     * @param id 功能逻辑图主键
     * @return 结果
     */
    @Override
    public int deleteFunctionLogicDiagramById(Long id) {
        return functionLogicDiagramMapper.deleteFunctionLogicDiagramById(id);
    }

    /**
     * 验证功能清单与项目的关联关系
     * 
     * @param projectId 项目ID
     * @param functionListId 功能清单ID
     * @return 是否关联
     */
    @Override
    public boolean validateFunctionListProjectRelation(Long projectId, Long functionListId) {
        if (projectId == null || functionListId == null) {
            return false;
        }
        int count = functionLogicDiagramMapper.validateFunctionListProjectRelation(projectId, functionListId);
        return count > 0;
    }

    /**
     * 验证用户对项目的访问权限（预留接口，具体实现根据权限系统调整）
     * 
     * @param projectId 项目ID
     * @param userId 用户ID
     * @return 是否有权限
     */
    @Override
    public boolean validateProjectAccess(Long projectId, Long userId) {
        // TODO: 根据具体的权限系统实现项目访问权限验证
        // 这里可以调用项目权限服务进行验证
        return true; // 临时返回true，实际应该根据权限系统实现
    }

    /**
     * 验证用户对功能清单的访问权限（预留接口，具体实现根据权限系统调整）
     * 
     * @param functionListId 功能清单ID
     * @param userId 用户ID
     * @return 是否有权限
     */
    @Override
    public boolean validateFunctionListAccess(Long functionListId, Long userId) {
        // TODO: 根据具体的权限系统实现功能清单访问权限验证
        // 这里可以调用功能清单权限服务进行验证
        return true; // 临时返回true，实际应该根据权限系统实现
    }
}
