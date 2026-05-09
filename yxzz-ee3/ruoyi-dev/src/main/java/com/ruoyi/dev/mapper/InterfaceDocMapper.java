package com.ruoyi.dev.mapper;

import java.util.List;
import java.util.Map;
import com.ruoyi.dev.domain.InterfaceDoc;
import org.apache.ibatis.annotations.Param;

/**
 * 接口文档管理Mapper接口
 * 
 * @author ruoyi
 */
public interface InterfaceDocMapper 
{
    /**
     * 查询接口文档
     * 
     * @param id 接口文档主键
     * @return 接口文档
     */
    public InterfaceDoc selectInterfaceDocById(Long id);

    /**
     * 根据组合ID和类型查询接口文档
     * 
     * @param interfaceDoc 查询条件
     * @return 接口文档
     */
    public InterfaceDoc selectInterfaceDocByCompositeId(InterfaceDoc interfaceDoc);

    /**
     * 查询接口文档列表
     * 
     * @param interfaceDoc 接口文档
     * @return 接口文档集合
     */
    public List<InterfaceDoc> selectInterfaceDocList(InterfaceDoc interfaceDoc);

    /**
     * 查询接口文档列表（带参数）
     * 
     * @param interfaceDoc 接口文档查询条件
     * @param params 额外参数
     * @return 接口文档集合
     */
    public List<InterfaceDoc> selectInterfaceDocListWithParams(@Param("filter") InterfaceDoc interfaceDoc, @Param("params") Map<String, Object> params);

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
     * 删除接口文档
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
     * 批量删除接口文档
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteInterfaceDocByIds(Long[] ids);

    /**
     * 检查同层级下文件名是否重复
     * 
     * @param interfaceDoc 接口文档
     * @return 结果
     */
    public int checkFileNameUnique(InterfaceDoc interfaceDoc);

    /**
     * 检查组合ID关联关系是否有效
     * 
     * @param interfaceDoc 接口文档
     * @return 结果
     */
    public int validateCompositeIdRelation(InterfaceDoc interfaceDoc);
}
