package com.ruoyi.dev.mapper;

import org.apache.ibatis.annotations.Mapper;
import com.ruoyi.dev.domain.ProjectReviewItemHistory;

import java.util.List;

/**
 * 项目评审项历史记录Mapper接口
 *
 * @author yxzz
 */
@Mapper
public interface ProjectReviewItemHistoryMapper {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    ProjectReviewItemHistory selectById(Long id);

    /**
     * 查询所有记录
     *
     * @return 记录列表
     */
    List<ProjectReviewItemHistory> selectList();

    /**
     * 新增数据
     *
     * @param projectReviewItemHistory 实例对象
     * @return 影响行数
     */
    int insert(ProjectReviewItemHistory projectReviewItemHistory);

    /**
     * 修改数据
     *
     * @param projectReviewItemHistory 实例对象
     * @return 影响行数
     */
    int updateById(ProjectReviewItemHistory projectReviewItemHistory);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Long id);

    /**
     * 查询评审项历史记录列表
     *
     * @param reviewItemId 评审项ID
     * @return 评审项历史记录列表
     */
    List<ProjectReviewItemHistory> selectHistoryByReviewItemId(Long reviewItemId);
    
    /**
     * 查询评审项历史记录列表
     *
     * @param applicationId 立项申请ID
     * @param reviewTypeId 评审类型ID
     * @return 评审项历史记录列表
     */
    List<ProjectReviewItemHistory> selectHistoryByTypeAndApp(Long applicationId, Long reviewTypeId);
}