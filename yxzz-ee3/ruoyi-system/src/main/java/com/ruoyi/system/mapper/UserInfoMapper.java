package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.UserInfo;
import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;

/**
 * 用户信息Mapper接口 - 从库操作
 * 
 * @author ruoyi
 * @date 2025-01-27
 */
@DataSource(DataSourceType.SLAVE)
public interface UserInfoMapper 
{
    /**
     * 查询用户信息
     * 
     * @param id 用户信息主键
     * @return 用户信息
     */
    public UserInfo selectUserInfoById(String id);

    /**
     * 查询用户信息列表
     * 
     * @param userInfo 用户信息
     * @return 用户信息集合
     */
    public List<UserInfo> selectUserInfoList(UserInfo userInfo);

    /**
     * 新增用户信息
     * 
     * @param userInfo 用户信息
     * @return 结果
     */
    public int insertUserInfo(UserInfo userInfo);

    /**
     * 修改用户信息
     * 
     * @param userInfo 用户信息
     * @return 结果
     */
    public int updateUserInfo(UserInfo userInfo);

    /**
     * 删除用户信息
     * 
     * @param id 用户信息主键
     * @return 结果
     */
    public int deleteUserInfoById(String id);

    /**
     * 批量删除用户信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUserInfoByIds(String[] ids);

    /**
     * 根据用户名查询用户信息
     * 
     * @param name 用户名
     * @return 用户信息
     */
    public UserInfo selectUserInfoByName(String name);

    /**
     * 根据邮箱查询用户信息
     * 
     * @param email 邮箱
     * @return 用户信息
     */
    public UserInfo selectUserInfoByEmail(String email);

    /**
     * 检查用户名是否唯一
     * 
     * @param name 用户名
     * @return 结果
     */
    public int checkUserNameUnique(String name);

    /**
     * 检查邮箱是否唯一
     * 
     * @param email 邮箱
     * @return 结果
     */
    public int checkEmailUnique(String email);
}
