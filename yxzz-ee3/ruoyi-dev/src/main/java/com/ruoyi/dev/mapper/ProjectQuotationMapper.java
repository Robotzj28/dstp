package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectQuotation;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

/**
 * 项目报价单Mapper接口
 *
 * @author yxzz
 */
@Mapper
public interface ProjectQuotationMapper {
    /**
     * 根据ID查询项目报价单
     *
     * @param id 项目报价单ID
     * @return 项目报价单
     */
    ProjectQuotation selectById(Long id);

    /**
     * 查询项目报价单列表
     *
     * @param projectQuotation 项目报价单
     * @return 项目报价单集合
     */
    List<ProjectQuotation> selectList(ProjectQuotation projectQuotation);

    /**
     * 新增项目报价单
     *
     * @param projectQuotation 项目报价单
     * @return 结果
     */
    int insert(ProjectQuotation projectQuotation);

    /**
     * 修改项目报价单
     *
     * @param projectQuotation 项目报价单
     * @return 结果
     */
    int updateById(ProjectQuotation projectQuotation);

    /**
     * 删除项目报价单
     *
     * @param id 项目报价单ID
     * @return 结果
     */
    int deleteById(Long id);
    
    /**
     * 更新其他活跃的报价单为非活跃状态
     *
     * @param projectQuotation 项目报价单
     * @return 结果
     */
    int updateOtherActiveQuotations(ProjectQuotation projectQuotation);
}