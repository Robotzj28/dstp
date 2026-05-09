package com.ruoyi.system.mapper;

import com.ruoyi.system.domain.UserSecuritySettings;

/**
 * 用户安全设置Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-19
 */
public interface UserSecuritySettingsMapper 
{
    /**
     * 查询用户安全设置
     * 
     * @param id 用户安全设置主键
     * @return 用户安全设置
     */
    public UserSecuritySettings selectUserSecuritySettingsById(Long id);

    /**
     * 根据用户ID查询用户安全设置
     * 
     * @param userId 用户ID
     * @return 用户安全设置
     */
    public UserSecuritySettings selectByUserId(Long userId);

    /**
     * 新增用户安全设置
     * 
     * @param userSecuritySettings 用户安全设置
     * @return 结果
     */
    public int insertUserSecuritySettings(UserSecuritySettings userSecuritySettings);

    /**
     * 修改用户安全设置
     * 
     * @param userSecuritySettings 用户安全设置
     * @return 结果
     */
    public int updateUserSecuritySettings(UserSecuritySettings userSecuritySettings);

    /**
     * 删除用户安全设置
     * 
     * @param id 用户安全设置主键
     * @return 结果
     */
    public int deleteUserSecuritySettingsById(Long id);

    /**
     * 批量删除用户安全设置
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUserSecuritySettingsByIds(Long[] ids);
}
