package com.ruoyi.dev.mapper;

import java.util.List;

import com.ruoyi.dev.domain.Interface;


/**
 * 接口管理Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-16
 */
public interface InterfaceMapper 
{
    /**
     * 查询接口管理
     * 
     * @param id 接口管理主键
     * @return 接口管理
     */
    public Interface selectInterfaceById(Long id);

    /**
     * 查询接口管理列表
     * 
     * @param interfaceEntity 接口管理
     * @return 接口管理集合
     */
    public List<Interface> selectInterfaceList(Interface interfaceEntity);

    /**
     * 新增接口管理
     * 
     * @param interfaceEntity 接口管理
     * @return 结果
     */
    public int insertInterface(Interface interfaceEntity);

    /**
     * 修改接口管理
     * 
     * @param interfaceEntity 接口管理
     * @return 结果
     */
    public int updateInterface(Interface interfaceEntity);

    /**
     * 删除接口管理
     * 
     * @param id 接口管理主键
     * @return 结果
     */
    public int deleteInterfaceById(Long id);

    /**
     * 批量删除接口管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteInterfaceByIds(Long[] ids);

    /**
     * 检查接口路径和方法在同一菜单下是否重复
     * 
     * @param path 接口路径
     * @param method 请求方法
     * @param menuId 菜单ID
     * @param excludeId 排除的接口ID（用于更新时排除自身）
     * @return 重复的接口数量
     */
    public int checkPathMethodDuplicate(String path, String method, Long menuId, Long excludeId);

    /**
     * 根据菜单ID查询接口列表
     * 
     * @param menuId 菜单ID
     * @return 接口列表
     */
    public List<Interface> selectInterfacesByMenuId(Long menuId);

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
}
