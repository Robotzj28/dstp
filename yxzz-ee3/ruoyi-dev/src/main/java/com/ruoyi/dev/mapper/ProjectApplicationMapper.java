package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectApplication;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 立项申请Mapper接口
 *
 * @author yxzz
 */
@Mapper
@Repository
public interface ProjectApplicationMapper {

    /**
     * 查询立项申请详情，包含需求文件
     *
     * @param id 立项申请ID
     * @return 立项申请信息
     */
    ProjectApplication selectProjectApplicationById(Long id);

    /**
     * 查询立项申请列表
     *
     * @param projectApplication 立项申请信息
     * @return 立项申请集合
     */
    List<ProjectApplication> selectProjectApplicationList(@Param("app") ProjectApplication projectApplication);



    /**
     * 查询立项申请列表
     *
     * @param projectApplication 立项申请信息
     * @return 立项申请集合
     */
    List<ProjectApplication> selectList(ProjectApplication projectApplication);

    /**
     * 新增立项申请
     *
     * @param projectApplication 立项申请信息
     * @return 结果
     */
    int insert(ProjectApplication projectApplication);

    /**
     * 修改立项申请
     *
     * @param projectApplication 立项申请信息
     * @return 结果
     */
    int updateById(ProjectApplication projectApplication);

    /**
     * 删除立项申请
     *
     * @param id 立项申请ID
     * @return 结果
     */
    int deleteById(Long id);

    /**
     * 根据ID查询立项申请
     *
     * @param id 立项申请ID
     * @return 立项申请信息
     */
    ProjectApplication selectById(Long id);
}