package com.ruoyi.dev.service.project;

import com.ruoyi.dev.domain.ContractForm;
import com.ruoyi.dev.domain.ProjectFile;

import java.util.List;
import java.util.Map;

/**
 * 项目执行计划Service接口
 *
 * @author yxzz
 */
public interface IProjectExecutionService {
    /**
     * 获取项目列表
     *
     * @param keyword 关键词
     * @param status 状态
     * @return 项目列表
     */
    List<Map<String, Object>> listProjects(String keyword, String status);

    /**
     * 获取项目详情
     *
     * @param projectId 项目ID
     * @return 项目详情
     */
    Map<String, Object> getProjectDetail(Long projectId);

    /**
     * 获取合同文件列表
     *
     * @param projectId 项目ID
     * @return 合同文件列表
     */
    List<ProjectFile> listContractFiles(Long projectId);

    /**
     * 上传合同文件
     *
     * @param projectId  项目ID
     * @param fileName   文件名
     * @param uploadTime 上传时间
     * @param userFileId 用户文件ID
     */
    void uploadContractFile(Long projectId, String fileName, String uploadTime, String userFileId);

    /**
     * 删除合同文件
     *
     * @param projectId  项目ID
     * @param userFileId 用户文件ID
     */
    void deleteContractFile(Long projectId, String userFileId);

    /**
     * 获取合同文件
     *
     * @param projectId 项目ID
     * @param fileId 文件ID
     * @return 文件字节数组
     */
    byte[] getContractFile(Long projectId, String fileId);

    /**
     * 获取需求清单文件列表
     *
     * @param projectId 项目ID
     * @return 需求清单文件列表
     */
    List<ProjectFile> listRequirementFiles(Long projectId);

    /**
     * 获取需求清单文件
     *
     * @param projectId 项目ID
     * @param fileId 文件ID
     * @return 文件字节数组
     */
    byte[] getRequirementFile(Long projectId, String fileId);

    /**
     * 保存合同信息
     *
     * @param projectId 项目ID
     * @param contractForm 合同表单
     * @return 是否成功
     */
    boolean saveContract(Long projectId, ContractForm contractForm);
}