package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectPrototype;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 原型预览Mapper接口
 * 
 * @author ruoyi
 */
public interface ProjectPrototypeMapper {
    
    /**
     * 查询原型预览
     * 
     * @param id 原型预览主键
     * @return 原型预览
     */
    public ProjectPrototype selectProjectPrototypeById(Long id);

    /**
     * 根据条件查询原型预览（用于权限验证）
     * 
     * @param projectId 项目ID
     * @param functionListId 功能清单ID
     * @return 原型预览
     */
    public ProjectPrototype selectProjectPrototypeByAuth(@Param("projectId") Long projectId, 
                                                        @Param("functionListId") Long functionListId);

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
     * 删除原型预览
     * 
     * @param id 原型预览主键
     * @return 结果
     */
    public int deleteProjectPrototypeById(Long id);

    /**
     * 批量删除原型预览
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProjectPrototypeByIds(Long[] ids);

    /**
     * 验证功能清单与项目的关联关系
     * 
     * @param projectId 项目ID
     * @param functionListId 功能清单ID
     * @return 关联数量
     */
    public int validateFunctionListProjectRelation(@Param("projectId") Long projectId, 
                                                  @Param("functionListId") Long functionListId);
}
