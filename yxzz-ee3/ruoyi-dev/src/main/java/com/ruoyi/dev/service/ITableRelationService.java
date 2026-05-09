package com.ruoyi.dev.service;

import java.util.List;
import com.ruoyi.dev.domain.TableRelation;
import com.ruoyi.dev.domain.dto.TableRelationQueryRequest;
import com.ruoyi.dev.domain.dto.TableRelationDetailRequest;

/**
 * 库表关系图管理Service接口
 * 
 * @author ruoyi
 */
public interface ITableRelationService 
{
    /**
     * 查询库表关系图
     * 
     * @param id 库表关系图主键
     * @return 库表关系图
     */
    public TableRelation selectTableRelationById(Long id);

    /**
     * 通过组合ID和类型查询库表关系图
     * 
     * @param request 查询请求
     * @return 库表关系图
     */
    public TableRelation selectTableRelationByCompositeId(TableRelationDetailRequest request);

    /**
     * 查询库表关系图列表
     * 
     * @param request 查询请求
     * @return 库表关系图集合
     */
    public List<TableRelation> selectTableRelationList(TableRelationQueryRequest request);

    /**
     * 新增库表关系图
     * 
     * @param tableRelation 库表关系图
     * @return 结果
     */
    public int insertTableRelation(TableRelation tableRelation);

    /**
     * 修改库表关系图
     * 
     * @param tableRelation 库表关系图
     * @return 结果
     */
    public int updateTableRelation(TableRelation tableRelation);

    /**
     * 通过组合ID和类型修改库表关系图
     * 
     * @param tableRelation 库表关系图
     * @return 结果
     */
    public int updateTableRelationByCompositeId(TableRelation tableRelation);

    /**
     * 批量删除库表关系图
     * 
     * @param ids 需要删除的库表关系图主键集合
     * @return 结果
     */
    public int deleteTableRelationByIds(Long[] ids);

    /**
     * 删除库表关系图信息
     * 
     * @param id 库表关系图主键
     * @return 结果
     */
    public int deleteTableRelationById(Long id);

    /**
     * 通过组合ID和类型删除库表关系图
     * 
     * @param request 删除请求
     * @return 结果
     */
    public int deleteTableRelationByCompositeId(TableRelationDetailRequest request);

    /**
     * 检查文件名在同层级下是否唯一
     * 
     * @param tableRelation 库表关系图
     * @return true 唯一，false 重复
     */
    public boolean checkFileNameUnique(TableRelation tableRelation);
}

