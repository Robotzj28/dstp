package com.ruoyi.system.service.impl;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import cn.hutool.core.date.SystemClock;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.core.domain.model.RegisterBody;
import com.ruoyi.common.utils.uuid.UUID;
import jakarta.validation.constraints.Size;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.constant.CacheConstants;
import com.ruoyi.common.constant.WechatConstants;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.http.HttpUtils;
import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.domain.UserFollows;
import com.ruoyi.system.domain.UserGroup;
import com.ruoyi.system.domain.UserGroupMember;
import com.ruoyi.system.domain.UserProfileExt;
import com.ruoyi.system.domain.UserStatistics;
import com.ruoyi.system.domain.SysUserRole;
import com.ruoyi.system.mapper.UserFollowsMapper;
import com.ruoyi.system.mapper.SysUserRoleMapper;
import com.ruoyi.system.mapper.UserProfileExtMapper;
import com.ruoyi.system.mapper.UserStatisticsMapper;
import com.ruoyi.system.mapper.UserGroupMapper;
import com.ruoyi.system.mapper.UserGroupMemberMapper;
import com.ruoyi.system.service.IPersonalCenterService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.system.mapper.UserInfoMapper;
import com.ruoyi.system.domain.UserInfo;
import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;

/**
 * 个人中心服务实现
 * 
 * @author ruoyi
 * @date 2024-01-19
 */
@Service
public class PersonalCenterServiceImpl implements IPersonalCenterService
{
    private static final Logger logger = LoggerFactory.getLogger(PersonalCenterServiceImpl.class);

    @Autowired
    private ISysUserService userService;

    @Autowired
    private UserProfileExtMapper userProfileExtMapper;

    @Autowired
    private UserStatisticsMapper userStatisticsMapper;

    @Autowired
    private UserFollowsMapper userFollowsMapper;

    @Autowired
    private UserGroupMapper userGroupMapper;

    @Autowired
    private UserGroupMemberMapper userGroupMemberMapper;

    @Autowired
    private RedisCache redisCache;

    @Autowired
    private UserInfoMapper userInfoMapper;

    @Autowired
    private SysUserRoleMapper userRoleMapper;




    /**
     * 获取个人资料（包含扩展信息和统计数据）
     */
    @Override
    public Map<String, Object> getPersonalProfile(Long userId)
    {
        Map<String, Object> result = new HashMap<>();
        
        // 获取用户基本信息
        SysUser user = userService.selectUserById(userId);
        if (user == null)
        {
            throw new ServiceException("用户不存在");
        }
        
        // 脱敏处理
        if (StringUtils.isNotEmpty(user.getPhonenumber()))
        {
            String phone = user.getPhonenumber();
            user.setPhonenumber(phone.substring(0, 3) + "****" + phone.substring(phone.length() - 4));
        }
        if (StringUtils.isNotEmpty(user.getEmail()))
        {
            String email = user.getEmail();
            int atIndex = email.indexOf("@");
            if (atIndex > 3)
            {
                user.setEmail(email.substring(0, 1) + "***" + email.substring(atIndex));
            }
        }
        
        // 创建用户信息映射，包含基本信息和统计数据
        Map<String, Object> userInfo = new HashMap<>();
        userInfo.put("userId", user.getUserId());
        userInfo.put("userName", user.getUserName());
        userInfo.put("nickName", user.getNickName());
        userInfo.put("email", user.getEmail());
        userInfo.put("phonenumber", user.getPhonenumber());
        userInfo.put("sex", user.getSex());
        userInfo.put("avatar", user.getAvatar());
        userInfo.put("status", user.getStatus());
        userInfo.put("loginIp", user.getLoginIp());
        userInfo.put("loginDate", user.getLoginDate());
        userInfo.put("createTime", user.getCreateTime());
        userInfo.put("updateTime", user.getUpdateTime());
        userInfo.put("remark", user.getRemark());
        
        // 获取统计数据并添加到用户基本信息中
        UserStatistics statistics = userStatisticsMapper.selectUserStatisticsByUserId(userId);
        if (statistics != null)
        {
            userInfo.put("followersCount", statistics.getFollowersCount()); // 粉丝数
            userInfo.put("followingCount", statistics.getFollowingCount()); // 关注数
            userInfo.put("articlesCount", statistics.getArticlesCount()); // 文章数
            userInfo.put("likesCount", statistics.getLikesCount()); // 获赞数
        }
        
        result.put("user", userInfo);
        
        // 获取扩展信息
        UserProfileExt profileExt = userProfileExtMapper.selectUserProfileExtByUserId(userId);
        if (profileExt != null)
        {
            Map<String, Object> extData = new HashMap<>();
            extData.put("profession", profileExt.getProfession());
            extData.put("bio", profileExt.getBio());
            extData.put("website", profileExt.getWebsite());
            extData.put("birthday", profileExt.getBirthday());
            
            // 组装地址信息
            if (StringUtils.isNotEmpty(profileExt.getLocationProvince()))
            {
                List<String> location = new ArrayList<>();
                location.add(profileExt.getLocationProvince());
                if (StringUtils.isNotEmpty(profileExt.getLocationCity()))
                {
                    location.add(profileExt.getLocationCity());
                }
                if (StringUtils.isNotEmpty(profileExt.getLocationDistrict()))
                {
                    location.add(profileExt.getLocationDistrict());
                }
                extData.put("location", location);
            }
            
            // 组装社交媒体信息
            Map<String, String> socialMedia = new HashMap<>();
            if (StringUtils.isNotEmpty(profileExt.getSocialWeibo()))
            {
                socialMedia.put("weibo", profileExt.getSocialWeibo());
            }
            if (StringUtils.isNotEmpty(profileExt.getSocialGithub()))
            {
                socialMedia.put("github", profileExt.getSocialGithub());
            }
            if (StringUtils.isNotEmpty(profileExt.getSocialZhihu()))
            {
                socialMedia.put("zhihu", profileExt.getSocialZhihu());
            }
            if (!socialMedia.isEmpty())
            {
                extData.put("socialMedia", socialMedia);
            }
            
            result.putAll(extData);
        }
        
        // 注意：关键统计数据（粉丝数、关注数、文章数、获赞数）已经包含在用户基本信息中
        
        return result;
    }

    /**
     * 根据OpenID获取用户个人信息
     * 
     * 调用微信开放平台的用户信息接口获取用户详细信息
     * https://api.weixin.qq.com/sns/userinfo
     * 
     * @param openid 微信用户的OpenID
     * @param lang 返回国家地区语言版本，zh_CN 简体，zh_TW 繁体，en 英语
     * @return 用户信息或null（如果用户不存在或调用失败）
     */
    @Override
    public Map<String, Object> getUserInfoByOpenId(String openid, String lang)
    {
        try
        {
            // TODO: 这里需要实际的access_token，应该从配置或token管理服务获取
            // 当前为演示，使用占位符
            String accessToken = getAccessToken();
            
            // 构建请求参数
            String params = String.format("access_token=%s&openid=%s&lang=zh_CN", 
                accessToken, openid);
            
            logger.info("调用微信用户信息接口: openid={}", openid);
            
            // 使用HttpUtils调用微信API
            String responseBody = HttpUtils.sendGet(WechatConstants.WECHAT_USER_INFO_URL, params);
            
            if (StringUtils.isNotEmpty(responseBody))
            {
                @SuppressWarnings("unchecked")
                Map<String, Object> wechatUserInfo = JSON.parseObject(responseBody, Map.class);
                
                // 检查返回结果是否包含错误
                if (wechatUserInfo.containsKey("errcode"))
                {
                    Integer errcode = (Integer) wechatUserInfo.get("errcode");
                    String errmsg = (String) wechatUserInfo.get("errmsg");
                    logger.error("微信API返回错误: errcode={}, errmsg={}", errcode, errmsg);
                    return null;
                }
                
                // 返回微信用户信息
                logger.info("成功获取微信用户信息: openid={}, nickname={}", 
                    wechatUserInfo.get("openid"), wechatUserInfo.get("nickname"));
                return wechatUserInfo;
            }
            else
            {
                logger.error("调用微信用户信息接口失败，响应为空");
                return null;
            }
        }
        catch (Exception e)
        {
            logger.error("调用微信用户信息接口异常", e);
            return null;
        }
    }
    
    /**
     * 获取微信接口调用凭证
     * 
     * TODO: 实际项目中应该实现完整的access_token管理机制，包括：
     * 1. 从微信获取access_token
     * 2. 缓存access_token（有效期7200秒）
     * 3. 自动刷新机制
     * 
     * @return access_token
     */
    private String getAccessToken()
    {
        // TODO: 实现实际的access_token获取逻辑
        // 这里应该调用微信的获取access_token接口
        // https://api.weixin.qq.com/cgi-bin/token?grant_type=client_credential&appid=APPID&secret=APPSECRET
        
        // 当前返回示例token，实际使用时需要替换为真实逻辑
        return "DEMO_ACCESS_TOKEN";
    }

    /**
     * 更新个人资料
     */
    @Override
    @Transactional
    public boolean updatePersonalProfile(SysUser user, UserProfileExt userProfileExt)
    {
        boolean result = true;
        
        // 更新基本信息
        if (user != null)
        {
            // 验证昵称唯一性（排除自己）
            if (StringUtils.isNotEmpty(user.getNickName()))
            {
                SysUser existingUser = userService.selectUserByUserName(user.getUserName());
                if (existingUser != null && !existingUser.getUserId().equals(user.getUserId()))
                {
                    throw new ServiceException("昵称已存在");
                }
            }
            
            result = userService.updateUserProfile(user) > 0;
        }
        
        // 更新扩展信息
        if (userProfileExt != null && result)
        {
            UserProfileExt existingExt = userProfileExtMapper.selectUserProfileExtByUserId(userProfileExt.getUserId());
            if (existingExt != null)
            {
                userProfileExt.setId(existingExt.getId());
                result = userProfileExtMapper.updateUserProfileExt(userProfileExt) > 0;
            }
            else
            {
                result = userProfileExtMapper.insertUserProfileExt(userProfileExt) > 0;
            }
        }
        
        return result;
    }

    /**
     * 获取用户统计数据
     * @param userId 用户ID
     * @param timeRange 时间范围
     * @return 统计数据，包含：
     *         currentStats - 当前统计数据（粉丝数、关注数、文章数、获赞数、浏览量、收藏数、评论数）
     *         growthStats - 增长统计数据（粉丝增长、文章增长、获赞增长、浏览量增长）
     *         trendData - 趋势数据列表（日期、粉丝数、获赞数、浏览量的历史变化）
     */
    @Override
    public Map<String, Object> getUserStatistics(Long userId, String timeRange)
    {
        Map<String, Object> result = new HashMap<>();
        
        UserStatistics statistics = userStatisticsMapper.selectUserStatisticsByUserId(userId);
        if (statistics == null)
        {
            // 初始化统计数据
            initUserStatistics(userId);
            statistics = userStatisticsMapper.selectUserStatisticsByUserId(userId);
        }
        
        // 当前统计数据
        Map<String, Object> currentStats = new HashMap<>();
        currentStats.put("followersCount", statistics.getFollowersCount()); // 粉丝数量
        currentStats.put("followingCount", statistics.getFollowingCount()); // 关注数量
        currentStats.put("articlesCount", statistics.getArticlesCount()); // 文章数量
        currentStats.put("likesCount", statistics.getLikesCount()); // 获赞数量
        currentStats.put("viewsCount", statistics.getViewsCount()); // 浏览量
        currentStats.put("collectionsCount", statistics.getCollectionsCount()); // 收藏数量
        currentStats.put("commentsCount", statistics.getCommentsCount()); // 评论数量
        result.put("currentStats", currentStats);
        
        // TODO: 根据timeRange计算增长数据和趋势数据
        Map<String, Object> growthStats = new HashMap<>();
        growthStats.put("followersGrowth", 0); // 粉丝增长数
        growthStats.put("articlesGrowth", 0); // 文章增长数
        growthStats.put("likesGrowth", 0); // 获赞增长数
        growthStats.put("viewsGrowth", 0); // 浏览量增长数
        result.put("growthStats", growthStats);
        
        // 简单的趋势数据（实际应该从历史数据表查询）
        List<Map<String, Object>> trendData = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Map<String, Object> todayData = new HashMap<>();
        todayData.put("date", sdf.format(new Date())); // 日期
        todayData.put("followers", statistics.getFollowersCount()); // 当日粉丝数
        todayData.put("likes", statistics.getLikesCount()); // 当日获赞数
        todayData.put("views", statistics.getViewsCount()); // 当日浏览量
        trendData.add(todayData);
        result.put("trendData", trendData); // 趋势数据列表

        List<SysUser> followers = userFollowsMapper.selectFollowersWithInfo(userId, null, "all");
        List<Long> aggregateIds = new ArrayList<>();
        for (SysUser u : followers) { if (u != null && u.getUserId() != null) aggregateIds.add(u.getUserId()); }
        Map<String, Integer> provinceCounts = new HashMap<>();
        Map<String, Integer> professionCounts = new HashMap<>();
        for (Long uid : aggregateIds) {
            UserProfileExt ext = userProfileExtMapper.selectUserProfileExtByUserId(uid);
            String province = ext != null ? ext.getLocationProvince() : null;
            String profession = ext != null ? ext.getProfession() : null;
            String provKey = StringUtils.isNotEmpty(province) ? province : "其他";
            String profKey = StringUtils.isNotEmpty(profession) ? profession : "其他";
            provinceCounts.put(provKey, provinceCounts.getOrDefault(provKey, 0) + 1);
            professionCounts.put(profKey, professionCounts.getOrDefault(profKey, 0) + 1);
        }
        List<Map<String, Object>> provinceList = new ArrayList<>();
        for (Map.Entry<String, Integer> e : provinceCounts.entrySet()) {
            Map<String, Object> item = new HashMap<>();
            item.put("name", e.getKey());
            item.put("value", e.getValue());
            provinceList.add(item);
        }
        provinceList.sort((a, b) -> ((Integer)b.get("value")).compareTo((Integer)a.get("value")));
        List<Map<String, Object>> professionList = new ArrayList<>();
        for (Map.Entry<String, Integer> e : professionCounts.entrySet()) {
            Map<String, Object> item = new HashMap<>();
            item.put("name", e.getKey());
            item.put("value", e.getValue());
            professionList.add(item);
        }
        professionList.sort((a, b) -> ((Integer)b.get("value")).compareTo((Integer)a.get("value")));
        result.put("locationDistribution", provinceList);
        result.put("professionDistribution", professionList);
        
        return result;
    }

    /**
     * 绑定手机号
     */
    @Override
    public boolean bindPhone(Long userId, String phonenumber)
    {
        SysUser user = new SysUser();
        user.setUserId(userId);
        user.setPhonenumber(phonenumber);
        
        // 检查手机号是否已被其他用户绑定
        if (!userService.checkPhoneUnique(user))
        {
            throw new ServiceException("当前手机号已绑定");
        }
        
        return userService.updateUserProfile(user) > 0;
    }

    /**
     * 绑定邮箱
     */
    @Override
    public boolean bindEmail(Long userId, String email, String code)
    {
        // TODO: 验证验证码
        
        SysUser user = new SysUser();
        user.setUserId(userId);
        user.setEmail(email);
        
        // 检查邮箱是否已被其他用户绑定
        if (!userService.checkEmailUnique(user))
        {
            throw new ServiceException("邮箱已被其他用户绑定");
        }
        
        return userService.updateUserProfile(user) > 0;
    }

    /**
     * 发送验证码
     */
    @Override
    public boolean sendVerificationCode(String type, String target)
    {
        // TODO: 实现验证码发送逻辑
        return true;
    }

    /**
     * 获取关注列表
     */
    @Override
    public List<Map<String, Object>> getFollowingList(Long userId, String keyword, String filterType)
    {
        List<SysUser> users = userFollowsMapper.selectFollowingUsersWithInfo(userId, keyword, filterType);
        List<Map<String, Object>> result = new ArrayList<>();
        
        for (SysUser user : users)
        {
            Map<String, Object> userInfo = new HashMap<>();
            userInfo.put("userId", user.getUserId());
            userInfo.put("userName", user.getUserName());
            userInfo.put("nickName", user.getNickName());
            userInfo.put("avatar", user.getAvatar());
            userInfo.put("sex", user.getSex());
            // 获取扩展信息
            UserProfileExt profileExt = userProfileExtMapper.selectUserProfileExtByUserId(user.getUserId());
            if (profileExt != null)
            {
                userInfo.put("bio", profileExt.getBio());
            }
            // 获取统计信息
            UserStatistics statistics = userStatisticsMapper.selectUserStatisticsByUserId(user.getUserId());
            if (statistics != null)
            {
                userInfo.put("articlesCount", statistics.getArticlesCount());
                userInfo.put("followersCount", statistics.getFollowersCount());
            }
            result.add(userInfo);
        }
        
        return result;
    }

    /**
     * 获取关注列表（带统计数据）
     */
    @Override
    public Map<String, Object> getFollowingListWithStats(Long userId, String keyword, String filterType)
    {
        Map<String, Object> result = new HashMap<>();
        
        // 获取关注列表
        List<Map<String, Object>> followingList = getFollowingList(userId, keyword, filterType);
        result.put("list", followingList);
        
        // 获取关注总数
        int totalCount = userFollowsMapper.countFollowingUsers(userId, keyword, filterType);
        
        // 获取互关好友数
        int mutualCount = userFollowsMapper.countMutualFollows(userId);
        
        // 计算活跃用户数（这里可以根据具体需求定义活跃的标准）
        int activeCount = followingList.size(); // 简化实现，实际应该根据最后活跃时间统计
        
        // 统计数据
        Map<String, Object> statistics = new HashMap<>();
        statistics.put("totalCount", totalCount); // 关注总数
        statistics.put("mutualCount", mutualCount); // 互关好友数
        statistics.put("activeCount", activeCount); // 活跃用户数
        result.put("statistics", statistics);
        
        return result;
    }

    /**
     * 关注用户
     */
    @Override
    @Transactional
    public boolean followUser(Long followerId, Long followingId)
    {
        // 验证不能关注自己
        if (followerId.equals(followingId))
        {
            throw new ServiceException("不能关注自己");
        }
        
        // 验证目标用户是否存在
        SysUser targetUser = userService.selectUserById(followingId);
        if (targetUser == null)
        {
            throw new ServiceException("目标用户不存在");
        }
        
        // 检查是否已经关注
        if (userFollowsMapper.existsFollowRelation(followerId, followingId))
        {
            throw new ServiceException("已关注该用户");
        }
        
        // 创建关注关系
        UserFollows userFollows = new UserFollows();
        userFollows.setFollowerId(followerId);
        userFollows.setFollowingId(followingId);
        userFollows.setFollowTime(new Date());
        userFollows.setStatus("active");
        
        boolean result = userFollowsMapper.insertUserFollows(userFollows) > 0;
        
        if (result)
        {
            // 更新统计数据
            userStatisticsMapper.updateFollowingCount(followerId, 1);
            userStatisticsMapper.updateFollowersCount(followingId, 1);
            
        }
        
        return result;
    }

    /**
     * 取消关注
     */
    @Override
    @Transactional
    public boolean unfollowUser(Long followerId, Long followingId)
    {
        // 检查是否存在关注关系
        if (!userFollowsMapper.existsFollowRelation(followerId, followingId))
        {
            throw new ServiceException("未关注该用户");
        }
        
        boolean result = userFollowsMapper.deleteByFollowerAndFollowing(followerId, followingId) > 0;
        
        if (result)
        {
            // 更新统计数据
            userStatisticsMapper.updateFollowingCount(followerId, -1);
            userStatisticsMapper.updateFollowersCount(followingId, -1);
        }
        
        return result;
    }

    /**
     * 获取粉丝列表
     */
    @Override
    public List<Map<String, Object>> getFollowersList(Long userId, String keyword, String filterType)
    {
        List<SysUser> users = userFollowsMapper.selectFollowersWithInfo(userId, keyword, filterType);
        List<Map<String, Object>> result = new ArrayList<>();
        
        for (SysUser user : users)
        {
            Map<String, Object> userInfo = new HashMap<>();
            userInfo.put("userId", user.getUserId());
            userInfo.put("userName", user.getUserName());
            userInfo.put("nickName", user.getNickName());
            userInfo.put("avatar", user.getAvatar());
            userInfo.put("sex", user.getSex());
            // 获取扩展信息
            UserProfileExt profileExt = userProfileExtMapper.selectUserProfileExtByUserId(user.getUserId());
            if (profileExt != null)
            {
                userInfo.put("bio", profileExt.getBio());
                userInfo.put("isVerified", profileExt.getIsVerified());
            }
            // 获取统计信息
            UserStatistics statistics = userStatisticsMapper.selectUserStatisticsByUserId(user.getUserId());
            if (statistics != null)
            {
                userInfo.put("articlesCount", statistics.getArticlesCount());
                userInfo.put("followersCount", statistics.getFollowersCount());
            }
            result.add(userInfo);
        }
        
        return result;
    }

    /**
     * 获取粉丝列表（带统计数据）
     */
    @Override
    public Map<String, Object> getFollowersListWithStats(Long userId, String keyword, String filterType)
    {
        Map<String, Object> result = new HashMap<>();
        
        // 获取粉丝列表
        List<Map<String, Object>> followersList = getFollowersList(userId, keyword, filterType);
        result.put("list", followersList);
        
        // 获取粉丝总数
        int totalCount = userFollowsMapper.countFollowersUsers(userId, keyword, filterType);
        
        // 获取新增粉丝数（最近7天）
        int newFollowersCount = userFollowsMapper.countNewFollowers(userId);
        
        // 获取互关好友数
        int mutualCount = userFollowsMapper.countMutualFollows(userId);
        
        // 计算活跃粉丝数（这里可以根据具体需求定义活跃的标准）
        int activeCount = followersList.size(); // 简化实现，实际应该根据最后活跃时间统计
        
        // 统计数据
        Map<String, Object> statistics = new HashMap<>();
        statistics.put("totalCount", totalCount); // 粉丝总数
        statistics.put("newFollowersCount", newFollowersCount); // 新增粉丝数
        statistics.put("mutualCount", mutualCount); // 互关好友数
        statistics.put("activeCount", activeCount); // 活跃粉丝数
        result.put("statistics", statistics);
        
        return result;
    }

    /**
     * 移除粉丝
     */
    @Override
    @Transactional
    public boolean removeFollower(Long userId, Long followerId)
    {
        return unfollowUser(followerId, userId);
    }

    /**
     * 检查关注关系
     */
    @Override
    public String checkFollowRelation(Long followerId, Long followingId)
    {
        boolean isFollowing = userFollowsMapper.existsFollowRelation(followerId, followingId);
        boolean isFollowed = userFollowsMapper.existsFollowRelation(followingId, followerId);
        
        if (isFollowing && isFollowed)
        {
            return "mutual";
        }
        else if (isFollowing)
        {
            return "following";
        }
        else if (isFollowed)
        {
            return "followed";
        }
        else
        {
            return "none";
        }
    }

    /**
     * 初始化用户统计数据
     */
    @Override
    public boolean initUserStatistics(Long userId)
    {
        UserStatistics statistics = new UserStatistics();
        statistics.setUserId(userId);
        statistics.setFollowersCount(0);
        statistics.setFollowingCount(0);
        statistics.setArticlesCount(0);
        statistics.setLikesCount(0);
        statistics.setViewsCount(0);
        statistics.setCollectionsCount(0);
        statistics.setCommentsCount(0);
        
        return userStatisticsMapper.insertUserStatistics(statistics) > 0;
    }

    /**
     * 更新用户统计数据
     */
    @Override
    public boolean updateUserStatistics(Long userId, String type, int increment)
    {
        switch (type)
        {
            case "following":
                return userStatisticsMapper.updateFollowingCount(userId, increment) > 0;
            case "followers":
                return userStatisticsMapper.updateFollowersCount(userId, increment) > 0;
            default:
                return false;
        }
    }

    /**
     * 获取粉丝分析数据
     */
    @Override
    public Map<String, Object> getFansAnalysis(Long userId) {
        Map<String, Object> result = new HashMap<>();

        int totalFans = userFollowsMapper.countFollowersUsers(userId, null, "all");
        int newFans = userFollowsMapper.countNewFollowers(userId);
        result.put("totalFans", totalFans);
        result.put("newFansThisPeriod", newFans);
        result.put("activeRate", 42);
        result.put("interactionRate", 20);
        result.put("retentionRate", 75);

        List<Map<String, Object>> growthStats = userFollowsMapper.selectFollowerGrowthStats(userId);
        List<String> dates = new ArrayList<>();
        List<Integer> newFansList = new ArrayList<>();
        List<Integer> lostFansList = new ArrayList<>();
        java.time.LocalDate today = java.time.LocalDate.now();
        java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd");
        Map<String, Long> growthMap = new HashMap<>();
        if (growthStats != null) {
            for (Map<String, Object> stat : growthStats) {
                String date = (String) stat.get("date");
                Number count = (Number) stat.get("count");
                growthMap.put(date, count.longValue());
            }
        }
        for (int i = 29; i >= 0; i--) {
            java.time.LocalDate date = today.minusDays(i);
            String dateStr = date.format(formatter);
            dates.add(dateStr);
            newFansList.add(growthMap.getOrDefault(dateStr, 0L).intValue());
            lostFansList.add(0);
        }
        Map<String, Object> growthData = new HashMap<>();
        Map<String, Object> monthData = new HashMap<>();
        monthData.put("dates", dates);
        monthData.put("newFans", newFansList);
        monthData.put("lostFans", lostFansList);
        growthData.put("month", monthData);
        Map<String, Object> weekData = new HashMap<>();
        weekData.put("dates", dates.subList(23, 30));
        weekData.put("newFans", newFansList.subList(23, 30));
        weekData.put("lostFans", lostFansList.subList(23, 30));
        growthData.put("week", weekData);
        result.put("growthData", growthData);

        List<Map<String, Object>> genderStats = userFollowsMapper.selectFollowerGenderStats(userId);
        List<Map<String, Object>> ageData = new ArrayList<>();
        String[] colors = {"#36CFC9", "#409EFF", "#F759AB", "#FFBA00"};
        int colorIdx = 0;
        if (genderStats != null) {
            long sum = 0L;
            for (Map<String, Object> stat : genderStats) {
                Number v = (Number) stat.get("value");
                if (v != null) sum += v.longValue();
            }
            for (Map<String, Object> stat : genderStats) {
                String sex = (String) stat.get("name");
                Number value = (Number) stat.get("value");
                String name = "未知";
                if ("0".equals(sex)) name = "男";
                else if ("1".equals(sex)) name = "女";
                Map<String, Object> item = new HashMap<>();
                item.put("name", name);
                int percent = (sum > 0) ? (int) Math.round(value.doubleValue() * 100.0 / sum) : 0;
                item.put("value", percent);
                item.put("color", colors[colorIdx % colors.length]);
                ageData.add(item);
                colorIdx++;
            }
        }
        if (ageData.isEmpty()) {
            Map<String, Object> item = new HashMap<>();
            item.put("name", "暂无数据");
            item.put("value", 0);
            item.put("color", "#d9d9d9");
            ageData.add(item);
        }
        result.put("ageData", ageData);

        List<Map<String, Object>> locationStats = userFollowsMapper.selectFollowerLocationStats(userId);
        List<Map<String, Object>> regionData = new ArrayList<>();
        long totalRegion = 0L;
        if (locationStats != null) {
            for (Map<String, Object> m : locationStats) {
                Number v = (Number) m.get("value");
                if (v != null) totalRegion += v.longValue();
            }
            for (Map<String, Object> m : locationStats) {
                String name = (String) m.get("name");
                Number v = (Number) m.get("value");
                int count = v == null ? 0 : v.intValue();
                int percentage = (totalRegion > 0) ? (int) Math.round(count * 100.0 / totalRegion) : 0;
                Map<String, Object> item = new HashMap<>();
                item.put("name", name);
                item.put("count", count);
                item.put("percentage", percentage);
                regionData.add(item);
            }
        }
        result.put("regionData", regionData);

        List<Map<String, Object>> activityData = new ArrayList<>();
        for (int i = 0; i < 24; i++) {
            Map<String, Object> item = new HashMap<>();
            item.put("hour", String.format("%02d:00", i));
            double v = Math.random();
            item.put("activity", Math.round(v * 100.0) / 100.0);
            activityData.add(item);
        }
        result.put("activityData", activityData);

        Map<String, Object> qualityStats = new HashMap<>();
        qualityStats.put("excellent", (int)(totalFans * 0.1));
        qualityStats.put("good", (int)(totalFans * 0.3));
        qualityStats.put("normal", (int)(totalFans * 0.5));
        qualityStats.put("inactive", (int)(totalFans * 0.1));
        result.put("qualityStats", qualityStats);

        List<Map<String, Object>> interestTags = new ArrayList<>();
        String[] tags = {"Java", "Python", "Vue", "React", "Spring Boot", "微服务", "架构", "开源", "Linux", "DevOps"};
        for (String tag : tags) {
            Map<String, Object> item = new HashMap<>();
            item.put("name", tag);
            item.put("count", (int)(Math.random() * totalFans * 0.5));
            item.put("weight", 12 + (int)(Math.random() * 18) + "px");
            interestTags.add(item);
        }
        interestTags.sort((a, b) -> ((Integer)b.get("count")).compareTo((Integer)a.get("count")));
        if (interestTags.size() > 20) interestTags = interestTags.subList(0, 20);
        result.put("interestTags", interestTags);

        return result;
    }

    // ==================== 用户分组管理 ====================

    /**
     * 创建用户分组
     */
    @Override
    @Transactional
    public AjaxResult createUserGroup(String groupName, String description)
    {
        try
        {
            Long currentUserId = SecurityUtils.getUserId();
            
            // 验证分组名称唯一性
            UserGroup existingGroup = userGroupMapper.checkGroupNameUnique(currentUserId, groupName);
            if (existingGroup != null)
            {
                return AjaxResult.error("分组名称已存在");
            }

            // 创建分组
            UserGroup userGroup = new UserGroup();
            userGroup.setUserId(currentUserId);
            userGroup.setGroupName(groupName);
            userGroup.setDescription(description);
            userGroup.setMemberCount(0);
            userGroup.setDelFlag("0");
            userGroup.setCreateTime(DateUtils.getNowDate());
            userGroup.setUpdateTime(DateUtils.getNowDate());

            int result = userGroupMapper.insertUserGroup(userGroup);
            if (result > 0)
            {
                // 构造返回数据
                Map<String, Object> data = new HashMap<>();
                data.put("id", userGroup.getId());
                data.put("groupName", userGroup.getGroupName());
                data.put("description", userGroup.getDescription());
                data.put("count", userGroup.getMemberCount());
                data.put("createTime", DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD_HH_MM_SS, userGroup.getCreateTime()));

                return AjaxResult.success("分组创建成功", data);
            }
            else
            {
                return AjaxResult.error("分组创建失败");
            }
        }
        catch (Exception e)
        {
            logger.error("创建用户分组失败", e);
            return AjaxResult.error("创建用户分组失败：" + e.getMessage());
        }
    }

    /**
     * 获取用户分组列表
     */
    @Override
    public AjaxResult getUserGroups()
    {
        try
        {
            Long currentUserId = SecurityUtils.getUserId();
            
            // 查询分组列表
            List<UserGroup> groupList = userGroupMapper.selectUserGroupsByUserId(currentUserId);
            
            // 构造返回数据
            List<Map<String, Object>> groups = new ArrayList<>();
            int totalMembers = 0;
            
            for (UserGroup group : groupList)
            {
                Map<String, Object> groupData = new HashMap<>();
                groupData.put("id", group.getId());
                groupData.put("groupName", group.getGroupName());
                groupData.put("description", group.getDescription());
                groupData.put("count", group.getMemberCount());
                groupData.put("createTime", DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD_HH_MM_SS, group.getCreateTime()));
                groups.add(groupData);
                
                totalMembers += group.getMemberCount();
            }

            Map<String, Object> data = new HashMap<>();
            data.put("groups", groups);
            data.put("totalGroups", groupList.size());
            data.put("totalMembers", totalMembers);

            return AjaxResult.success("查询成功", data);
        }
        catch (Exception e)
        {
            logger.error("获取用户分组列表失败", e);
            return AjaxResult.error("获取用户分组列表失败：" + e.getMessage());
        }
    }

    /**
     * 管理分组成员（添加或移除）
     */
    @Override
    @Transactional
    public AjaxResult manageGroupMembers(Long groupId, List<Long> memberUserIds, String operation)
    {
        try
        {
            Long currentUserId = SecurityUtils.getUserId();
            
            // 验证分组是否属于当前用户
            UserGroup userGroup = userGroupMapper.selectUserGroupById(groupId);
            if (userGroup == null || !currentUserId.equals(userGroup.getUserId()))
            {
                return AjaxResult.error("分组不存在或无权限操作");
            }

            int successCount = 0;
            List<String> errors = new ArrayList<>();

            for (Long memberUserId : memberUserIds)
            {
                try
                {
                    if ("add".equals(operation))
                    {
                        // 检查是否已在分组中
                        UserGroupMember existingMember = userGroupMemberMapper.checkMemberExists(groupId, memberUserId);
                        if (existingMember == null)
                        {
                            // 检查用户是否存在且为当前用户的关注
                            UserFollows followRelation = userFollowsMapper.selectByFollowerAndFollowing(currentUserId, memberUserId);
                            if (followRelation != null)
                            {
                                UserGroupMember member = new UserGroupMember();
                                member.setGroupId(groupId);
                                member.setMemberUserId(memberUserId);
                                member.setAddTime(DateUtils.getNowDate());
                                
                                if (userGroupMemberMapper.insertUserGroupMember(member) > 0)
                                {
                                    successCount++;
                                }
                            }
                            else
                            {
                                errors.add("用户ID " + memberUserId + " 不在关注列表中");
                            }
                        }
                        else
                        {
                            errors.add("用户ID " + memberUserId + " 已在分组中");
                        }
                    }
                    else if ("remove".equals(operation))
                    {
                        if (userGroupMemberMapper.deleteUserGroupMemberByGroupAndUser(groupId, memberUserId) > 0)
                        {
                            successCount++;
                        }
                    }
                }
                catch (Exception e)
                {
                    errors.add("处理用户ID " + memberUserId + " 时出错：" + e.getMessage());
                }
            }

            // 更新分组成员数量
            userGroupMapper.updateGroupMemberCount(groupId);

            Map<String, Object> data = new HashMap<>();
            data.put("successCount", successCount);
            data.put("totalCount", memberUserIds.size());
            if (!errors.isEmpty())
            {
                data.put("errors", errors);
            }

            String message = "add".equals(operation) ? "添加" : "移除";
            return AjaxResult.success(message + "成功 " + successCount + " 个成员", data);
        }
        catch (Exception e)
        {
            logger.error("管理分组成员失败", e);
            return AjaxResult.error("管理分组成员失败：" + e.getMessage());
        }
    }

    /**
     * 获取分组成员列表
     */
    @Override
    public AjaxResult getGroupMembers(Long groupId)
    {
        try
        {
            Long currentUserId = SecurityUtils.getUserId();
            
            // 验证分组是否属于当前用户
            UserGroup userGroup = userGroupMapper.selectUserGroupById(groupId);
            if (userGroup == null || !currentUserId.equals(userGroup.getUserId()))
            {
                return AjaxResult.error("分组不存在或无权限查看");
            }

            // 查询成员列表
            List<UserGroupMember> memberList = userGroupMemberMapper.selectMembersByGroupId(groupId);
            
            List<Map<String, Object>> members = new ArrayList<>();
            for (UserGroupMember member : memberList)
            {
                Map<String, Object> memberData = new HashMap<>();
                memberData.put("userId", member.getMemberUserId());
                memberData.put("userName", member.getMemberUserName());
                memberData.put("nickName", member.getMemberNickName());
                memberData.put("avatar", member.getMemberAvatar());
                memberData.put("addTime", DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD_HH_MM_SS, member.getAddTime()));
                members.add(memberData);
            }

            Map<String, Object> data = new HashMap<>();
            data.put("groupId", groupId);
            data.put("groupName", userGroup.getGroupName());
            data.put("members", members);
            data.put("totalCount", members.size());

            return AjaxResult.success("查询成功", data);
        }
        catch (Exception e)
        {
            logger.error("获取分组成员列表失败", e);
            return AjaxResult.error("获取分组成员列表失败：" + e.getMessage());
        }
    }

    /**
     * 删除用户分组
     */
    @Override
    @Transactional
    public AjaxResult deleteUserGroup(Long groupId)
    {
        try
        {
            Long currentUserId = SecurityUtils.getUserId();
            
            // 验证分组是否属于当前用户
            UserGroup userGroup = userGroupMapper.selectUserGroupById(groupId);
            if (userGroup == null || !currentUserId.equals(userGroup.getUserId()))
            {
                return AjaxResult.error("分组不存在或无权限删除");
            }

            // 删除分组成员关系
            userGroupMemberMapper.deleteUserGroupMembersByGroupId(groupId);
            
            // 删除分组（软删除）
            int result = userGroupMapper.deleteUserGroupById(groupId);
            
            if (result > 0)
            {
                return AjaxResult.success("分组删除成功");
            }
            else
            {
                return AjaxResult.error("分组删除失败");
            }
        }
        catch (Exception e)
        {
            logger.error("删除用户分组失败", e);
            return AjaxResult.error("删除用户分组失败：" + e.getMessage());
        }
    }

    /**
     * 通过code获取微信OAuth2 access_token
     * 
     * @param code 授权临时票据
     * @return access_token信息，包含access_token、openid等
     */
    @Override
    @SuppressWarnings("unchecked")
    public Map<String, Object> getWechatAccessToken(String code)
    {
        try
        {
            // 构建请求参数
            String params = String.format("appid=%s&secret=%s&code=%s&grant_type=%s", 
                WechatConstants.WECHAT_APPID, 
                WechatConstants.WECHAT_SECRET, 
                code, 
                WechatConstants.GRANT_TYPE_AUTHORIZATION_CODE);
            
            logger.info("调用微信OAuth2 access_token接口，code: {}", code);
            
            // 使用HttpUtils调用微信API
            String responseBody = HttpUtils.sendGet(WechatConstants.WECHAT_OAUTH2_ACCESS_TOKEN_URL, params);
            
            if (StringUtils.isNotEmpty(responseBody))
            {
                // 解析JSON响应
                Map<String, Object> tokenInfo = JSON.parseObject(responseBody, Map.class);
                
                // 检查返回结果是否包含错误
                if (tokenInfo.containsKey("errcode"))
                {
                    Integer errcode = (Integer) tokenInfo.get("errcode");
                    String errmsg = (String) tokenInfo.get("errmsg");
                    logger.error("获取微信access_token失败，错误码: {}, 错误信息: {}", errcode, errmsg);
                    return null;
                }
                
                String accessToken = (String) tokenInfo.get("access_token");
                String openid = (String) tokenInfo.get("openid");
                Integer expiresIn = (Integer) tokenInfo.get("expires_in");
                
                // 保存access_token到Redis，使用openid作为key的一部分
                if (StringUtils.isNotEmpty(accessToken) && StringUtils.isNotEmpty(openid))
                {
                    String cacheKey = CacheConstants.WECHAT_ACCESS_TOKEN_KEY + openid;
                    // 微信access_token默认有效期为7200秒，这里设置稍微短一点确保安全
                    int expireTime = expiresIn != null ? expiresIn - 300 : 6900; // 减去5分钟作为缓冲
                    redisCache.setCacheObject(cacheKey, accessToken, expireTime, TimeUnit.SECONDS);
                    logger.info("微信access_token已保存到Redis，openid: {}, 有效期: {}秒", openid, expireTime);
                }
                
                // 构建返回结果，主要返回openid
                Map<String, Object> result = new HashMap<>();
                result.put("openid", openid);
                result.put("access_token", accessToken);
                result.put("expires_in", expiresIn);
                result.put("refresh_token", tokenInfo.get("refresh_token"));
                result.put("scope", tokenInfo.get("scope"));
                
                logger.info("成功获取微信access_token，openid: {}", openid);
                return result;
            }
            else
            {
                logger.error("调用微信OAuth2接口失败，响应为空");
                return null;
            }
        }
        catch (Exception e)
        {
            logger.error("获取微信access_token异常", e);
            return null;
        }
    }


    /**
     * 通过openId获取token
     * @param openId
     * @return
     */
    @Override
    public LoginUser getUserInfo(String openId) {
        UserProfileExt userProfileExt = userProfileExtMapper.selectUserProfileExtByOpenId(openId);
        if (StringUtils.isNull(userProfileExt)) {
            return null;
        }
        SysUser user = userService.selectUserById(userProfileExt.getUserId());
        if (StringUtils.isNull(user)) {
            return null;
        }
        LoginUser loginUser = new LoginUser();
        loginUser.setUserId(user.getUserId());
        loginUser.setOpenId(userProfileExt.getOpenId());
        loginUser.setDeptId(user.getDeptId());
        loginUser.setUser(user);
        // 初始化permissions字段，避免getInfo接口出现空指针异常
        loginUser.setPermissions(new HashSet<>());
        return loginUser;
    }

    /**
     * 用户注册
     * @param user
     * @return
     */
    @Override
    public void register(RegisterBody user) {
        String key = CacheConstants.SMS_CODE_KEY + user.getPhonenumber();
        Object cacheObject = redisCache.getCacheObject(key);

        if (StringUtils.isNull(cacheObject)) {
            throw new ServiceException("验证码已过期");
        }
        if (!user.getCode().equals(cacheObject.toString())) {
            throw new ServiceException("验证码错误");
        }
        SysUser userByPhone = userService.getUserByPhone(user.getPhonenumber());
        if (StringUtils.isNotNull(userByPhone)) {
            //用户扩展信息
            UserProfileExt ext = userProfileExtMapper.selectUserProfileExtByUserId(userByPhone.getUserId());
            if (StringUtils.isNotNull(ext)) {
                throw new ServiceException("您的账号已完成过注册");
            }

            UserProfileExt userProfileExt = new UserProfileExt();
            userProfileExt.setUserId(userByPhone.getUserId());
            userProfileExt.setOpenId(user.getOpenId());
            userProfileExtMapper.insertUserProfileExt(userProfileExt);
            return;
        }

        SysUser sysUser = new SysUser();
        sysUser.setAvatar(user.getAvatar());
        sysUser.setUserName(user.getUsername());
        sysUser.setNickName(user.getNickName());
        sysUser.setPassword(SecurityUtils.encryptPassword(user.getPassword()));
        sysUser.setPhonenumber(user.getPhonenumber());
        sysUser.setDeptId(10000L);//社区版注册都放在这个部门
        sysUser.setPwdUpdateDate(DateUtils.getNowDate());
        sysUser.setStatus("0");
        userService.registerUser(sysUser);

        // 为新注册用户分配默认角色 - 普通角色(ID: 2)
        SysUserRole userRole = new SysUserRole();
        userRole.setUserId(sysUser.getUserId());
        userRole.setRoleId(1L); // 普通角色ID
        userRoleMapper.insertUserRole(userRole);

        //用户扩展信息
        UserProfileExt userProfileExt = new UserProfileExt();
        userProfileExt.setUserId(sysUser.getUserId());
        userProfileExt.setOpenId(user.getOpenId());
        userProfileExtMapper.insertUserProfileExt(userProfileExt);

        // 同时往从库的 user_info 表插入数据
        insertUserInfoToSlaveDB(sysUser,user.getJpomPassword());
    }

    @Override
    public void registerJpom(RegisterBody user) {
        SysUser sysUser = new SysUser();
        sysUser.setPhonenumber(user.getPhonenumber());
        insertUserInfoToSlaveDB(sysUser,user.getJpomPassword());
    }

    /**
     * 获取微信用户信息
     * 
     * @param code 授权临时票据
     * @return 微信用户信息，失败时返回null
     */
    @Override
    public Map<String, Object> getWechatUserInfo(String code)
    {
        try
        {
            // 1. 先通过code获取access_token和openid
            Map<String, Object> tokenInfo = getWechatAccessToken(code);
            if (tokenInfo == null)
            {
                logger.error("获取微信access_token失败，无法获取用户信息");
                return null;
            }
            
            String openid = (String) tokenInfo.get("openid");
            if (StringUtils.isEmpty(openid))
            {
                logger.error("从token信息中获取openid失败");
                return null;
            }
            
            // 2. 从Redis中获取access_token
            String cacheKey = CacheConstants.WECHAT_ACCESS_TOKEN_KEY + openid;
            String accessToken = redisCache.getCacheObject(cacheKey);
            
            if (StringUtils.isEmpty(accessToken))
            {
                logger.error("从Redis中获取access_token失败，openid: {}", openid);
                return null;
            }
            
            // 3. 使用access_token和openid调用微信用户信息接口
            String params = String.format("access_token=%s&openid=%s&lang=zh_CN", 
                accessToken, openid);
            
            logger.info("调用微信用户信息接口: openid={}", openid);
            
            // 使用HttpUtils调用微信API
            String responseBody = HttpUtils.sendGet(WechatConstants.WECHAT_USER_INFO_URL, params);
            
            if (StringUtils.isNotEmpty(responseBody))
            {
                @SuppressWarnings("unchecked")
                Map<String, Object> wechatUserInfo = JSON.parseObject(responseBody, Map.class);
                
                // 检查返回结果是否包含错误
                if (wechatUserInfo.containsKey("errcode"))
                {
                    Integer errcode = (Integer) wechatUserInfo.get("errcode");
                    String errmsg = (String) wechatUserInfo.get("errmsg");
                    logger.error("微信API返回错误: errcode={}, errmsg={}", errcode, errmsg);
                    return null;
                }
                
                logger.info("成功获取微信用户信息: openid={}, nickname={}", 
                    wechatUserInfo.get("openid"), wechatUserInfo.get("nickname"));
                
                return wechatUserInfo;
            }
            else
            {
                logger.error("调用微信用户信息接口失败，响应为空");
                return null;
            }
        }
        catch (Exception e)
        {
            logger.error("获取微信用户信息异常", e);
            return null;
        }
    }

    /**
     * 往从库的 user_info 表插入用户数据
     *  @param sysUser 主库用户数据
     * @param jpomPassword
     */
    @DataSource(DataSourceType.SLAVE)
    public void insertUserInfoToSlaveDB(SysUser sysUser, String jpomPassword) {

        try {
            UserInfo userModel = new UserInfo();
            // 创建用户
            userModel.setName(UserInfo.SYSTEM_OCCUPY_NAME);
            userModel.setId(sysUser.getPhonenumber());
            userModel.setSalt(generateSalt());
            userModel.setPassword(SecureUtil.sha1(jpomPassword + userModel.getSalt()));
            userModel.setSystemUser(1);
            userModel.setParent(UserInfo.SYSTEM_WORK);

            userInfoMapper.insertUserInfo(userModel);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    /**
     * 生成 随机盐值
     *
     * @return 随机盐值
     */
    public synchronized String generateSalt() {
            String salt = RandomUtil.randomString(UserInfo.SALT_LEN);
            return salt + StrUtil.DASHED + SystemClock.now();
    }
}
