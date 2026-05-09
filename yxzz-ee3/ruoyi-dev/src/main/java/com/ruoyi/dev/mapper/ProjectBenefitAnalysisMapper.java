package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectBenefitAnalysis;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * 项目收益成本分析Mapper接口
 *
 * @author yxzz
 */
@Repository
public interface ProjectBenefitAnalysisMapper {

    /**
     * 根据ID查询收益分析
     *
     * @param id 主键
     * @return 收益分析信息
     */
    ProjectBenefitAnalysis selectById(Long id);

    /**
     * 根据立项申请ID查询收益成本分析
     *
     * @param applicationId 立项申请ID
     * @return 收益成本分析信息
     */
    ProjectBenefitAnalysis selectBenefitAnalysisByApplicationId(@Param("applicationId") Long applicationId);

    /**
     * 新增收益分析
     *
     * @param projectBenefitAnalysis 收益分析信息
     * @return 结果
     */
    int insert(ProjectBenefitAnalysis projectBenefitAnalysis);

    /**
     * 修改收益分析
     *
     * @param projectBenefitAnalysis 收益分析信息
     * @return 结果
     */
    int updateById(ProjectBenefitAnalysis projectBenefitAnalysis);

    /**
     * 删除收益分析
     *
     * @param id 主键
     * @return 结果
     */
    int deleteById(Long id);

    /**
     * 根据项目申请ID删除收益分析
     *
     * @param applicationId 项目申请ID
     * @return 结果
     */
    int deleteByApplicationId(Long applicationId);
}