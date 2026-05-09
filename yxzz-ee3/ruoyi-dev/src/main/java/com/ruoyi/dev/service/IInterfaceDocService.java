package com.ruoyi.dev.service;

import java.util.List;
import com.ruoyi.dev.domain.InterfaceDoc;
import com.ruoyi.dev.domain.dto.InterfaceDocQueryRequest;
import com.ruoyi.dev.domain.dto.InterfaceDocDetailRequest;

/**
 * 接口文档管理Service接口
 * 
 * @author ruoyi
 */
public interface IInterfaceDocService 
{
    /**
     * 查询接口文档
     * 
     * @param id 接口文档主键
     * @return 接口文档
     */
    public InterfaceDoc selectInterfaceDocById(Long id);

    /**
     * 根据组合ID和类型查询接口文档详情
     * 
     * @param interfaceDoc 查询条件（组合ID和类型）
     * @return 接口文档详情
     */
    public InterfaceDoc selectInterfaceDocByCompositeId(InterfaceDoc interfaceDoc);

    /**
     * 根据层级关系获取接口文档详情（使用请求对象）
     * 
     * @param request 详情查询请求参数
     * @return 接口文档详情
     */
    public InterfaceDoc getInterfaceDocDetail(InterfaceDocDetailRequest request);

    /**
     * 查询接口文档列表
     * 
     * @param interfaceDoc 接口文档查询条件
     * @return 接口文档集合
     */
    public List<InterfaceDoc> selectInterfaceDocList(InterfaceDoc interfaceDoc);

    /**
     * 分页查询接口文档列表（使用请求对象）
     * 
     * @param request 查询请求参数
     * @return 接口文档列表
     */
    public List<InterfaceDoc> selectInterfaceDocListWithRequest(InterfaceDocQueryRequest request);

    /**
     * 新增接口文档
     * 
     * @param interfaceDoc 接口文档
     * @return 结果
     */
    public int insertInterfaceDoc(InterfaceDoc interfaceDoc);

    /**
     * 修改接口文档
     * 
     * @param interfaceDoc 接口文档
     * @return 结果
     */
    public int updateInterfaceDoc(InterfaceDoc interfaceDoc);

    /**
     * 根据组合ID和类型修改接口文档
     * 
     * @param interfaceDoc 接口文档
     * @return 结果
     */
    public int updateInterfaceDocByCompositeId(InterfaceDoc interfaceDoc);

    /**
     * 批量删除接口文档
     * 
     * @param ids 需要删除的接口文档主键集合
     * @return 结果
     */
    public int deleteInterfaceDocByIds(Long[] ids);

    /**
     * 删除接口文档信息
     * 
     * @param id 接口文档主键
     * @return 结果
     */
    public int deleteInterfaceDocById(Long id);

    /**
     * 根据组合ID和类型删除接口文档
     * 
     * @param interfaceDoc 接口文档
     * @return 结果
     */
    public int deleteInterfaceDocByCompositeId(InterfaceDoc interfaceDoc);

    /**
     * 检查文件名在同层级下是否唯一
     * 
     * @param interfaceDoc 接口文档
     * @return true 唯一，false 重复
     */
    public boolean checkFileNameUnique(InterfaceDoc interfaceDoc);
}
