package com.ruoyi.dev.service;

import java.util.List;
import com.ruoyi.dev.domain.ProjectShare;

/**
 * 项目分享Service接口
 *
 * 精简为与当前Controller/Mapper对齐的能力：
 * - 基础CRUD
 * - 按token查询与生成
 * - 按项目/分享者/接收人查询与统计
 * - 接受分享
 */
public interface IProjectShareService
{
    /** 根据ID查询 */
    ProjectShare selectProjectShareById(Long id);

    /** 根据分享Token查询 */
    ProjectShare selectProjectShareByShareToken(String shareToken);

    /** 按条件查询列表 */
    List<ProjectShare> selectProjectShareList(ProjectShare projectShare);

    /** 按项目ID查询列表 */
    List<ProjectShare> selectProjectShareListByProjectId(Long projectId);

    /** 兼容旧方法名：按项目ID查询列表 */
    List<ProjectShare> selectProjectShareByProjectId(Long projectId);

    /** 新增分享记录 */
    int insertProjectShare(ProjectShare projectShare);

    /** 更新分享记录 */
    int updateProjectShare(ProjectShare projectShare);

    /** 批量删除 */
    int deleteProjectShareByIds(Long[] ids);

    /** 按ID删除 */
    int deleteProjectShareById(Long id);

    /** 按项目ID删除 */
    int deleteProjectShareByProjectId(Long projectId);

    /** 统计某项目的分享数量 */
    int countProjectSharesByProjectId(Long projectId);

    /** 统计某用户发起的分享数量 */
    int countProjectSharesBySharerUserId(Long sharerUserId);

    /** 统计某用户已接受的分享数量 */
    int countAcceptedSharesByRecipientUserId(Long recipientUserId);

    /** 按分享者查询列表 */
    List<ProjectShare> selectProjectShareListBySharerUserId(Long sharerUserId);

    /** 按接收人查询列表 */
    List<ProjectShare> selectProjectShareListByRecipientUserId(Long recipientUserId);

    /** 接受分享 */
    int acceptProjectShare(Long id);

    /** 生成分享令牌 */
    String generateShareToken();
    
    /** 批量分享项目给多个用户 */
    int batchShareToUsers(com.ruoyi.dev.domain.dto.BatchShareRequest request);
} 