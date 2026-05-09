package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.UserLoginDevice;

/**
 * 用户登录设备Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-19
 */
public interface UserLoginDeviceMapper 
{
    /**
     * 查询用户登录设备
     * 
     * @param id 用户登录设备主键
     * @return 用户登录设备
     */
    public UserLoginDevice selectUserLoginDeviceById(Long id);

    /**
     * 查询用户登录设备列表
     * 
     * @param userId 用户ID
     * @return 用户登录设备集合
     */
    public List<UserLoginDevice> selectUserLoginDeviceList(Long userId);

    /**
     * 根据用户ID和设备ID查询
     * 
     * @param userId 用户ID
     * @param deviceId 设备ID
     * @return 用户登录设备
     */
    public UserLoginDevice selectByUserIdAndDeviceId(Long userId, String deviceId);

    /**
     * 新增用户登录设备
     * 
     * @param userLoginDevice 用户登录设备
     * @return 结果
     */
    public int insertUserLoginDevice(UserLoginDevice userLoginDevice);

    /**
     * 修改用户登录设备
     * 
     * @param userLoginDevice 用户登录设备
     * @return 结果
     */
    public int updateUserLoginDevice(UserLoginDevice userLoginDevice);

    /**
     * 删除用户登录设备
     * 
     * @param id 用户登录设备主键
     * @return 结果
     */
    public int deleteUserLoginDeviceById(Long id);

    /**
     * 批量删除用户登录设备
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUserLoginDeviceByIds(Long[] ids);

    /**
     * 删除用户的其他设备（保留当前设备）
     * 
     * @param userId 用户ID
     * @return 删除的设备数量
     */
    public int deleteOtherDevices(Long userId);

    /**
     * 更新设备活跃时间
     * 
     * @param userId 用户ID
     * @param deviceId 设备ID
     * @return 结果
     */
    public int updateLastActiveTime(Long userId, String deviceId);

    /**
     * 设置当前设备
     * 
     * @param userId 用户ID
     * @param deviceId 设备ID
     * @return 结果
     */
    public int setCurrentDevice(Long userId, String deviceId);

    /**
     * 清除用户的当前设备标记
     * 
     * @param userId 用户ID
     * @return 结果
     */
    public int clearCurrentDevice(Long userId);
}
