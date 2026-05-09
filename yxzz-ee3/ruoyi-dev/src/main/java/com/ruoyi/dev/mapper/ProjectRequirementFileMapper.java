package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectRequirementFile;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 立项申请需求文件Mapper接口
 *
 * @author yxzz
 */
@Repository
public interface ProjectRequirementFileMapper {

    /**
     * 根据立项申请ID查询需求文件列表
     *
     * @param applicationId 立项申请ID
     * @return 需求文件列表
     */
    List<ProjectRequirementFile> selectRequirementFilesByApplicationId(Long applicationId);

    /**
     * 批量新增需求文件
     *
     * @param requirementFiles 需求文件列表
     * @return 结果
     */
    int batchInsertRequirementFiles(List<ProjectRequirementFile> requirementFiles);

    /**
     * 根据立项申请ID删除需求文件
     *
     * @param applicationId 立项申请ID
     * @return 结果
     */
    int deleteRequirementFilesByApplicationId(Long applicationId);

    /**
     * 根据ID查询立项申请需求文件
     *
     * @param id 立项申请需求文件ID
     * @return 立项申请需求文件
     */
    ProjectRequirementFile selectById(Long id);

    /**
     * 新增立项申请需求文件
     *
     * @param requirementFile 立项申请需求文件
     * @return 结果
     */
    int insert(ProjectRequirementFile requirementFile);

    /**
     * 修改立项申请需求文件
     *
     * @param requirementFile 立项申请需求文件
     * @return 结果
     */
    int updateById(ProjectRequirementFile requirementFile);

    /**
     * 删除立项申请需求文件
     *
     * @param id 立项申请需求文件ID
     * @return 结果
     */
    int deleteById(Long id);
}