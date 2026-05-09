package com.ruoyi.dev.service.impl;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.domain.RequirementDocument;
import com.ruoyi.dev.mapper.RequirementDocumentMapper;
import com.ruoyi.dev.service.IRequirementDocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 需求文档Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class RequirementDocumentServiceImpl implements IRequirementDocumentService {
    
    @Autowired
    private RequirementDocumentMapper requirementDocumentMapper;

    /**
     * 查询需求文档
     * 
     * @param id 需求文档主键
     * @return 需求文档
     */
    @Override
    public RequirementDocument selectRequirementDocumentById(Long id) {
        return requirementDocumentMapper.selectRequirementDocumentById(id);
    }

    /**
     * 根据条件查询需求文档（带权限验证）
     * 
     * @param projectId 项目ID
     * @param functionListId 功能清单ID
     * @param type 类型
     * @return 需求文档
     */
    @Override
    public RequirementDocument selectRequirementDocumentByAuth(Long projectId, Long functionListId, Integer type) {
        // 验证必要参数
        if (projectId == null) {
            throw new RuntimeException("项目ID不能为空");
        }
        
        if (functionListId == null) {
            throw new RuntimeException("功能清单ID不能为空");
        }
        
        return requirementDocumentMapper.selectRequirementDocumentByAuth(projectId, functionListId, type);
    }

    /**
     * 查询需求文档列表
     * 
     * @param requirementDocument 需求文档
     * @return 需求文档
     */
    @Override
    public List<RequirementDocument> selectRequirementDocumentList(RequirementDocument requirementDocument) {
        return requirementDocumentMapper.selectRequirementDocumentList(requirementDocument);
    }

    /**
     * 根据参数查询需求文档列表（支持关键字搜索和排序）
     * 
     * @param params 查询参数
     * @return 需求文档集合
     */
    @Override
    public List<RequirementDocument> selectRequirementDocumentListWithParams(Map<String, Object> params) {
        // 验证必要参数
        Long projectId = (Long) params.get("projectId");
        Long functionListId = (Long) params.get("functionListId");
        
        if (projectId == null) {
            throw new RuntimeException("项目ID不能为空");
        }
        
        if (functionListId == null) {
            throw new RuntimeException("功能清单ID不能为空");
        }
        
        return requirementDocumentMapper.selectRequirementDocumentListWithParams(params);
    }

    /**
     * 新增需求文档
     * 
     * @param requirementDocument 需求文档
     * @return 结果
     */
    @Override
    public int insertRequirementDocument(RequirementDocument requirementDocument) {
        // 参数验证
        if (requirementDocument.getProjectId() == null) {
            throw new RuntimeException("项目ID不能为空");
        }
        
        if (requirementDocument.getFunctionListId() == null) {
            throw new RuntimeException("功能清单ID不能为空");
        }
        // 设置创建信息
        requirementDocument.setCreateBy(SecurityUtils.getNickName());
        requirementDocument.setCreateUserId(String.valueOf(SecurityUtils.getUserId()));
        requirementDocument.setCreateTime(DateUtils.getNowDate());
        requirementDocument.setUpdateBy(SecurityUtils.getNickName());
        requirementDocument.setUpdateUserId(String.valueOf(SecurityUtils.getUserId()));
        requirementDocument.setUpdateTime(DateUtils.getNowDate());
        requirementDocument.setDelFlag("0");
        
        return requirementDocumentMapper.insertRequirementDocument(requirementDocument);
    }

    /**
     * 修改需求文档
     * 
     * @param requirementDocument 需求文档
     * @return 结果
     */
    @Override
    public int updateRequirementDocument(RequirementDocument requirementDocument) {
        // 参数验证
        if (requirementDocument.getProjectId() == null) {
            throw new RuntimeException("项目ID不能为空");
        }
        
        if (requirementDocument.getFunctionListId() == null) {
            throw new RuntimeException("功能清单ID不能为空");
        }
        
        // 设置更新信息
        requirementDocument.setUpdateBy(SecurityUtils.getNickName());
        requirementDocument.setUpdateUserId(String.valueOf(SecurityUtils.getUserId()));
        requirementDocument.setUpdateTime(DateUtils.getNowDate());
        
        return requirementDocumentMapper.updateRequirementDocument(requirementDocument);
    }

    /**
     * 批量删除需求文档
     * 
     * @param ids 需要删除的需求文档主键
     * @return 结果
     */
    @Override
    public int deleteRequirementDocumentByIds(Long[] ids) {
        return requirementDocumentMapper.deleteRequirementDocumentByIds(ids);
    }

    /**
     * 删除需求文档信息
     * 
     * @param id 需求文档主键
     * @return 结果
     */
    @Override
    public int deleteRequirementDocumentById(Long id) {
        return requirementDocumentMapper.deleteRequirementDocumentById(id);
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
        int count = requirementDocumentMapper.validateFunctionListProjectRelation(projectId, functionListId);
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