package com.ruoyi.web.controller.system;

import java.util.List;
import java.util.Map;

import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.core.domain.model.RegisterBody;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.SendMessageUtil;
import com.ruoyi.web.controller.common.Anonymous;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.ruoyi.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysUser;

import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.file.FileUploadUtils;
import com.ruoyi.common.utils.file.FileUtils;
import com.ruoyi.common.utils.file.MimeTypeUtils;
import com.ruoyi.framework.web.service.TokenService;
import com.ruoyi.system.domain.UserProfileExt;
import com.ruoyi.system.service.IPersonalCenterService;
import com.ruoyi.system.service.ISysUserService;

// 新增导入
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.constant.CacheConstants;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/api/personal")
public class PersonalCenterController extends BaseController
{
    private static final Logger logger = LoggerFactory.getLogger(PersonalCenterController.class);

    @Autowired
    private IPersonalCenterService personalCenterService;

    @Autowired
    private ISysUserService userService;

    @Autowired
    private TokenService tokenService;

    // 注入 RedisCache
    @Autowired
    private RedisCache redisCache;

    @Autowired
    private com.ruoyi.dev.mapper.creation.CommunityArticleMapper communityArticleMapper;

    @GetMapping("/profile")
    public AjaxResult getProfile()
    {
        Long userId = getUserId();
        Map<String, Object> profile = personalCenterService.getPersonalProfile(userId);
        return AjaxResult.success("查询成功", profile);
    }


    /**
     * 更新个人资料
     */
    @Log(title = "个人资料", businessType = BusinessType.UPDATE)
    @PutMapping("/profile")
    public AjaxResult updateProfile(@RequestBody @Validated Map<String, Object> profileData)
    {
        Long userId = getUserId();
        
        // 构建用户基本信息
        SysUser user = new SysUser();
        user.setUserId(userId);
        if (profileData.containsKey("nickName"))
        {
            user.setNickName((String) profileData.get("nickName"));
        }
        if (profileData.containsKey("email"))
        {
            user.setEmail((String) profileData.get("email"));
        }
        if (profileData.containsKey("sex"))
        {
            user.setSex((String) profileData.get("sex"));
        }
        if (profileData.containsKey("remark"))
        {
            user.setRemark((String) profileData.get("remark"));
        }
        
        // 构建扩展信息
        UserProfileExt profileExt = new UserProfileExt();
        profileExt.setUserId(userId);
        if (profileData.containsKey("profession"))
        {
            profileExt.setProfession((String) profileData.get("profession"));
        }
        if (profileData.containsKey("bio"))
        {
            profileExt.setBio((String) profileData.get("bio"));
        }
        if (profileData.containsKey("website"))
        {
            profileExt.setWebsite((String) profileData.get("website"));
        }
        if (profileData.containsKey("birthday"))
        {
            // TODO: 处理生日字段转换
        }
        if (profileData.containsKey("location"))
        {
            @SuppressWarnings("unchecked")
            List<String> location = (List<String>) profileData.get("location");
            if (location != null && !location.isEmpty())
            {
                if (location.size() > 0) profileExt.setLocationProvince(location.get(0));
                if (location.size() > 1) profileExt.setLocationCity(location.get(1));
                if (location.size() > 2) profileExt.setLocationDistrict(location.get(2));
            }
        }
        if (profileData.containsKey("socialMedia"))
        {
            @SuppressWarnings("unchecked")
            Map<String, String> socialMedia = (Map<String, String>) profileData.get("socialMedia");
            if (socialMedia != null)
            {
                profileExt.setSocialWeibo(socialMedia.get("weibo"));
                profileExt.setSocialGithub(socialMedia.get("github"));
                profileExt.setSocialZhihu(socialMedia.get("zhihu"));
            }
        }
       
        
        boolean result = personalCenterService.updatePersonalProfile(user, profileExt);
        
        if (result)
        {
            // 更新缓存中的用户信息
            getLoginUser().getUser().setNickName(user.getNickName());
            getLoginUser().getUser().setEmail(user.getEmail());
            getLoginUser().getUser().setSex(user.getSex());
            tokenService.setLoginUser(getLoginUser());
            
            return success("更新成功");
        }
        else
        {
            return error("更新失败");
        }
    }


    /**
     * 修改用户头像
     */
    @Log(title = "个人信息", businessType = BusinessType.UPDATE)
    @GetMapping("/updateAvatar")
    public AjaxResult updateAvatar(@RequestParam("avatar") String avatar)
    {
        Long userId = SecurityUtils.getUserId();
        userService.updateUserAvatar(userId, avatar);
        // 更新缓存中的用户头像
        getLoginUser().getUser().setAvatar(avatar);
        // 更新缓存中的用户头像
        tokenService.setLoginUser(getLoginUser());
        return AjaxResult.success();
    }


    /**
     * 上传头像
     */
    @Log(title = "用户头像", businessType = BusinessType.UPDATE)
    @PostMapping("/avatar")
    public AjaxResult uploadAvatar(@RequestParam("avatar") MultipartFile file)
    {
        if (!file.isEmpty())
        {
            try
            {
                Long userId = getUserId();
                String avatar = FileUploadUtils.upload(RuoYiConfig.getAvatarPath(), file, MimeTypeUtils.IMAGE_EXTENSION);
                
                if (userService.updateUserAvatar(userId, avatar))
                {
                    String oldAvatar = getLoginUser().getUser().getAvatar();
                    if (StringUtils.isNotEmpty(oldAvatar))
                    {
                        FileUtils.deleteFile(RuoYiConfig.getProfile() + FileUtils.stripPrefix(oldAvatar));
                    }
                    
                    AjaxResult ajax = success("头像上传成功");
                    ajax.put("avatarUrl", avatar);
                    ajax.put("uploadTime", new java.util.Date());
                    
                    // 更新缓存中的用户头像
                    getLoginUser().getUser().setAvatar(avatar);
                    tokenService.setLoginUser(getLoginUser());
                    
                    return ajax;
                }
            }
            catch (Exception e)
            {
                return error("头像上传失败：" + e.getMessage());
            }
        }
        return error("上传文件不能为空");
    }

    /**
     * 获取用户统计
     */
    @GetMapping("/statistics")
    public AjaxResult getStatistics(@RequestParam(value = "timeRange", defaultValue = "all") String timeRange)
    {
        Long userId = getUserId();
        Map<String, Object> statistics = personalCenterService.getUserStatistics(userId, timeRange);
        
        // Merge real-time article stats
        Map<String, Object> articleStats = communityArticleMapper.selectUserTotalStats(userId);
        
        // Ensure "currentStats" map exists in the result
        @SuppressWarnings("unchecked")
        Map<String, Object> currentStats = (Map<String, Object>) statistics.get("currentStats");
        if (currentStats == null) {
            currentStats = new java.util.HashMap<>();
            statistics.put("currentStats", currentStats);
        }
        
        if (articleStats != null) {
            currentStats.put("articlesCount", articleStats.get("totalArticles"));
            currentStats.put("likesCount", articleStats.get("totalLikes"));
            currentStats.put("viewsCount", articleStats.get("totalViews"));
            currentStats.put("collectionsCount", articleStats.get("totalCollections"));
            currentStats.put("commentsCount", articleStats.get("totalComments"));
        }
        
        return AjaxResult.success("查询成功", statistics);
    }

    /**
     * 获取粉丝分析数据
     */
    @GetMapping("/fans-analysis")
    public AjaxResult getFansAnalysis()
    {
        Long userId = getUserId();
        Map<String, Object> analysis = personalCenterService.getFansAnalysis(userId);
        return AjaxResult.success("查询成功", analysis);
    }

    /**
     * 绑定手机号
     */
    @Log(title = "绑定手机号", businessType = BusinessType.UPDATE)
    @PostMapping("/bind-phone")
    public AjaxResult bindPhone(Long userId, String phonenumber, String code)
    {
        if (StringUtils.isEmpty(phonenumber) || StringUtils.isNull(userId) || StringUtils.isNull(code))
        {
            return error("手机号绑定失败");
        }

        String key = CacheConstants.SMS_CODE_KEY + phonenumber;
        Object cacheObject = redisCache.getCacheObject(key);

        if (StringUtils.isNull(cacheObject)) {
            throw new ServiceException("验证码已过期");
        }
        if (!code.equals(cacheObject.toString())) {
            throw new ServiceException("验证码错误");
        }

        boolean result = personalCenterService.bindPhone(userId, phonenumber);

        // 更新缓存中的用户头像
        getLoginUser().getUser().setPhonenumber(phonenumber);
        tokenService.setLoginUser(getLoginUser());
        
        if (result)
        {
            return success("手机号绑定成功");
        }
        else
        {
            return error("手机号绑定失败");
        }
    }

    /**
     * 绑定邮箱
     */
    @Log(title = "绑定邮箱", businessType = BusinessType.UPDATE)
    @PostMapping("/bind-email")
    public AjaxResult bindEmail(@RequestBody Map<String, String> params)
    {
        String email = params.get("email");
        String code = params.get("code");
        
        if (StringUtils.isEmpty(email) || StringUtils.isEmpty(code))
        {
            return error("邮箱和验证码不能为空");
        }
        
        Long userId = getUserId();
        boolean result = personalCenterService.bindEmail(userId, email, code);
        
        if (result)
        {
            return success("邮箱绑定成功");
        }
        else
        {
            return error("邮箱绑定失败");
        }
    }

    /**
     * 发送验证码
     */
    @PostMapping("/send-code")
    public AjaxResult sendCode(@RequestBody Map<String, String> params)
    {
        String type = params.get("type");
        String target = params.get("target");
        
        if (StringUtils.isEmpty(type) || StringUtils.isEmpty(target))
        {
            return error("类型和目标不能为空");
        }
        
        boolean result = personalCenterService.sendVerificationCode(type, target);
        
        if (result)
        {
            return success("验证码发送成功");
        }
        else
        {
            return error("验证码发送失败");
        }
    }

    /**
     * 获取关注列表
     */
    @GetMapping("/following")
    public AjaxResult getFollowing(
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "filterType", defaultValue = "all") String filterType,
            @RequestParam(value = "sortBy", defaultValue = "followTime") String sortBy,
            @RequestParam(value = "sortOrder", defaultValue = "desc") String sortOrder,
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "12") Integer pageSize)
    {
        startPage();
        Long userId = getUserId();
        Map<String, Object> result = personalCenterService.getFollowingListWithStats(userId, keyword, filterType);
        return AjaxResult.success("查询成功", result);
    }

    /**
     * 关注用户
     */
    @Log(title = "关注用户", businessType = BusinessType.INSERT)
    @PostMapping("/follow")
    public AjaxResult followUser(@RequestBody Map<String, Object> params)
    {
        Long followingId = Long.valueOf(params.get("userId").toString());
        Long followerId = getUserId();
        boolean result = personalCenterService.followUser(followerId, followingId);
        
        if (result)
        {
            AjaxResult ajax = success("关注成功");
            ajax.put("userId", followingId);
            ajax.put("followTime", new java.util.Date());
            String relationStatus = personalCenterService.checkFollowRelation(followerId, followingId);
            ajax.put("isMutual", "mutual".equals(relationStatus));
            return ajax;
        }
        else
        {
            return error("关注失败");
        }
    }

    /**
     * 取消关注
     */
    @Log(title = "取消关注", businessType = BusinessType.DELETE)
    @DeleteMapping("/unfollow")
    public AjaxResult unfollowUser(@RequestBody Map<String, Object> params)
    {
        Long followingId = Long.valueOf(params.get("userId").toString());
        Long followerId = getUserId();
        
        boolean result = personalCenterService.unfollowUser(followerId, followingId);
        
        if (result)
        {
            return success("取消关注成功");
        }
        else
        {
            return error("取消关注失败");
        }
    }

    /**
     * 获取粉丝列表
     */
    @GetMapping("/followers")
    public AjaxResult getFollowers(
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "filterType", defaultValue = "all") String filterType,
            @RequestParam(value = "sortBy", defaultValue = "followTime") String sortBy,
            @RequestParam(value = "sortOrder", defaultValue = "desc") String sortOrder,
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "12") Integer pageSize)
    {
        startPage();
        Long userId = getUserId();
        Map<String, Object> result = personalCenterService.getFollowersListWithStats(userId, keyword, filterType);
        return AjaxResult.success("查询成功", result);
    }

    /**
     * 移除粉丝
     */
    @Log(title = "移除粉丝", businessType = BusinessType.DELETE)
    @DeleteMapping("/remove-follower")
    public AjaxResult removeFollower(@RequestBody Map<String, Object> params)
    {
        Long followerId = Long.valueOf(params.get("userId").toString());
        Long userId = getUserId();
        
        boolean result = personalCenterService.removeFollower(userId, followerId);
        
        if (result)
        {
            return success("移除粉丝成功");
        }
        else
        {
            return error("移除粉丝失败");
        }
    }

    // ==================== 用户分组管理 ====================

    /**
     * 创建用户分组
     */
    @PostMapping("/groups")
    @Log(title = "创建用户分组", businessType = BusinessType.INSERT)
    public AjaxResult createUserGroup(@RequestBody Map<String, String> params)
    {
        String groupName = params.get("name");
        String description = params.get("description");
        
        if (StringUtils.isEmpty(groupName))
        {
            return error("分组名称不能为空");
        }
        
        return personalCenterService.createUserGroup(groupName, description);
    }

    /**
     * 获取用户分组列表
     */
    @GetMapping("/groups")
    public AjaxResult getUserGroups()
    {
        return personalCenterService.getUserGroups();
    }

    /**
     * 管理分组成员
     */
    @PutMapping("/groups/members")
    @Log(title = "管理分组成员", businessType = BusinessType.UPDATE)
    public AjaxResult manageGroupMembers(@RequestBody Map<String, Object> params)
    {
        Long groupId = Long.valueOf(params.get("groupId").toString());
        @SuppressWarnings("unchecked")
        List<Long> memberUserIds = (List<Long>) params.get("memberUserIds");
        String operation = params.get("operation").toString();
        
        if (groupId == null || memberUserIds == null || memberUserIds.isEmpty())
        {
            return error("参数不能为空");
        }
        
        if (!"add".equals(operation) && !"remove".equals(operation))
        {
            return error("操作类型无效");
        }
        
        return personalCenterService.manageGroupMembers(groupId, memberUserIds, operation);
    }

    /**
     * 获取分组成员列表
     */
    @GetMapping("/groups/{groupId}/members")
    public AjaxResult getGroupMembers(@PathVariable Long groupId)
    {
        if (groupId == null)
        {
            return error("分组ID不能为空");
        }
        
        return personalCenterService.getGroupMembers(groupId);
    }

    /**
     * 删除用户分组
     */
    @DeleteMapping("/groups/{groupId}")
    @Log(title = "删除用户分组", businessType = BusinessType.DELETE)
    public AjaxResult deleteUserGroup(@PathVariable Long groupId)
    {
        if (groupId == null)
        {
            return error("分组ID不能为空");
        }
        
        return personalCenterService.deleteUserGroup(groupId);
    }

    /**
     * 获取微信用户信息
     */
    @GetMapping("/wechat/userinfo")
    @Anonymous
    public AjaxResult getWechatUserInfo(@RequestParam String code)
    {
        try
        {
            Map<String, Object> wechatUserInfo = personalCenterService.getWechatUserInfo(code);
            if (wechatUserInfo != null)
            {
                return AjaxResult.success("获取微信用户信息成功", wechatUserInfo);
            }
            else
            {
                return AjaxResult.error("获取微信用户信息失败");
            }
        }
        catch (Exception e)
        {
            logger.error("获取微信用户信息失败", e);
            return AjaxResult.error("获取微信用户信息失败：" + e.getMessage());
        }
    }

    /**
     * 通过code获取微信OAuth2 access_token
     * 
     * @param code 授权临时票据
     * @return 包含access_token、openid等信息的结果
     */
    @GetMapping("/wechat/access-token")
    @Anonymous
    public AjaxResult getWechatAccessToken(@RequestParam String code)
    {
        try
        {
            // 参数验证
            if (StringUtils.isEmpty(code))
            {
                return AjaxResult.error("授权code不能为空");
            }

            logger.info("获取微信access_token请求，code: {}", code);

            // 调用服务层获取access_token
            Map<String, Object> tokenInfo = personalCenterService.getWechatAccessToken(code);
            
            if (tokenInfo != null)
            {
                logger.info("成功获取微信access_token");
                return AjaxResult.success("获取access_token成功", tokenInfo);
            }
            else
            {
                logger.warn("获取微信access_token失败");
                return AjaxResult.error("获取access_token失败，请检查参数是否正确");
            }
        }
        catch (Exception e)
        {
            logger.error("获取微信access_token失败", e);
            return AjaxResult.error("获取access_token失败：" + e.getMessage());
        }
    }

    /**
     * 根据OpenID获取用户信息
     * 
     * @param openId 微信OpenID，用于标识唯一用户
     * @return 返回包含用户Token的AjaxResult对象
     * 
     * @apiNote 该接口用于通过微信OpenID获取用户信息并生成登录Token
     * @apiSuccess {String} code 响应状态码，200表示成功
     * @apiSuccess {String} msg 响应消息
     * @apiSuccess {String} data 用户登录Token
     * 
     * @apiError {String} code 响应状态码，非200表示失败
     * @apiError {String} msg 错误信息，如"用户信息不存在"
     * 
     * @apiExample 请求示例:
     * GET /api/personal/infoByopenId?openId=xxxxxxxxxxxxxx
     * 
     * @apiExample 成功响应示例:
     * {
     *   "code": 200,
     *   "msg": "操作成功",
     *   "data": "eyJhbGciOiJIUzUxMiJ9.eyJsb2dpbl91c2VyX2tleSI6IjEyMzQ1Njc4OTAifQ..."
     * }
     * 
     * @apiExample 失败响应示例:
     * {
     *   "code": 500,
     *   "msg": "用户信息不存在"
     * }
     */
    @GetMapping("/infoByopenId")
    @Anonymous
    public AjaxResult getUserInfo(@RequestParam String openId)
    {
        // 调用服务层获取access_token
        LoginUser user = personalCenterService.getUserInfo(openId);
        if (user == null) {
            return AjaxResult.success("用户未注册");
        }
        // 生成token
        String token = tokenService.createToken(user);
        user.setToken(token);

        tokenService.refreshToken(user);
        return AjaxResult.success(token);
    }

    /**
     * 注册
     * @param user
     * @return
     */
    @PostMapping("/register")
    @Anonymous
    public AjaxResult register(@RequestBody RegisterBody user)
    {
        Assert.notNull(user, "请求参数不能为空");
        Assert.notNull(user.getPhonenumber(), "手机号不能为空");
        Assert.notNull(user.getCode(), "验证码不能为空");
        personalCenterService.register(user);
        return success();
    }

    /**
     * 注册
     * @param user
     * @return
     */
    @PostMapping("/registerJpom")
    @Anonymous
    public AjaxResult registerJpom(@RequestBody RegisterBody user)
    {
        personalCenterService.registerJpom(user);
        return success();
    }

    /**
     * 发送短信获取注册码
     * @return
     */
    @GetMapping("/send")
    @Anonymous
    public AjaxResult send(String phone)
    {
        String code = SendMessageUtil.generateRandomCode();
        // 发送短信
        SendMessageUtil.sendSms(phone, code);
        // 将验证码缓存到 Redis，5 分钟过期
        String key = CacheConstants.SMS_CODE_KEY + phone;
        redisCache.setCacheObject(key, code, 5, TimeUnit.MINUTES);
        // 保持原有返回行为（返回验证码）
        return AjaxResult.success(code);
    }

}
