package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectReviewItem;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 项目评审项Mapper接口
 *
 * @author yxzz
 */
public interface ProjectReviewItemMapper {

    /**
     * 查询项目评审项列表
     *
     * @param projectReviewItem 项目评审项
     * @return 项目评审项集合
     */
    List<ProjectReviewItem> selectProjectReviewItemList(ProjectReviewItem projectReviewItem);

    /**
     * 查询项目的评审项
     *
     * @param applicationId 立项申请ID
     * @return 项目评审项集合
     */
    List<ProjectReviewItem> selectProjectReviewItemByApplicationId(Long applicationId);

    /**
     * 查询项目的某个评审类型的评审项
     *
     * @param applicationId 立项申请ID
     * @param reviewTypeId 评审类型ID
     * @return 项目评审项
     */
    ProjectReviewItem selectProjectReviewItemByTypeAndApp(@Param("applicationId") Long applicationId, @Param("reviewTypeId") Long reviewTypeId);

    /**
     * 根据ID查询项目评审项
     *
     * @param id 项目评审项ID
     * @return 项目评审项
     */
    ProjectReviewItem selectById(Long id);

    /**
     * 新增项目评审项
     *
     * @param projectReviewItem 项目评审项
     * @return 结果
     */
    int insert(ProjectReviewItem projectReviewItem);

    /**
     * 修改项目评审项
     *
     * @param projectReviewItem 项目评审项
     * @return 结果
     */
    int updateById(ProjectReviewItem projectReviewItem);

    /**
     * 删除项目评审项
     *
     * @param id 项目评审项ID
     * @return 结果
     */
    int deleteById(Long id);
}