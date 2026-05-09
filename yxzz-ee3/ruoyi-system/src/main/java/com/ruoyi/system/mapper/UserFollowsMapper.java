package com.ruoyi.system.mapper;

import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.system.domain.UserFollows;

/**
 * 用户关注关系Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-19
 */
public interface UserFollowsMapper 
{
    /**
     * 查询用户关注关系
     * 
     * @param id 用户关注关系主键
     * @return 用户关注关系
     */
    public UserFollows selectUserFollowsById(Long id);

    /**
     * 查询用户关注关系列表
     * 
     * @param userFollows 用户关注关系
     * @return 用户关注关系集合
     */
    public List<UserFollows> selectUserFollowsList(UserFollows userFollows);

    /**
     * 新增用户关注关系
     * 
     * @param userFollows 用户关注关系
     * @return 结果
     */
    public int insertUserFollows(UserFollows userFollows);

    /**
     * 修改用户关注关系
     * 
     * @param userFollows 用户关注关系
     * @return 结果
     */
    public int updateUserFollows(UserFollows userFollows);

    /**
     * 删除用户关注关系
     * 
     * @param id 用户关注关系主键
     * @return 结果
     */
    public int deleteUserFollowsById(Long id);

    /**
     * 批量删除用户关注关系
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUserFollowsByIds(Long[] ids);

    /**
     * 根据关注者和被关注者查询关注关系
     * 
     * @param followerId 关注者ID
     * @param followingId 被关注者ID
     * @return 关注关系
     */
    public UserFollows selectByFollowerAndFollowing(@Param("followerId") Long followerId, 
                                                   @Param("followingId") Long followingId);

    /**
     * 查询用户关注的人员列表（带用户信息）
     * 
     * @param followerId 关注者ID
     * @param keyword 搜索关键词
     * @param filterType 筛选类型
     * @return 用户列表
     */
    public List<SysUser> selectFollowingUsersWithInfo(@Param("followerId") Long followerId,
                                                      @Param("keyword") String keyword,
                                                      @Param("filterType") String filterType);

    /**
     * 查询用户的粉丝列表（带用户信息）
     * 
     * @param followingId 被关注者ID
     * @param keyword 搜索关键词
     * @param filterType 筛选类型
     * @return 用户列表
     */
    public List<SysUser> selectFollowersWithInfo(@Param("followingId") Long followingId,
                                               @Param("keyword") String keyword,
                                               @Param("filterType") String filterType);

    /**
     * 检查关注关系是否存在
     * 
     * @param followerId 关注者ID
     * @param followingId 被关注者ID
     * @return 是否存在关注关系
     */
    public boolean existsFollowRelation(@Param("followerId") Long followerId, 
                                       @Param("followingId") Long followingId);

    /**
     * 取消关注
     * 
     * @param followerId 关注者ID
     * @param followingId 被关注者ID
     * @return 结果
     */
    public int deleteByFollowerAndFollowing(@Param("followerId") Long followerId, 
                                          @Param("followingId") Long followingId);

    /**
     * 统计用户关注的总数
     * 
     * @param followerId 关注者ID
     * @param keyword 搜索关键词
     * @param filterType 筛选类型
     * @return 关注总数
     */
    public int countFollowingUsers(@Param("followerId") Long followerId,
                                   @Param("keyword") String keyword,
                                   @Param("filterType") String filterType);

    /**
     * 统计用户粉丝的总数
     * 
     * @param followingId 被关注者ID
     * @param keyword 搜索关键词
     * @param filterType 筛选类型
     * @return 粉丝总数
     */
    public int countFollowersUsers(@Param("followingId") Long followingId,
                                   @Param("keyword") String keyword,
                                   @Param("filterType") String filterType);

    /**
     * 统计互关好友数
     * 
     * @param userId 用户ID
     * @return 互关好友数
     */
    public int countMutualFollows(@Param("userId") Long userId);

    /**
     * 统计新增粉丝数（最近7天）
     * 
     * @param followingId 被关注者ID
     * @return 新增粉丝数
     */
    public int countNewFollowers(@Param("followingId") Long followingId);

    /**
     * 粉丝性别统计
     * 
     * @param userId 用户ID
     * @return 性别统计列表
     */
    public List<Map<String, Object>> selectFollowerGenderStats(@Param("userId") Long userId);

    /**
     * 粉丝地域统计
     * 
     * @param userId 用户ID
     * @return 地域统计列表
     */
    public List<Map<String, Object>> selectFollowerLocationStats(@Param("userId") Long userId);

    /**
     * 粉丝增长趋势统计（最近30天）
     * 
     * @param userId 用户ID
     * @return 增长趋势列表
     */
    public List<Map<String, Object>> selectFollowerGrowthStats(@Param("userId") Long userId);
}
