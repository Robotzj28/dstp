package com.ruoyi.dev.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.domain.Interface;
import com.ruoyi.dev.mapper.InterfaceMapper;
import com.ruoyi.dev.service.IInterfaceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 接口管理Service业务层处理
 *
 * @author ruoyi
 * @date 2024-01-16
 */
@Service
public class InterfaceServiceImpl implements IInterfaceService {
    @Autowired
    private InterfaceMapper interfaceMapper;

    /**
     * 查询接口管理
     *
     * @param id 接口管理主键
     * @return 接口管理
     */
    @Override
    public Interface selectInterfaceById(Long id) {
        return interfaceMapper.selectInterfaceById(id);
    }


    /**
     * 根据查询条件查询接口管理列表
     *
     * @param interfaceEntity 接口管理实体
     * @return 接口管理集合
     */
    @Override
    public List<Interface> selectInterfaceList(Interface interfaceEntity) {
        List<Interface> list = interfaceMapper.selectInterfaceList(interfaceEntity);
        return list != null ? list : new ArrayList<>();
    }

    /**
     * 新增接口管理
     *
     * @param interfaceEntity 接口管理实体
     * @return 结果
     */
    @Override
    public int insertInterface(Interface interfaceEntity) {
        // 验证菜单权限
        if (!validateMenuPermission(interfaceEntity.getMenuId())) {
            throw new RuntimeException("无权限操作该菜单");
        }

        // 检查路径和方法是否重复
        if (checkPathMethodDuplicate(interfaceEntity.getPath(), interfaceEntity.getMethod(), interfaceEntity.getMenuId(), null)) {
            throw new RuntimeException("同一菜单下接口路径和方法组合重复");
        }

        // 设置默认值和系统字段
        if (!StringUtils.hasText(interfaceEntity.getStatus())) {
            interfaceEntity.setStatus("developing");
        }
        interfaceEntity.setCreateBy(SecurityUtils.getNickName());
        interfaceEntity.setCreateTime(DateUtils.getNowDate());
        interfaceEntity.setDelFlag("0");

        return interfaceMapper.insertInterface(interfaceEntity);
    }

    /**
     * 修改接口管理
     *
     * @param interfaceEntity 接口实体对象
     * @return 结果
     */
    @Override
    public int updateInterface(Interface interfaceEntity) {
        // 查询原接口信息
        Interface existingInterface = interfaceMapper.selectInterfaceById(interfaceEntity.getId());
        if (existingInterface == null) {
            throw new RuntimeException("接口不存在");
        }

        // 验证用户权限
        if (!validateMenuPermission(existingInterface.getMenuId())) {
            throw new RuntimeException("无权限操作该接口");
        }

        // 如果修改了路径或方法，检查是否重复
        if (StringUtils.hasText(interfaceEntity.getPath()) || StringUtils.hasText(interfaceEntity.getMethod())) {
            String newPath = StringUtils.hasText(interfaceEntity.getPath()) ? interfaceEntity.getPath() : existingInterface.getPath();
            String newMethod = StringUtils.hasText(interfaceEntity.getMethod()) ? interfaceEntity.getMethod() : existingInterface.getMethod();

            if (checkPathMethodDuplicate(newPath, newMethod, existingInterface.getMenuId(), interfaceEntity.getId())) {
                throw new RuntimeException("同一菜单下接口路径和方法组合重复");
            }
        }

        interfaceEntity.setUpdateBy(SecurityUtils.getNickName());
        interfaceEntity.setUpdateTime(DateUtils.getNowDate());

        return interfaceMapper.updateInterface(interfaceEntity);
    }

    /**
     * 批量删除接口管理
     *
     * @param ids 需要删除的接口管理主键
     * @return 结果
     */
    @Override
    public int deleteInterfaceByIds(Long[] ids) {
        // 验证每个接口的删除权限
        for (Long id : ids) {
            Interface interfaceEntity = interfaceMapper.selectInterfaceById(id);
            if (interfaceEntity == null) {
                throw new RuntimeException("接口ID " + id + " 不存在");
            }

            if (!validateMenuPermission(interfaceEntity.getMenuId())) {
                throw new RuntimeException("无权限删除接口ID " + id);
            }

            if (!validateDeletePermission(interfaceEntity)) {
                throw new RuntimeException("接口ID " + id + " 当前状态不允许删除");
            }
        }

        return interfaceMapper.deleteInterfaceByIds(ids);
    }

    /**
     * 删除接口管理信息
     *
     * @param id 接口管理主键
     * @return 结果
     */
    @Override
    public int deleteInterfaceById(Long id) {
        Interface interfaceEntity = interfaceMapper.selectInterfaceById(id);
        if (interfaceEntity == null) {
            throw new RuntimeException("接口不存在");
        }
        
        /*if (!validateMenuPermission(interfaceEntity.getMenuId())) {
            throw new RuntimeException("无权限删除该接口");
        }
        
        if (!validateDeletePermission(interfaceEntity)) {
            throw new RuntimeException("接口当前状态不允许删除");
        }*/

        return interfaceMapper.deleteInterfaceById(id);
    }

    /**
     * 导出接口文档
     *
     * @param params 导出参数
     * @return 导出结果
     */
    @Override
    public Map<String, Object> exportInterfaceDoc(Map<String, Object> params) {
        Map<String, Object> result = new HashMap<>();

        // TODO: 根据exportFormat生成不同格式的文档
        // 这里需要实现具体的导出逻辑，如Swagger、Markdown、Excel等格式

        result.put("downloadUrl", "");
        result.put("fileName", "");
        result.put("fileSize", 0);
        result.put("expireTime", "");

        return result;
    }

    /**
     * 检查接口路径和方法在同一菜单下是否重复
     *
     * @param path      接口路径
     * @param method    请求方法
     * @param menuId    菜单ID
     * @param excludeId 排除的接口ID（用于更新时排除自身）
     * @return 是否重复
     */
    @Override
    public boolean checkPathMethodDuplicate(String path, String method, Long menuId, Long excludeId) {
        int count = interfaceMapper.checkPathMethodDuplicate(path, method, menuId, excludeId);
        return count > 0;
    }

    /**
     * 验证用户对菜单的操作权限
     *
     * @param menuId 菜单ID
     * @return 是否有权限
     */
    @Override
    public boolean validateMenuPermission(Long menuId) {
        // TODO: 实现具体的权限验证逻辑
        // 这里应该检查当前用户是否对指定菜单有操作权限
        return true;
    }

    /**
     * 验证接口状态是否允许删除
     *
     * @param interfaceEntity 接口实体
     * @return 是否允许删除
     */
    @Override
    public boolean validateDeletePermission(Interface interfaceEntity) {
        // 已完成状态的接口需要先废弃才能删除
        return !"completed".equals(interfaceEntity.getStatus()) || "deprecated".equals(interfaceEntity.getStatus());
    }

    /**
     * 根据项目ID统计接口数量
     *
     * @param projectId 项目ID
     * @return 接口数量
     */
    @Override
    public int countInterfacesByProjectId(Long projectId) {
        return interfaceMapper.countInterfacesByProjectId(projectId);
    }

    /**
     * 根据状态统计接口数量
     *
     * @param projectId 项目ID
     * @param status    接口状态
     * @return 接口数量
     */
    @Override
    public int countInterfacesByStatus(Long projectId, String status) {
        return interfaceMapper.countInterfacesByStatus(projectId, status);
    }

    /**
     * 批量新增
     * @param interfaceList
     */
    @Override
    public void batchAdd(List<Interface> interfaceList) {
        if (CollectionUtil.isEmpty(interfaceList)) {
            return;
        }
        for (Interface interfaceEntity:interfaceList
             ) {
            // 设置默认值和系统字段
            if (!StringUtils.hasText(interfaceEntity.getStatus())) {
                interfaceEntity.setStatus("developing");
            }
            interfaceEntity.setCreateBy(SecurityUtils.getNickName());
            interfaceEntity.setCreateTime(DateUtils.getNowDate());
            interfaceEntity.setDelFlag("0");
            interfaceMapper.insertInterface(interfaceEntity);
        }
    }

    /**
     * 验证JSON格式
     *
     * @param jsonStr   JSON字符串
     * @param fieldName 字段名称
     */
    private void validateJsonFormat(String jsonStr, String fieldName) {
        try {
            JSON.parseObject(jsonStr);
        } catch (JSONException e) {
            throw new RuntimeException(fieldName + "格式不正确：" + e.getMessage());
        }
    }
}
