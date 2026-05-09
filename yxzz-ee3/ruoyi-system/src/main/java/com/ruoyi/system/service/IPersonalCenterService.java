package com.ruoyi.system.service;

import java.util.List;
import java.util.Map;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.core.domain.model.RegisterBody;
import com.ruoyi.system.domain.UserProfileExt;


/**
 * 个人中心服务接口
 * 
 * @author ruoyi
 * @date 2024-01-19
 */
public interface IPersonalCenterService
{
    /**
     * 获取个人资料（包含扩展信息和统计数据）
     * 
     * @param userId 用户ID
     * @return 个人资料信息
     */
    public Map<String, Object> getPersonalProfile(Long userId);

    /**
     * 根据OpenID获取用户个人信息
     * 
     * @param openid 用户OpenID
     * @param lang 语言版本
     * @return 用户个人信息
     */
    public Map<String, Object> getUserInfoByOpenId(String openid, String lang);

    /**
     * 获取微信用户信息
     * 
     * @param code 授权临时票据
     * @return 微信用户信息，失败时返回null
     */
    public Map<String, Object> getWechatUserInfo(String code);

    /**
     * 更新个人资料
     * 
     * @param user 用户基本信息
     * @param userProfileExt 用户扩展信息
     * @return 更新结果
     */
    public boolean updatePersonalProfile(SysUser user, UserProfileExt userProfileExt);

    /**
     * 获取用户统计数据
     * 
     * @param userId 用户ID
     * @param timeRange 时间范围(7d/30d/90d/1y/all)
     * @return 统计数据
     */
    public Map<String, Object> getUserStatistics(Long userId, String timeRange);

    /**
     * 绑定手机号
     * 
     * @param userId 用户ID
     * @param phonenumber 手机号
     * @param code 验证码
     * @param oldCode 原手机号验证码（更换时需要）
     * @return 绑定结果
     */
    public boolean bindPhone(Long userId, String phonenumber);

    /**
     * 绑定邮箱
     * 
     * @param userId 用户ID
     * @param email 邮箱地址
     * @param code 验证码
     * @return 绑定结果
     */
    public boolean bindEmail(Long userId, String email, String code);

    /**
     * 发送验证码
     * 
     * @param type 验证码类型(phone/email)
     * @param target 目标手机号或邮箱
     * @return 发送结果
     */
    public boolean sendVerificationCode(String type, String target);

    /**
     * 获取关注列表
     * 
     * @param userId 用户ID
     * @param keyword 搜索关键词
     * @param filterType 筛选类型
     * @return 关注用户列表
     */
    public List<Map<String, Object>> getFollowingList(Long userId, String keyword, String filterType);

    /**
     * 获取关注列表（带统计数据）
     * 
     * @param userId 用户ID
     * @param keyword 搜索关键词
     * @param filterType 筛选类型
     * @return 关注用户列表和统计数据
     */
    public Map<String, Object> getFollowingListWithStats(Long userId, String keyword, String filterType);

    /**
     * 关注用户
     * 
     * @param followerId 关注者ID
     * @param followingId 被关注者ID
     * @return 关注结果
     */
    public boolean followUser(Long followerId, Long followingId);

    /**
     * 取消关注
     * 
     * @param followerId 关注者ID
     * @param followingId 被关注者ID
     * @return 取消关注结果
     */
    public boolean unfollowUser(Long followerId, Long followingId);

    /**
     * 获取粉丝列表
     * 
     * @param userId 用户ID
     * @param keyword 搜索关键词
     * @param filterType 筛选类型
     * @return 粉丝用户列表
     */
    public List<Map<String, Object>> getFollowersList(Long userId, String keyword, String filterType);

    /**
     * 获取粉丝列表（带统计数据）
     * 
     * @param userId 用户ID
     * @param keyword 搜索关键词
     * @param filterType 筛选类型
     * @return 粉丝用户列表和统计数据
     */
    public Map<String, Object> getFollowersListWithStats(Long userId, String keyword, String filterType);

    /**
     * 移除粉丝
     * 
     * @param userId 用户ID
     * @param followerId 粉丝ID
     * @return 移除结果
     */
    public boolean removeFollower(Long userId, Long followerId);

    /**
     * 检查关注关系
     * 
     * @param followerId 关注者ID
     * @param followingId 被关注者ID
     * @return 关注关系状态
     */
    public String checkFollowRelation(Long followerId, Long followingId);

    /**
     * 初始化用户统计数据
     * 
     * @param userId 用户ID
     * @return 初始化结果
     */
    public boolean initUserStatistics(Long userId);

    /**
     * 更新用户统计数据
     * 
     * @param userId 用户ID
     * @param type 统计类型
     * @param increment 增量
     * @return 更新结果
     */
    public boolean updateUserStatistics(Long userId, String type, int increment);

    /**
     * 获取粉丝分析数据
     * 
     * @param userId 用户ID
     * @return 粉丝分析数据
     */
    public Map<String, Object> getFansAnalysis(Long userId);

    // ==================== 用户分组管理 ====================

    /**
     * 创建用户分组
     * 
     * @param groupName 分组名称
     * @param description 分组描述
     * @return 创建结果
     */
    public AjaxResult createUserGroup(String groupName, String description);

    /**
     * 获取用户分组列表
     * 
     * @return 分组列表和统计信息
     */
    public AjaxResult getUserGroups();

    /**
     * 管理分组成员（添加或移除）
     * 
     * @param groupId 分组ID
     * @param memberUserIds 成员用户ID列表
     * @param operation 操作类型（add/remove）
     * @return 操作结果
     */
    public AjaxResult manageGroupMembers(Long groupId, List<Long> memberUserIds, String operation);

    /**
     * 获取分组成员列表
     * 
     * @param groupId 分组ID
     * @return 成员列表
     */
    public AjaxResult getGroupMembers(Long groupId);

    /**
     * 删除用户分组
     * 
     * @param groupId 分组ID
     * @return 删除结果
     */
    public AjaxResult deleteUserGroup(Long groupId);

    /**
     * 通过code获取微信OAuth2 access_token
     * 
     * @param code 授权临时票据
     * @return access_token信息，包含access_token、openid等
     */
    public Map<String, Object> getWechatAccessToken(String code);

    /**
     * 根据微信OpenID获取用户登录信息
     * 
     * @param openId 微信OpenID，用于标识唯一用户
     * @return LoginUser 用户登录信息对象，包含用户基本信息和权限数据
     * @throws ServiceException 当用户信息不存在时抛出异常
     */
    public LoginUser getUserInfo(String openId);

    /**
     * 用户注册服务
     * 
     * @param user 注册用户信息对象，包含用户名、密码、验证码、微信OpenID等字段
     * @throws ServiceException 当注册过程中出现错误时抛出异常，如用户名已存在、验证码错误等
     */
    void register(RegisterBody user);

    void registerJpom(RegisterBody user);
}
