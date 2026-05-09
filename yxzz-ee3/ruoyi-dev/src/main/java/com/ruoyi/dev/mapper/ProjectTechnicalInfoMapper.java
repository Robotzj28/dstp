package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectTechnicalInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 项目技术要求Mapper接口
 *
 * @author yxzz
 */
@Mapper
public interface ProjectTechnicalInfoMapper {
    /**
     * 查询项目技术要求
     *
     * @param id 项目技术要求主键
     * @return 项目技术要求
     */
    public ProjectTechnicalInfo selectProjectTechnicalInfoById(Long id);

    /**
     * 根据立项申请ID查询项目技术要求
     *
     * @param applicationId 立项申请ID
     * @return 项目技术要求
     */
    public ProjectTechnicalInfo selectProjectTechnicalInfoByApplicationId(Long applicationId);

    /**
     * 查询项目技术要求列表
     *
     * @param projectTechnicalInfo 项目技术要求
     * @return 项目技术要求集合
     */
    public List<ProjectTechnicalInfo> selectProjectTechnicalInfoList(ProjectTechnicalInfo projectTechnicalInfo);

    /**
     * 新增项目技术要求
     *
     * @param projectTechnicalInfo 项目技术要求
     * @return 结果
     */
    public int insertProjectTechnicalInfo(ProjectTechnicalInfo projectTechnicalInfo);

    /**
     * 修改项目技术要求
     *
     * @param projectTechnicalInfo 项目技术要求
     * @return 结果
     */
    public int updateProjectTechnicalInfo(ProjectTechnicalInfo projectTechnicalInfo);

    /**
     * 删除项目技术要求
     *
     * @param id 项目技术要求主键
     * @return 结果
     */
    public int deleteProjectTechnicalInfoById(Long id);

    /**
     * 批量删除项目技术要求
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProjectTechnicalInfoByIds(Long[] ids);
}