package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.UserStatistics;

/**
 * 用户统计Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-19
 */
public interface UserStatisticsMapper 
{
    /**
     * 查询用户统计
     * 
     * @param id 用户统计主键
     * @return 用户统计
     */
    public UserStatistics selectUserStatisticsById(Long id);

    /**
     * 根据用户ID查询用户统计
     * 
     * @param userId 用户ID
     * @return 用户统计
     */
    public UserStatistics selectUserStatisticsByUserId(Long userId);

    /**
     * 查询用户统计列表
     * 
     * @param userStatistics 用户统计
     * @return 用户统计集合
     */
    public List<UserStatistics> selectUserStatisticsList(UserStatistics userStatistics);

    /**
     * 新增用户统计
     * 
     * @param userStatistics 用户统计
     * @return 结果
     */
    public int insertUserStatistics(UserStatistics userStatistics);

    /**
     * 修改用户统计
     * 
     * @param userStatistics 用户统计
     * @return 结果
     */
    public int updateUserStatistics(UserStatistics userStatistics);

    /**
     * 删除用户统计
     * 
     * @param id 用户统计主键
     * @return 结果
     */
    public int deleteUserStatisticsById(Long id);

    /**
     * 批量删除用户统计
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUserStatisticsByIds(Long[] ids);

    /**
     * 根据用户ID删除用户统计
     * 
     * @param userId 用户ID
     * @return 结果
     */
    public int deleteUserStatisticsByUserId(Long userId);

    /**
     * 更新关注数量
     * 
     * @param userId 用户ID
     * @param increment 增量（正数增加，负数减少）
     * @return 结果
     */
    public int updateFollowingCount(Long userId, int increment);

    /**
     * 更新粉丝数量
     * 
     * @param userId 用户ID
     * @param increment 增量（正数增加，负数减少）
     * @return 结果
     */
    public int updateFollowersCount(Long userId, int increment);
}
