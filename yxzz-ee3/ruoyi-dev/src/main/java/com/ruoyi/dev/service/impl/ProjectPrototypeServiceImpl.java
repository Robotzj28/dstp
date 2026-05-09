package com.ruoyi.dev.service.impl;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.domain.ProjectPrototype;
import com.ruoyi.dev.mapper.ProjectPrototypeMapper;
import com.ruoyi.dev.service.IProjectPrototypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 原型预览Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class ProjectPrototypeServiceImpl implements IProjectPrototypeService {
    
    @Autowired
    private ProjectPrototypeMapper projectPrototypeMapper;

    /**
     * 查询原型预览
     * 
     * @param id 原型预览主键
     * @return 原型预览
     */
    @Override
    public ProjectPrototype selectProjectPrototypeById(Long id) {
        return projectPrototypeMapper.selectProjectPrototypeById(id);
    }

    /**
     * 根据条件查询原型预览（带权限验证）
     * 
     * @param projectId 项目ID
     * @param functionListId 功能清单ID
     * @return 原型预览
     */
    @Override
    public ProjectPrototype selectProjectPrototypeByAuth(Long projectId, Long functionListId) {
        // 验证必要参数
        if (projectId == null) {
            throw new RuntimeException("项目ID不能为空");
        }

        if (functionListId == null) {
            throw new RuntimeException("功能清单ID不能为空");
        }
        return projectPrototypeMapper.selectProjectPrototypeByAuth(projectId, functionListId);
    }

    /**
     * 查询原型预览列表
     * 
     * @param projectPrototype 原型预览
     * @return 原型预览
     */
    @Override
    public List<ProjectPrototype> selectProjectPrototypeList(ProjectPrototype projectPrototype) {
        return projectPrototypeMapper.selectProjectPrototypeList(projectPrototype);
    }

    /**
     * 根据参数查询原型预览列表（支持关键字搜索和排序）
     * 
     * @param params 查询参数
     * @return 原型预览集合
     */
    @Override
    public List<ProjectPrototype> selectProjectPrototypeListWithParams(Map<String, Object> params) {
        // 验证必要参数
        Long projectId = (Long) params.get("projectId");
        if (projectId == null) {
            throw new RuntimeException("项目ID不能为空");
        }
        return projectPrototypeMapper.selectProjectPrototypeListWithParams(params);
    }

    /**
     * 新增原型预览
     * 
     * @param projectPrototype 原型预览
     * @return 结果
     */
    @Override
    public int insertProjectPrototype(ProjectPrototype projectPrototype) {
        // 参数验证
        if (projectPrototype.getProjectId() == null) {
            throw new RuntimeException("项目ID不能为空");
        }
        // 设置创建信息
        projectPrototype.setCreateBy(SecurityUtils.getNickName());
        projectPrototype.setCreateTime(DateUtils.getNowDate());
        projectPrototype.setUpdateBy(SecurityUtils.getNickName());
        projectPrototype.setUpdateTime(DateUtils.getNowDate());
        projectPrototype.setDelFlag("0");
        
        return projectPrototypeMapper.insertProjectPrototype(projectPrototype);
    }

    /**
     * 修改原型预览
     * 
     * @param projectPrototype 原型预览
     * @return 结果
     */
    @Override
    public int updateProjectPrototype(ProjectPrototype projectPrototype) {
        // 参数验证
        if (projectPrototype.getProjectId() == null) {
            throw new RuntimeException("项目ID不能为空");
        }
        // 设置更新信息
        projectPrototype.setUpdateBy(SecurityUtils.getNickName());
        projectPrototype.setUpdateTime(DateUtils.getNowDate());
        
        return projectPrototypeMapper.updateProjectPrototype(projectPrototype);
    }

    /**
     * 批量删除原型预览
     * 
     * @param ids 需要删除的原型预览主键
     * @return 结果
     */
    @Override
    public int deleteProjectPrototypeByIds(Long[] ids) {
        return projectPrototypeMapper.deleteProjectPrototypeByIds(ids);
    }

    /**
     * 删除原型预览信息
     * 
     * @param id 原型预览主键
     * @return 结果
     */
    @Override
    public int deleteProjectPrototypeById(Long id) {
        return projectPrototypeMapper.deleteProjectPrototypeById(id);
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
        int count = projectPrototypeMapper.validateFunctionListProjectRelation(projectId, functionListId);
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
