package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectReviewItemHistoryParticipant;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 项目评审项历史记录参与人Mapper接口
 *
 * @author yxzz
 */
@Mapper
public interface ProjectReviewItemHistoryParticipantMapper {

    /**
     * 批量新增评审项历史记录参与人
     *
     * @param participants 参与人列表
     * @return 结果
     */
    int batchInsertProjectReviewItemHistoryParticipant(List<ProjectReviewItemHistoryParticipant> participants);

    /**
     * 查询评审项历史记录参与人
     *
     * @param historyId 历史记录ID
     * @return 参与人列表
     */
    List<ProjectReviewItemHistoryParticipant> selectProjectReviewItemHistoryParticipantByHistoryId(Long historyId);

    /**
     * 根据ID查询评审项历史记录参与人
     *
     * @param id 主键ID
     * @return 评审项历史记录参与人
     */
    ProjectReviewItemHistoryParticipant selectById(Long id);

    /**
     * 查询评审项历史记录参与人列表
     *
     * @param projectReviewItemHistoryParticipant 评审项历史记录参与人信息
     * @return 评审项历史记录参与人集合
     */
    List<ProjectReviewItemHistoryParticipant> selectList(ProjectReviewItemHistoryParticipant projectReviewItemHistoryParticipant);

    /**
     * 新增评审项历史记录参与人
     *
     * @param projectReviewItemHistoryParticipant 评审项历史记录参与人信息
     * @return 结果
     */
    int insert(ProjectReviewItemHistoryParticipant projectReviewItemHistoryParticipant);

    /**
     * 修改评审项历史记录参与人
     *
     * @param projectReviewItemHistoryParticipant 评审项历史记录参与人信息
     * @return 结果
     */
    int updateById(ProjectReviewItemHistoryParticipant projectReviewItemHistoryParticipant);

    /**
     * 删除评审项历史记录参与人
     *
     * @param id 主键ID
     * @return 结果
     */
    int deleteById(Long id);
}