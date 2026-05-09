package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectPaymentStage;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

/**
 * 项目回款阶段Mapper接口
 *
 * @author yxzz
 */
@Mapper
public interface ProjectPaymentStageMapper {

    /**
     * 根据ID查询项目回款阶段
     * 
     * @param id 项目回款阶段ID
     * @return 项目回款阶段
     */
    public ProjectPaymentStage selectById(Long id);

    /**
     * 查询项目回款阶段列表
     * 
     * @param projectPaymentStage 项目回款阶段
     * @return 项目回款阶段集合
     */
    public List<ProjectPaymentStage> selectList(ProjectPaymentStage projectPaymentStage);

    /**
     * 新增项目回款阶段
     * 
     * @param projectPaymentStage 项目回款阶段
     * @return 结果
     */
    public int insert(ProjectPaymentStage projectPaymentStage);

    /**
     * 修改项目回款阶段
     * 
     * @param projectPaymentStage 项目回款阶段
     * @return 结果
     */
    public int updateById(ProjectPaymentStage projectPaymentStage);

    /**
     * 删除项目回款阶段
     * 
     * @param id 项目回款阶段ID
     * @return 结果
     */
    public int deleteById(Long id);
}