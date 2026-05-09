package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectContractFile;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 合同文件Mapper接口
 *
 * @author yxzz
 */
@Mapper
public interface ProjectContractFileMapper {
    /**
     * 新增合同文件
     */
    int insert(ProjectContractFile file);

    /**
     * 根据文件ID更新合同文件信息
     */
    int updateByFileId(ProjectContractFile file);
    
    /**
     * 根据ID更新合同文件信息
     */
    int updateById(ProjectContractFile file);
    
    /**
     * 根据合同ID查询文件列表
     */
    List<ProjectContractFile> selectByContractId(@Param("contractId") Long contractId);
    
    /**
     * 根据文件ID查询合同文件
     */
    ProjectContractFile selectByFileId(@Param("fileId") String fileId);
    
    /**
     * 根据合同ID删除所有文件
     */
    int deleteByContractId(@Param("contractId") Long contractId);
    
    /**
     * 检查文件是否已存在
     */
    int checkFileExists(@Param("contractId") Long contractId, @Param("fileId") String fileId);
}