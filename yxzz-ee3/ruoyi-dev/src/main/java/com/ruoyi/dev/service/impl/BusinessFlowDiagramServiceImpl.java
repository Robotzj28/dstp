package com.ruoyi.dev.service.impl;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.domain.BusinessFlowDiagram;
import com.ruoyi.dev.mapper.BusinessFlowDiagramMapper;
import com.ruoyi.dev.service.IBusinessFlowDiagramService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 业务流程图Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class BusinessFlowDiagramServiceImpl implements IBusinessFlowDiagramService {
    
    @Autowired
    private BusinessFlowDiagramMapper businessFlowDiagramMapper;

    /**
     * 查询业务流程图
     * 
     * @param id 业务流程图主键
     * @return 业务流程图
     */
    @Override
    public BusinessFlowDiagram selectBusinessFlowDiagramById(Long id) {
        return businessFlowDiagramMapper.selectBusinessFlowDiagramById(id);
    }

    /**
     * 根据条件查询业务流程图（带权限验证）
     * 
     * @param id 业务流程图主键
     * @param projectId 项目ID
     * @param functionListId 功能清单ID
     * @return 业务流程图
     */
    @Override
    public BusinessFlowDiagram selectBusinessFlowDiagramByIdAndAuth(Long projectId, Long functionListId) {
        return businessFlowDiagramMapper.selectBusinessFlowDiagramByIdAndAuth(projectId, functionListId);
    }

    /**
     * 查询业务流程图列表
     * 
     * @param businessFlowDiagram 业务流程图
     * @return 业务流程图
     */
    @Override
    public List<BusinessFlowDiagram> selectBusinessFlowDiagramList(BusinessFlowDiagram businessFlowDiagram) {
        return businessFlowDiagramMapper.selectBusinessFlowDiagramList(businessFlowDiagram);
    }

    /**
     * 根据参数查询业务流程图列表（支持关键字搜索、分类筛选和排序）
     * 
     * @param params 查询参数
     * @return 业务流程图集合
     */
    @Override
    public List<BusinessFlowDiagram> selectBusinessFlowDiagramListWithParams(Map<String, Object> params) {
        // 验证必要参数
        Long projectId = (Long) params.get("projectId");
        Long functionListId = (Long) params.get("functionListId");
        
        if (projectId == null) {
            throw new RuntimeException("项目ID不能为空");
        }

        return businessFlowDiagramMapper.selectBusinessFlowDiagramListWithParams(params);
    }

    /**
     * 新增业务流程图
     * 
     * @param businessFlowDiagram 业务流程图
     * @return 结果
     */
    @Override
    public int insertBusinessFlowDiagram(BusinessFlowDiagram businessFlowDiagram) {
        // 参数验证
        if (businessFlowDiagram.getProjectId() == null) {
            throw new RuntimeException("项目ID不能为空");
        }

        // 设置创建信息
        businessFlowDiagram.setCreateBy(SecurityUtils.getNickName());
        businessFlowDiagram.setCreateTime(DateUtils.getNowDate());
        businessFlowDiagram.setUpdateBy(SecurityUtils.getNickName());
        businessFlowDiagram.setUpdateTime(DateUtils.getNowDate());
        businessFlowDiagram.setDelFlag("0");
        
        return businessFlowDiagramMapper.insertBusinessFlowDiagram(businessFlowDiagram);
    }

    /**
     * 修改业务流程图
     * 
     * @param businessFlowDiagram 业务流程图
     * @return 结果
     */
    @Override
    public int updateBusinessFlowDiagram(BusinessFlowDiagram businessFlowDiagram) {
        // 参数验证
        if (businessFlowDiagram.getId() == null) {
            throw new RuntimeException("流程图ID不能为空");
        }
        
        if (businessFlowDiagram.getProjectId() == null) {
            throw new RuntimeException("项目ID不能为空");
        }
        
        // 验证流程图是否存在并属于指定项目
        BusinessFlowDiagram existing = selectBusinessFlowDiagramByIdAndAuth(
            businessFlowDiagram.getProjectId(),
            businessFlowDiagram.getFunctionListId()
        );
        if (existing == null) {
            throw new RuntimeException("流程图不存在或无权限访问");
        }
        
        // 设置更新信息
        businessFlowDiagram.setUpdateBy(SecurityUtils.getNickName());
        businessFlowDiagram.setUpdateTime(DateUtils.getNowDate());
        
        return businessFlowDiagramMapper.updateBusinessFlowDiagram(businessFlowDiagram);
    }

    /**
     * 批量删除业务流程图
     * 
     * @param ids 需要删除的业务流程图主键
     * @return 结果
     */
    @Override
    public int deleteBusinessFlowDiagramByIds(Long[] ids) {
        return businessFlowDiagramMapper.deleteBusinessFlowDiagramByIds(ids);
    }

    /**
     * 删除业务流程图信息
     * 
     * @param id 业务流程图主键
     * @return 结果
     */
    @Override
    public int deleteBusinessFlowDiagramById(Long id) {
        return businessFlowDiagramMapper.deleteBusinessFlowDiagramById(id);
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
        int count = businessFlowDiagramMapper.validateFunctionListProjectRelation(projectId, functionListId);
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
