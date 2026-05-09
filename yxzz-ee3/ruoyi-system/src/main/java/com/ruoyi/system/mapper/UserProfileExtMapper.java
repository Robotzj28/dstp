package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.UserProfileExt;

/**
 * 用户扩展信息Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-19
 */
public interface UserProfileExtMapper 
{
    /**
     * 查询用户扩展信息
     * 
     * @param id 用户扩展信息主键
     * @return 用户扩展信息
     */
    public UserProfileExt selectUserProfileExtById(Long id);

    /**
     * 根据用户ID查询用户扩展信息
     * 
     * @param userId 用户ID
     * @return 用户扩展信息
     */
    public UserProfileExt selectUserProfileExtByUserId(Long userId);

    /**
     * 根据微信OpenID查询用户扩展信息
     * 
     * @param openId 微信OpenID
     * @return 用户扩展信息
     */
    public UserProfileExt selectUserProfileExtByOpenId(String openId);

    /**
     * 查询用户扩展信息列表
     * 
     * @param userProfileExt 用户扩展信息
     * @return 用户扩展信息集合
     */
    public List<UserProfileExt> selectUserProfileExtList(UserProfileExt userProfileExt);

    /**
     * 新增用户扩展信息
     * 
     * @param userProfileExt 用户扩展信息
     * @return 结果
     */
    public int insertUserProfileExt(UserProfileExt userProfileExt);

    /**
     * 修改用户扩展信息
     * 
     * @param userProfileExt 用户扩展信息
     * @return 结果
     */
    public int updateUserProfileExt(UserProfileExt userProfileExt);

    /**
     * 删除用户扩展信息
     * 
     * @param id 用户扩展信息主键
     * @return 结果
     */
    public int deleteUserProfileExtById(Long id);

    /**
     * 批量删除用户扩展信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUserProfileExtByIds(Long[] ids);

    /**
     * 根据用户ID删除用户扩展信息
     * 
     * @param userId 用户ID
     * @return 结果
     */
    public int deleteUserProfileExtByUserId(Long userId);
}
