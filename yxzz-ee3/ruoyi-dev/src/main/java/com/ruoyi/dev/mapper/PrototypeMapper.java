package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.Prototype;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 原型文件Mapper接口
 */
public interface PrototypeMapper {
    
    /**
     * 根据ID查询原型文件
     *
     * @param id 原型文件ID
     * @return 原型文件
     */
    Prototype selectPrototypeById(Long id);
    
    /**
     * 查询原型文件列表
     *
     * @param prototype 原型文件
     * @return 原型文件集合
     */
    List<Prototype> selectPrototypeList(Prototype prototype);
    
    /**
     * 根据参数查询原型文件列表
     *
     * @param prototype 原型文件基础信息
     * @param params 查询参数
     * @return 原型文件集合
     */
    List<Prototype> selectPrototypeListWithParams(@Param("prototype") Prototype prototype, 
                                                 @Param("params") Map<String, Object> params);
    
    /**
     * 新增原型文件
     *
     * @param prototype 原型文件
     * @return 结果
     */
    int insertPrototype(Prototype prototype);
    
    /**
     * 修改原型文件
     *
     * @param prototype 原型文件
     * @return 结果
     */
    int updatePrototype(Prototype prototype);
    
    /**
     * 删除原型文件
     *
     * @param id 原型文件ID
     * @return 结果
     */
    int deletePrototypeById(Long id);
    
    /**
     * 批量删除原型文件
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    int deletePrototypeByIds(Long[] ids);
    
    /**
     * 根据项目ID查询原型文件列表
     *
     * @param projectId 项目ID
     * @return 原型文件集合
     */
    List<Prototype> selectPrototypesByProjectId(@Param("projectId") Long projectId);
} 