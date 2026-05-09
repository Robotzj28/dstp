package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectContractInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 项目合同信息Mapper接口
 *
 * @author yxzz
 */
@Mapper
public interface ProjectContractInfoMapper {
    
    /**
     * 根据ID查询项目合同信息
     *
     * @param id 项目合同ID
     * @return 项目合同信息
     */
    ProjectContractInfo selectById(Long id);
    
    /**
     * 查询项目合同信息列表
     *
     * @param projectContractInfo 项目合同信息
     * @return 项目合同信息集合
     */
    List<ProjectContractInfo> selectList(ProjectContractInfo projectContractInfo);
    
    /**
     * 根据立项申请ID查询合同信息
     *
     * @param applicationId 立项申请ID
     * @return 合同信息列表
     */
    List<ProjectContractInfo> selectByApplicationId(@Param("applicationId") Long applicationId);
    
    /**
     * 查询项目合同数量
     *
     * @param projectContractInfo 项目合同信息
     * @return 结果
     */
    Integer selectCount(ProjectContractInfo projectContractInfo);
    
    /**
     * 新增项目合同信息
     *
     * @param projectContractInfo 项目合同信息
     * @return 结果
     */
    int insert(ProjectContractInfo projectContractInfo);
    
    /**
     * 修改项目合同信息
     *
     * @param projectContractInfo 项目合同信息
     * @return 结果
     */
    int updateById(ProjectContractInfo projectContractInfo);
    
    /**
     * 删除项目合同信息
     *
     * @param id 项目合同ID
     * @return 结果
     */
    int deleteById(Long id);
    
    /**
     * 根据立项申请ID查询合同信息
     *
     * @param applicationId 立项申请ID
     * @return 合同信息
     */
    ProjectContractInfo getContractInfoByApplicationId(Long applicationId);
}