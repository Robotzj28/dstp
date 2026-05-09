package com.ruoyi.dev.service;

import java.util.List;
import java.util.Map;
import com.ruoyi.dev.domain.Interface;

/**
 * 接口管理Service接口
 * 
 * @author ruoyi
 * @date 2024-01-16
 */
public interface IInterfaceService 
{
    /**
     * 查询接口管理
     * 
     * @param id 接口管理主键
     * @return 接口管理
     */
    public Interface selectInterfaceById(Long id);


    /**
     * 根据查询条件查询接口管理列表
     * 
     * @param interfaceEntity 接口管理实体
     * @return 接口管理集合
     */
    public List<Interface> selectInterfaceList(Interface interfaceEntity);

    /**
     * 新增接口管理
     * 
     * @param interfaceEntity 接口管理实体
     * @return 结果
     */
    public int insertInterface(Interface interfaceEntity);

    /**
     * 修改接口管理
     * 
     * @param interfaceEntity 接口实体对象
     * @return 结果
     */
    public int updateInterface(Interface interfaceEntity);

    /**
     * 批量删除接口管理
     * 
     * @param ids 需要删除的接口管理主键集合
     * @return 结果
     */
    public int deleteInterfaceByIds(Long[] ids);

    /**
     * 删除接口管理信息
     * 
     * @param id 接口管理主键
     * @return 结果
     */
    public int deleteInterfaceById(Long id);

    /**
     * 导出接口文档
     * 
     * @param params 导出参数
     * @return 导出结果
     */
    public Map<String, Object> exportInterfaceDoc(Map<String, Object> params);

    /**
     * 检查接口路径和方法在同一菜单下是否重复
     * 
     * @param path 接口路径
     * @param method 请求方法
     * @param menuId 菜单ID
     * @param excludeId 排除的接口ID（用于更新时排除自身）
     * @return 是否重复
     */
    public boolean checkPathMethodDuplicate(String path, String method, Long menuId, Long excludeId);

    /**
     * 验证用户对菜单的操作权限
     * 
     * @param menuId 菜单ID
     * @return 是否有权限
     */
    public boolean validateMenuPermission(Long menuId);

    /**
     * 验证接口状态是否允许删除
     * 
     * @param interfaceEntity 接口实体
     * @return 是否允许删除
     */
    public boolean validateDeletePermission(Interface interfaceEntity);

    /**
     * 根据项目ID统计接口数量
     * 
     * @param projectId 项目ID
     * @return 接口数量
     */
    public int countInterfacesByProjectId(Long projectId);

    /**
     * 根据状态统计接口数量
     * 
     * @param projectId 项目ID
     * @param status 接口状态
     * @return 接口数量
     */
    public int countInterfacesByStatus(Long projectId, String status);

    void batchAdd(List<Interface> interfaceList);

}
