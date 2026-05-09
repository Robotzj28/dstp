package com.ruoyi.dev.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.dev.mapper.TableRelationMapper;
import com.ruoyi.dev.domain.TableRelation;
import com.ruoyi.dev.domain.dto.TableRelationQueryRequest;
import com.ruoyi.dev.domain.dto.TableRelationDetailRequest;
import com.ruoyi.dev.service.ITableRelationService;

/**
 * 库表关系图管理Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class TableRelationServiceImpl implements ITableRelationService 
{
    @Autowired
    private TableRelationMapper tableRelationMapper;

    /**
     * 查询库表关系图
     * 
     * @param id 库表关系图主键
     * @return 库表关系图
     */
    @Override
    public TableRelation selectTableRelationById(Long id)
    {
        return tableRelationMapper.selectTableRelationById(id);
    }

    /**
     * 通过组合ID和类型查询库表关系图
     * 
     * @param request 查询请求
     * @return 库表关系图
     */
    @Override
    public TableRelation selectTableRelationByCompositeId(TableRelationDetailRequest request)
    {
        return tableRelationMapper.selectTableRelationByCompositeId(request);
    }

    /**
     * 查询库表关系图列表
     * 
     * @param request 查询请求
     * @return 库表关系图
     */
    @Override
    public List<TableRelation> selectTableRelationList(TableRelationQueryRequest request)
    {
        return tableRelationMapper.selectTableRelationList(request);
    }

    /**
     * 新增库表关系图
     * 
     * @param tableRelation 库表关系图
     * @return 结果
     */
    @Override
    public int insertTableRelation(TableRelation tableRelation)
    {
        tableRelation.setCreateTime(DateUtils.getNowDate());
        return tableRelationMapper.insertTableRelation(tableRelation);
    }

    /**
     * 修改库表关系图
     * 
     * @param tableRelation 库表关系图
     * @return 结果
     */
    @Override
    public int updateTableRelation(TableRelation tableRelation)
    {
        tableRelation.setUpdateTime(DateUtils.getNowDate());
        return tableRelationMapper.updateTableRelation(tableRelation);
    }

    /**
     * 通过组合ID和类型修改库表关系图
     * 
     * @param tableRelation 库表关系图
     * @return 结果
     */
    @Override
    public int updateTableRelationByCompositeId(TableRelation tableRelation)
    {
        tableRelation.setUpdateTime(DateUtils.getNowDate());
        return tableRelationMapper.updateTableRelationByCompositeId(tableRelation);
    }

    /**
     * 批量删除库表关系图
     * 
     * @param ids 需要删除的库表关系图主键
     * @return 结果
     */
    @Override
    public int deleteTableRelationByIds(Long[] ids)
    {
        return tableRelationMapper.deleteTableRelationByIds(ids);
    }

    /**
     * 删除库表关系图信息
     * 
     * @param id 库表关系图主键
     * @return 结果
     */
    @Override
    public int deleteTableRelationById(Long id)
    {
        return tableRelationMapper.deleteTableRelationById(id);
    }

    /**
     * 通过组合ID和类型删除库表关系图
     * 
     * @param request 删除请求
     * @return 结果
     */
    @Override
    public int deleteTableRelationByCompositeId(TableRelationDetailRequest request)
    {
        return tableRelationMapper.deleteTableRelationByCompositeId(request);
    }

    /**
     * 检查文件名在同层级下是否唯一
     * 
     * @param tableRelation 库表关系图
     * @return true 唯一，false 重复
     */
    @Override
    public boolean checkFileNameUnique(TableRelation tableRelation)
    {
        if (tableRelation.getFileName() == null || tableRelation.getFileName().trim().isEmpty())
        {
            return false;
        }
        
        int count = tableRelationMapper.checkFileNameUnique(tableRelation);
        return count == 0;
    }
}

