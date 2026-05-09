package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.UserGroupMember;

/**
 * 分组成员关系Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-18
 */
public interface UserGroupMemberMapper 
{
    /**
     * 查询分组成员关系
     * 
     * @param id 分组成员关系主键
     * @return 分组成员关系
     */
    public UserGroupMember selectUserGroupMemberById(Long id);

    /**
     * 查询分组成员关系列表
     * 
     * @param userGroupMember 分组成员关系
     * @return 分组成员关系集合
     */
    public List<UserGroupMember> selectUserGroupMemberList(UserGroupMember userGroupMember);

    /**
     * 根据分组ID查询成员列表（包含用户信息）
     * 
     * @param groupId 分组ID
     * @return 分组成员集合
     */
    public List<UserGroupMember> selectMembersByGroupId(Long groupId);

    /**
     * 检查用户是否已在分组中
     * 
     * @param groupId 分组ID
     * @param memberUserId 成员用户ID
     * @return 分组成员关系
     */
    public UserGroupMember checkMemberExists(Long groupId, Long memberUserId);

    /**
     * 统计分组成员数量
     * 
     * @param groupId 分组ID
     * @return 成员数量
     */
    public int countMembersByGroupId(Long groupId);

    /**
     * 新增分组成员关系
     * 
     * @param userGroupMember 分组成员关系
     * @return 结果
     */
    public int insertUserGroupMember(UserGroupMember userGroupMember);

    /**
     * 修改分组成员关系
     * 
     * @param userGroupMember 分组成员关系
     * @return 结果
     */
    public int updateUserGroupMember(UserGroupMember userGroupMember);

    /**
     * 删除分组成员关系
     * 
     * @param id 分组成员关系主键
     * @return 结果
     */
    public int deleteUserGroupMemberById(Long id);

    /**
     * 根据分组ID和成员ID删除关系
     * 
     * @param groupId 分组ID
     * @param memberUserId 成员用户ID
     * @return 结果
     */
    public int deleteUserGroupMemberByGroupAndUser(Long groupId, Long memberUserId);

    /**
     * 根据分组ID删除所有成员
     * 
     * @param groupId 分组ID
     * @return 结果
     */
    public int deleteUserGroupMembersByGroupId(Long groupId);

    /**
     * 批量删除分组成员关系
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUserGroupMemberByIds(Long[] ids);
}
