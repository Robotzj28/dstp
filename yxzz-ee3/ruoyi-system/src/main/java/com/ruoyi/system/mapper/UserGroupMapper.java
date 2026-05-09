package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.UserGroup;

/**
 * 用户分组Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-18
 */
public interface UserGroupMapper 
{
    /**
     * 查询用户分组
     * 
     * @param id 用户分组主键
     * @return 用户分组
     */
    public UserGroup selectUserGroupById(Long id);

    /**
     * 查询用户分组列表
     * 
     * @param userGroup 用户分组
     * @return 用户分组集合
     */
    public List<UserGroup> selectUserGroupList(UserGroup userGroup);

    /**
     * 根据用户ID查询分组列表
     * 
     * @param userId 用户ID
     * @return 用户分组集合
     */
    public List<UserGroup> selectUserGroupsByUserId(Long userId);

    /**
     * 检查分组名称是否存在
     * 
     * @param userId 用户ID
     * @param groupName 分组名称
     * @return 结果
     */
    public UserGroup checkGroupNameUnique(Long userId, String groupName);

    /**
     * 新增用户分组
     * 
     * @param userGroup 用户分组
     * @return 结果
     */
    public int insertUserGroup(UserGroup userGroup);

    /**
     * 修改用户分组
     * 
     * @param userGroup 用户分组
     * @return 结果
     */
    public int updateUserGroup(UserGroup userGroup);

    /**
     * 删除用户分组
     * 
     * @param id 用户分组主键
     * @return 结果
     */
    public int deleteUserGroupById(Long id);

    /**
     * 批量删除用户分组
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUserGroupByIds(Long[] ids);

    /**
     * 更新分组成员数量
     * 
     * @param groupId 分组ID
     * @return 结果
     */
    public int updateGroupMemberCount(Long groupId);
}
