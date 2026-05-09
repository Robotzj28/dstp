package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectPaymentInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 项目回款条件Mapper接口
 *
 * @author yxzz
 */
@Mapper
public interface ProjectPaymentInfoMapper {
    /**
     * 根据ID查询项目回款条件
     *
     * @param id 项目回款条件ID
     * @return 项目回款条件
     */
    public ProjectPaymentInfo selectById(Long id);

    /**
     * 查询项目回款条件列表
     *
     * @param projectPaymentInfo 项目回款条件
     * @return 项目回款条件集合
     */
    public List<ProjectPaymentInfo> selectList(ProjectPaymentInfo projectPaymentInfo);

    /**
     * 新增项目回款条件
     *
     * @param projectPaymentInfo 项目回款条件
     * @return 结果
     */
    public int insert(ProjectPaymentInfo projectPaymentInfo);

    /**
     * 修改项目回款条件
     *
     * @param projectPaymentInfo 项目回款条件
     * @return 结果
     */
    public int updateById(ProjectPaymentInfo projectPaymentInfo);

    /**
     * 删除项目回款条件
     *
     * @param id 项目回款条件ID
     * @return 结果
     */
    public int deleteById(Long id);
}