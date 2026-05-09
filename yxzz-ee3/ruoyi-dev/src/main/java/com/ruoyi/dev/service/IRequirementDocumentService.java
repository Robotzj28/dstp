package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.RequirementDocument;

import java.util.List;
import java.util.Map;

/**
 * 需求文档Service接口
 * 
 * @author ruoyi
 */
public interface IRequirementDocumentService {
    
    /**
     * 查询需求文档
     * 
     * @param id 需求文档主键
     * @return 需求文档
     */
    public RequirementDocument selectRequirementDocumentById(Long id);

    /**
     * 根据条件查询需求文档（带权限验证）
     * 
     * @param projectId 项目ID
     * @param functionListId 功能清单ID
     * @param type 类型
     * @return 需求文档
     */
    public RequirementDocument selectRequirementDocumentByAuth(Long projectId, Long functionListId, Integer type);

    /**
     * 查询需求文档列表
     * 
     * @param requirementDocument 需求文档
     * @return 需求文档集合
     */
    public List<RequirementDocument> selectRequirementDocumentList(RequirementDocument requirementDocument);

    /**
     * 根据参数查询需求文档列表（支持关键字搜索和排序）
     * 
     * @param params 查询参数
     * @return 需求文档集合
     */
    public List<RequirementDocument> selectRequirementDocumentListWithParams(Map<String, Object> params);

    /**
     * 新增需求文档
     * 
     * @param requirementDocument 需求文档
     * @return 结果
     */
    public int insertRequirementDocument(RequirementDocument requirementDocument);

    /**
     * 修改需求文档
     * 
     * @param requirementDocument 需求文档
     * @return 结果
     */
    public int updateRequirementDocument(RequirementDocument requirementDocument);

    /**
     * 批量删除需求文档
     * 
     * @param ids 需要删除的需求文档主键集合
     * @return 结果
     */
    public int deleteRequirementDocumentByIds(Long[] ids);

    /**
     * 删除需求文档信息
     * 
     * @param id 需求文档主键
     * @return 结果
     */
    public int deleteRequirementDocumentById(Long id);

    /**
     * 验证功能清单与项目的关联关系
     * 
     * @param projectId 项目ID
     * @param functionListId 功能清单ID
     * @return 是否关联
     */
    public boolean validateFunctionListProjectRelation(Long projectId, Long functionListId);

    /**
     * 验证用户对项目的访问权限（预留接口，具体实现根据权限系统调整）
     * 
     * @param projectId 项目ID
     * @param userId 用户ID
     * @return 是否有权限
     */
    public boolean validateProjectAccess(Long projectId, Long userId);

    /**
     * 验证用户对功能清单的访问权限（预留接口，具体实现根据权限系统调整）
     * 
     * @param functionListId 功能清单ID
     * @param userId 用户ID
     * @return 是否有权限
     */
    public boolean validateFunctionListAccess(Long functionListId, Long userId);
}