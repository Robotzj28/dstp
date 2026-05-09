package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectMilestone;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 项目实施计划Mapper接口
 *
 * @author yxzz
 */
@Mapper
public interface ProjectMilestoneMapper {
    
    /**
     * 根据进度计划ID查询里程碑列表
     */
    List<ProjectMilestone> selectByMilestoneInfoId(@Param("milestoneInfoId") Long milestoneInfoId);
    
    /**
     * 新增里程碑
     */
    int insert(ProjectMilestone projectMilestone);
    
    /**
     * 根据进度计划ID删除里程碑
     */
    int deleteByMilestoneInfoId(@Param("milestoneInfoId") Long milestoneInfoId);
}