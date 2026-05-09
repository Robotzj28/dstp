package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectMilestoneInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 项目进度计划Mapper接口
 *
 * @author yxzz
 */
@Mapper
public interface ProjectMilestoneInfoMapper {
    
    /**
     * 根据立项申请ID查询进度计划信息
     */
    ProjectMilestoneInfo selectByApplicationId(@Param("applicationId") Long applicationId);
    
    /**
     * 新增进度计划信息
     */
    int insert(ProjectMilestoneInfo projectMilestoneInfo);
    
    /**
     * 根据ID更新进度计划信息
     */
    int updateById(ProjectMilestoneInfo projectMilestoneInfo);
}