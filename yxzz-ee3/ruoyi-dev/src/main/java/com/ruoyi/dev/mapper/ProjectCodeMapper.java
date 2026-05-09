package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectCode;
import java.util.List;
import org.apache.ibatis.annotations.Param;

/**
 * 项目代码Mapper接口
 */
public interface ProjectCodeMapper {
    /**
     * 查询项目代码列表（支持条件过滤）
     */
    List<ProjectCode> selectProjectCodeList(ProjectCode projectCode);

    /**
     * 根据ID查询项目代码详情
     */
    ProjectCode selectProjectCodeById(Long id);

    /**
     * 新增项目代码
     */
    int insertProjectCode(ProjectCode projectCode);

    /**
     * 修改项目代码
     */
    int updateProjectCode(ProjectCode projectCode);

    /**
     * 删除项目代码（物理删除）
     */
    int deleteProjectCodeById(Long id);

    /**
     * 批量删除项目代码（物理删除）
     */
    int deleteProjectCodeByIds(Long[] ids);

    /**
     * 统计同一项目下指定文件名的记录数（精确匹配，未删除）
     */
    int countByProjectIdAndFileName(@Param("projectId") Long projectId, @Param("fileName") String fileName);
}