package com.ruoyi.dev.mapper;

import java.util.List;
import java.util.Map;
import com.ruoyi.dev.domain.Project;
import org.apache.ibatis.annotations.Param;

/**
 * 项目Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-15
 */
public interface ProjectMapper 
{
    /**
     * 查询项目
     * 
     * @param id 项目主键
     * @return 项目
     */
    public Project selectProjectById(Long id);

    /**
     * 查询项目列表
     * 
     * @param project 项目
     * @return 项目集合
     */
    public List<Project> selectProjectList(Project project);

    /**
     * 根据参数查询项目列表
     * 
     * @param project 项目基础信息
     * @param params 查询参数
     * @return 项目集合
     */
    public List<Project> selectProjectListWithParams(@Param("project") Project project, @Param("params") Map<String, Object> params);

    /**
     * 新增项目
     * 
     * @param project 项目
     * @return 结果
     */
    public int insertProject(Project project);

    /**
     * 修改项目
     * 
     * @param project 项目
     * @return 结果
     */
    public int updateProject(Project project);

    /**
     * 删除项目
     * 
     * @param id 项目主键
     * @return 结果
     */
    public int deleteProjectById(Long id);

    /**
     * 批量删除项目
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProjectByIds(Long[] ids);

    /**
     * 根据创建者ID查询项目列表
     * 
     * @param creatorId 创建者ID
     * @return 项目集合
     */
    public List<Project> selectProjectsByCreatorId(@Param("creatorId") Long creatorId);

    /**
     * 根据关键词搜索项目
     * 
     * @param keyword 关键词
     * @return 项目集合
     */
    public List<Project> selectProjectListByKeyword(@Param("keyword") String keyword);

    /**
     * 根据状态查询项目列表
     * 
     * @param status 项目状态
     * @return 项目集合
     */
    public List<Project> selectProjectListByStatus(@Param("status") String status);

    /**
     * 根据应用类型查询项目列表
     * 
     * @param appType 应用类型
     * @return 项目集合
     */
    public List<Project> selectProjectListByAppType(@Param("appType") String appType);

    /**
     * 根据标签查询项目列表
     * 
     * @param tagIds 标签ID数组
     * @return 项目集合
     */
    public List<Project> selectProjectListByTags(@Param("tagIds") Long[] tagIds);

    /**
     * 统计项目总数
     * 
     * @return 项目总数
     */
    public int countProjects();

    /**
     * 统计用户创建的项目数
     * 
     * @param creatorId 创建者ID
     * @return 项目数
     */
    public int countProjectsByCreatorId(@Param("creatorId") Long creatorId);

    /**
     * 根据标签搜索项目
     * 
     * @param tagIds 标签ID数组
     * @param keyword 关键词
     * @return 项目集合
     */
    public List<Project> searchProjectsByTags(@Param("tagIds") Long[] tagIds, @Param("keyword") String keyword);

    /**
     * 更新项目访问次数
     * 
     * @param id 项目ID
     * @return 结果
     */
    public int updateViewCount(@Param("id") Long id);

    /**
     * 查询我创建的项目列表
     * 
     * @param userId 用户ID
     * @param name 项目名称
     * @param status 项目状态
     * @return 项目集合
     */
    public List<Project> selectMyCreatedProjects(@Param("userId") Long userId, @Param("name") String name, @Param("status") String status);

    /**
     * 查询我关注的项目列表
     * 
     * @param userId 用户ID
     * @param name 项目名称
     * @param status 项目状态
     * @return 项目集合
     */
    public List<Project> selectMyFollowedProjects(@Param("userId") Long userId, @Param("name") String name, @Param("status") String status);

    /**
     * 查询分享给我的项目列表
     * 
     * @param userId 用户ID
     * @param name 项目名称
     * @param status 项目状态
     * @return 项目集合
     */
    public List<Project> selectSharedToMeProjects(@Param("userId") Long userId, @Param("name") String name, @Param("status") String status);
} 