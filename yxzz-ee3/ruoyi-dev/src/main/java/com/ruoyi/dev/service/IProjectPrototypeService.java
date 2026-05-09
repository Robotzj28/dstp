package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.ProjectPrototype;

import java.util.List;
import java.util.Map;

/**
 * 原型预览Service接口
 * 
 * @author ruoyi
 */
public interface IProjectPrototypeService {
    
    /**
     * 查询原型预览
     * 
     * @param id 原型预览主键
     * @return 原型预览
     */
    public ProjectPrototype selectProjectPrototypeById(Long id);

    /**
     * 根据条件查询原型预览（带权限验证）
     * 
     * @param projectId 项目ID
     * @param functionListId 功能清单ID
     * @return 原型预览
     */
    public ProjectPrototype selectProjectPrototypeByAuth(Long projectId, Long functionListId);

    /**
     * 查询原型预览列表
     * 
     * @param projectPrototype 原型预览
     * @return 原型预览集合
     */
    public List<ProjectPrototype> selectProjectPrototypeList(ProjectPrototype projectPrototype);

    /**
     * 根据参数查询原型预览列表（支持关键字搜索和排序）
     * 
     * @param params 查询参数
     * @return 原型预览集合
     */
    public List<ProjectPrototype> selectProjectPrototypeListWithParams(Map<String, Object> params);

    /**
     * 新增原型预览
     * 
     * @param projectPrototype 原型预览
     * @return 结果
     */
    public int insertProjectPrototype(ProjectPrototype projectPrototype);

    /**
     * 修改原型预览
     * 
     * @param projectPrototype 原型预览
     * @return 结果
     */
    public int updateProjectPrototype(ProjectPrototype projectPrototype);

    /**
     * 批量删除原型预览
     * 
     * @param ids 需要删除的原型预览主键集合
     * @return 结果
     */
    public int deleteProjectPrototypeByIds(Long[] ids);

    /**
     * 删除原型预览信息
     * 
     * @param id 原型预览主键
     * @return 结果
     */
    public int deleteProjectPrototypeById(Long id);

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
