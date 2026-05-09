package com.ruoyi.dev.service.project;

import com.ruoyi.dev.domain.ProjectContractInfo;
import com.ruoyi.dev.domain.vo.ContractTemplateVO;

import java.util.List;
import java.util.Map;

/**
 * 项目合同信息Service接口
 *
 * @author yxzz
 */
public interface IProjectContractInfoService {

    /**
     * 获取项目合同信息
     *
     * @param applicationId 立项申请ID
     * @return 合同信息
     */
    ProjectContractInfo getContractInfoByApplicationId(Long applicationId);

    /**
     * 保存或更新项目合同信息
     *
     * @param contractInfo 合同信息
     * @return 结果
     */
    Map<String, Object> saveOrUpdateContractInfo(ProjectContractInfo contractInfo);
    
    /**
     * 获取合同模板列表
     *
     * @return 合同模板列表
     */
    List<ContractTemplateVO> getContractTemplates();
    
    /**
     * 删除合同文件关联
     *
     * @param fileId 文件ID
     * @return 结果
     */
    boolean deleteContractFile(String fileId);
}