package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectReviewItemParticipant;
import java.util.List;

/**
 * 项目评审项参与人Mapper接口
 *
 * @author yxzz
 */
public interface ProjectReviewItemParticipantMapper {

    /**
     * 批量新增评审项参与人
     *
     * @param participants 参与人列表
     * @return 结果
     */
    int batchInsertProjectReviewItemParticipant(List<ProjectReviewItemParticipant> participants);

    /**
     * 根据评审项ID删除参与人
     *
     * @param reviewItemId 评审项ID
     * @return 结果
     */
    int deleteProjectReviewItemParticipantByReviewItemId(Long reviewItemId);

    /**
     * 查询评审项参与人
     *
     * @param reviewItemId 评审项ID
     * @return 参与人列表
     */
    List<ProjectReviewItemParticipant> selectProjectReviewItemParticipantByReviewItemId(Long reviewItemId);

    /**
     * 根据ID查询项目评审项参与人
     *
     * @param id 项目评审项参与人ID
     * @return 项目评审项参与人
     */
    ProjectReviewItemParticipant selectById(Long id);

    /**
     * 新增项目评审项参与人
     *
     * @param participant 项目评审项参与人
     * @return 结果
     */
    int insert(ProjectReviewItemParticipant participant);

    /**
     * 修改项目评审项参与人
     *
     * @param participant 项目评审项参与人
     * @return 结果
     */
    int updateById(ProjectReviewItemParticipant participant);

    /**
     * 删除项目评审项参与人
     *
     * @param id 项目评审项参与人ID
     * @return 结果
     */
    int deleteById(Long id);
}