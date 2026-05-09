package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectWorkItemHistory;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 项目工作项历史Mapper接口
 *
 * @author yxzz
 */
@Mapper
@Repository
public interface ProjectWorkItemHistoryMapper {
    
    /**
     * 查询项目工作项历史列表
     *
     * @param projectWorkItemHistory 项目工作项历史信息
     * @return 项目工作项历史集合
     */
    List<ProjectWorkItemHistory> selectProjectWorkItemHistoryList(ProjectWorkItemHistory projectWorkItemHistory);
    
    /**
     * 根据ID查询项目工作项历史
     *
     * @param id 项目工作项历史ID
     * @return 项目工作项历史信息
     */
    ProjectWorkItemHistory selectProjectWorkItemHistoryById(Long id);
    
    /**
     * 根据批次号查询工作项历史
     *
     * @param assessmentBatchNo 评估批次号
     * @return 工作项历史集合
     */
    List<ProjectWorkItemHistory> selectWorkItemHistoriesByBatchNo(String assessmentBatchNo);
    
    /**
     * 根据申请ID查询工作项历史
     *
     * @param applicationId 立项申请ID
     * @return 工作项历史集合
     */
    List<ProjectWorkItemHistory> selectWorkItemHistoriesByApplicationId(Long applicationId);
    
    /**
     * 新增项目工作项历史
     *
     * @param projectWorkItemHistory 项目工作项历史信息
     * @return 结果
     */
    int insertProjectWorkItemHistory(ProjectWorkItemHistory projectWorkItemHistory);

    /**
     * 根据ID查询项目工作项历史
     *
     * @param id 主键ID
     * @return 项目工作项历史
     */
    ProjectWorkItemHistory selectById(Long id);

    /**
     * 查询项目工作项历史列表
     *
     * @param projectWorkItemHistory 项目工作项历史信息
     * @return 项目工作项历史集合
     */
    List<ProjectWorkItemHistory> selectList(ProjectWorkItemHistory projectWorkItemHistory);

    /**
     * 新增项目工作项历史
     *
     * @param projectWorkItemHistory 项目工作项历史信息
     * @return 结果
     */
    int insert(ProjectWorkItemHistory projectWorkItemHistory);

    /**
     * 修改项目工作项历史
     *
     * @param projectWorkItemHistory 项目工作项历史信息
     * @return 结果
     */
    int updateById(ProjectWorkItemHistory projectWorkItemHistory);

    /**
     * 删除项目工作项历史
     *
     * @param id 主键ID
     * @return 结果
     */
    int deleteById(Long id);
}