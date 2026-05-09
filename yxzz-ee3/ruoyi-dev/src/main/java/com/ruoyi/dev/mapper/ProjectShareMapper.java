package com.ruoyi.dev.mapper;

import java.util.Date;
import java.util.List;
import com.ruoyi.dev.domain.ProjectShare;
import org.apache.ibatis.annotations.Param;

/**
 * 项目分享Mapper接口
 * 
 * @author ruoyi
 */
public interface ProjectShareMapper 
{
    /**
     * 查询项目分享
     * 
     * @param id 项目分享主键
     * @return 项目分享
     */
    public ProjectShare selectProjectShareById(Long id);

    /**
     * 根据分享令牌查询项目分享
     * 
     * @param shareToken 分享令牌
     * @return 项目分享
     */
    public ProjectShare selectProjectShareByShareToken(String shareToken);

    /**
     * 根据项目ID查询项目分享（返回列表，按创建时间倒序）
     * 
     * @param projectId 项目ID
     * @return 项目分享集合
     */
    public List<ProjectShare> selectProjectShareByProjectId(Long projectId);

    /**
     * 查询项目分享列表
     * 
     * @param projectShare 项目分享
     * @return 项目分享集合
     */
    public List<ProjectShare> selectProjectShareList(ProjectShare projectShare);

    /**
     * 根据项目ID查询分享列表
     * 
     * @param projectId 项目ID
     * @return 项目分享集合
     */
    public List<ProjectShare> selectProjectShareListByProjectId(Long projectId);

    /**
     * 根据分享者用户ID查询分享列表
     * 
     * @param sharerUserId 分享者用户ID
     * @return 项目分享集合
     */
    public List<ProjectShare> selectProjectShareListBySharerUserId(Long sharerUserId);

    /**
     * 根据接收人用户ID查询分享列表
     * 
     * @param recipientUserId 接收人用户ID
     * @return 项目分享集合
     */
    public List<ProjectShare> selectProjectShareListByRecipientUserId(Long recipientUserId);

    /**
     * 检查分享令牌是否存在
     * 
     * @param shareToken 分享令牌
     * @return 数量
     */
    public int checkShareTokenExists(String shareToken);

    /**
     * 新增项目分享
     * 
     * @param projectShare 项目分享
     * @return 结果
     */
    public int insertProjectShare(ProjectShare projectShare);

    /**
     * 修改项目分享
     * 
     * @param projectShare 项目分享
     * @return 结果
     */
    public int updateProjectShare(ProjectShare projectShare);

    /**
     * 接受项目分享
     * 
     * @param id 分享ID
     * @param acceptTime 接受时间
     * @param updateBy 更新者
     * @param updateTime 更新时间
     * @return 结果
     */
    public int acceptProjectShare(@Param("id") Long id, 
                                @Param("acceptTime") Date acceptTime,
                                @Param("updateBy") String updateBy,
                                @Param("updateTime") Date updateTime);

    /**
     * 删除项目分享
     * 
     * @param id 项目分享主键
     * @return 结果
     */
    public int deleteProjectShareById(Long id);

    /**
     * 批量删除项目分享
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProjectShareByIds(Long[] ids);

    /**
     * 根据项目ID删除分享
     * 
     * @param projectId 项目ID
     * @return 结果
     */
    public int deleteProjectShareByProjectId(Long projectId);

    /**
     * 统计项目的分享数量
     * 
     * @param projectId 项目ID
     * @return 分享数量
     */
    public int countProjectSharesByProjectId(Long projectId);

    /**
     * 统计分享者的分享数量
     * 
     * @param sharerUserId 分享者用户ID
     * @return 分享数量
     */
    public int countProjectSharesBySharerUserId(Long sharerUserId);

    /**
     * 统计接收人已接受的分享数量
     * 
     * @param recipientUserId 接收人用户ID
     * @return 已接受的分享数量
     */
    public int countAcceptedSharesByRecipientUserId(Long recipientUserId);

    /**
     * 根据项目ID与接收手机号查询一条分享记录
     *
     * @param projectId 项目ID
     * @param recipientPhone 接收手机号
     * @return 分享记录
     */
    public ProjectShare selectProjectShareByProjectIdAndPhone(@Param("projectId") Long projectId, @Param("recipientPhone") String recipientPhone);

    /**
     * 根据项目ID与接收用户ID查询一条分享记录
     *
     * @param projectId 项目ID
     * @param recipientUserId 接收用户ID
     * @return 分享记录
     */
    public ProjectShare selectProjectShareByProjectIdAndUserId(@Param("projectId") Long projectId, @Param("recipientUserId") Long recipientUserId);
} 