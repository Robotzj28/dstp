package com.ruoyi.dev.mapper;

import java.util.List;
import com.ruoyi.dev.domain.ProjectMember;
import org.apache.ibatis.annotations.Param;

/**
 * 项目成员Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-15
 */
public interface ProjectMemberMapper 
{
    /**
     * 查询项目成员
     * 
     * @param id 项目成员主键
     * @return 项目成员
     */
    public ProjectMember selectProjectMemberById(Long id);

    /**
     * 查询项目成员列表
     * 
     * @param projectMember 项目成员
     * @return 项目成员集合
     */
    public List<ProjectMember> selectProjectMemberList(ProjectMember projectMember);

    /**
     * 新增项目成员
     * 
     * @param projectMember 项目成员
     * @return 结果
     */
    public int insertProjectMember(ProjectMember projectMember);

    /**
     * 修改项目成员
     * 
     * @param projectMember 项目成员
     * @return 结果
     */
    public int updateProjectMember(ProjectMember projectMember);

    /**
     * 删除项目成员
     * 
     * @param id 项目成员主键
     * @return 结果
     */
    public int deleteProjectMemberById(Long id);

    /**
     * 批量删除项目成员
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProjectMemberByIds(Long[] ids);

    /**
     * 根据项目ID查询成员列表
     * 
     * @param projectId 项目ID
     * @return 成员集合
     */
    public List<ProjectMember> selectMembersByProjectId(@Param("projectId") Long projectId);

    /**
     * 根据用户ID查询项目成员信息
     * 
     * @param userId 用户ID
     * @return 项目成员集合
     */
    public List<ProjectMember> selectMembersByUserId(@Param("userId") Long userId);

    /**
     * 根据项目ID和用户ID查询成员信息
     * 
     * @param projectId 项目ID
     * @param userId 用户ID
     * @return 项目成员
     */
    public ProjectMember selectMemberByProjectIdAndUserId(@Param("projectId") Long projectId, @Param("userId") Long userId);

    /**
     * 根据项目ID和角色查询成员列表
     * 
     * @param projectId 项目ID
     * @param role 角色
     * @return 成员集合
     */
    public List<ProjectMember> selectMembersByProjectIdAndRole(@Param("projectId") Long projectId, @Param("role") String role);

    /**
     * 检查用户是否为项目成员
     * 
     * @param projectId 项目ID
     * @param userId 用户ID
     * @return 结果
     */
    public int checkMemberExists(@Param("projectId") Long projectId, @Param("userId") Long userId);

    /**
     * 统计项目成员数量
     * 
     * @param projectId 项目ID
     * @return 成员数量
     */
    public int countMembersByProjectId(@Param("projectId") Long projectId);

    /**
     * 根据项目ID删除所有成员
     * 
     * @param projectId 项目ID
     * @return 结果
     */
    public int deleteByProjectId(@Param("projectId") Long projectId);

    /**
     * 根据项目ID和用户ID删除成员
     * 
     * @param projectId 项目ID
     * @param userId 用户ID
     * @return 结果
     */
    public int deleteByProjectIdAndUserId(@Param("projectId") Long projectId, @Param("userId") Long userId);

    /**
     * 批量插入项目成员
     * 
     * @param members 项目成员集合
     * @return 结果
     */
    public int batchInsertProjectMember(List<ProjectMember> members);

    /**
     * 更新成员角色
     * 
     * @param projectId 项目ID
     * @param userId 用户ID
     * @param role 新角色
     * @return 结果
     */
    public int updateMemberRole(@Param("projectId") Long projectId, @Param("userId") Long userId, @Param("role") String role);
} 