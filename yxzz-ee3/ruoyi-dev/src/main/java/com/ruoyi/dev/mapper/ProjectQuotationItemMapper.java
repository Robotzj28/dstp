package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectQuotationItem;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

/**
 * 项目报价项Mapper接口
 *
 * @author yxzz
 */
@Mapper
public interface ProjectQuotationItemMapper {
    /**
     * 根据ID查询项目报价项
     *
     * @param id 项目报价项ID
     * @return 项目报价项
     */
    ProjectQuotationItem selectById(Long id);

    /**
     * 查询项目报价项列表
     *
     * @param projectQuotationItem 项目报价项
     * @return 项目报价项集合
     */
    List<ProjectQuotationItem> selectList(ProjectQuotationItem projectQuotationItem);

    /**
     * 新增项目报价项
     *
     * @param projectQuotationItem 项目报价项
     * @return 结果
     */
    int insert(ProjectQuotationItem projectQuotationItem);

    /**
     * 修改项目报价项
     *
     * @param projectQuotationItem 项目报价项
     * @return 结果
     */
    int updateById(ProjectQuotationItem projectQuotationItem);

    /**
     * 删除项目报价项
     *
     * @param id 项目报价项ID
     * @return 结果
     */
    int deleteById(Long id);
    
    /**
     * 根据报价单ID更新项目报价项
     *
     * @param projectQuotationItem 项目报价项
     * @return 结果
     */
    int updateByQuotationId(ProjectQuotationItem projectQuotationItem);
}