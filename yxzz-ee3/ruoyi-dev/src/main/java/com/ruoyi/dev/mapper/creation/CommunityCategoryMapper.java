package com.ruoyi.dev.mapper.creation;

import java.util.List;

/**
 * 社区分类 Mapper 接口
 * 职责：提供分类名称列表查询
 */
public interface CommunityCategoryMapper {

    /**
     * 查询所有分类名称（按排序）
     * @return 分类名称集合
     */
    List<String> selectCategoryNames();
}