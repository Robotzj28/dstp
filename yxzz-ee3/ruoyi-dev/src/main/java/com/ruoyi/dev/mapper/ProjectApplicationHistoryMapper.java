package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectApplicationHistory;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 立项申请历史Mapper接口
 *
 * @author yxzz
 */
@Mapper
@Repository
public interface ProjectApplicationHistoryMapper {
    
    /**
     * 查询立项申请历史列表
     *
     * @param projectApplicationHistory 立项申请历史信息
     * @return 立项申请历史集合
     */
    List<ProjectApplicationHistory> selectProjectApplicationHistoryList(ProjectApplicationHistory projectApplicationHistory);
    
    /**
     * 根据ID查询立项申请历史
     *
     * @param id 立项申请历史ID
     * @return 立项申请历史信息
     */
    ProjectApplicationHistory selectProjectApplicationHistoryById(Long id);
    
    /**
     * 根据批次号查询立项申请历史
     *
     * @param assessmentBatchNo 评估批次号
     * @return 立项申请历史信息
     */
    ProjectApplicationHistory selectProjectApplicationHistoryByBatchNo(String assessmentBatchNo);
    
    /**
     * 查询原立项申请ID最新的历史记录
     *
     * @param originalApplicationId 原立项申请ID
     * @return 立项申请历史信息
     */
    ProjectApplicationHistory selectLatestHistoryByOriginalId(Long originalApplicationId);

    /**
     * 根据ID查询立项申请历史
     *
     * @param id 立项申请历史ID
     * @return 立项申请历史信息
     */
    ProjectApplicationHistory selectById(Long id);

    /**
     * 查询立项申请历史列表
     *
     * @param projectApplicationHistory 立项申请历史信息
     * @return 立项申请历史集合
     */
    List<ProjectApplicationHistory> selectList(ProjectApplicationHistory projectApplicationHistory);

    /**
     * 新增立项申请历史
     *
     * @param projectApplicationHistory 立项申请历史信息
     * @return 结果
     */
    int insert(ProjectApplicationHistory projectApplicationHistory);

    /**
     * 修改立项申请历史
     *
     * @param projectApplicationHistory 立项申请历史信息
     * @return 结果
     */
    int updateById(ProjectApplicationHistory projectApplicationHistory);

    /**
     * 删除立项申请历史
     *
     * @param id 立项申请历史ID
     * @return 结果
     */
    int deleteById(Long id);

    /**
     * 新增立项申请历史
     *
     * @param projectApplicationHistory 立项申请历史信息
     * @return 结果
     */
    int insertProjectApplicationHistory(ProjectApplicationHistory projectApplicationHistory);
}