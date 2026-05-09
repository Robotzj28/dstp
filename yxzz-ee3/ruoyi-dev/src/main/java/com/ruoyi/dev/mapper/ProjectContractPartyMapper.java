package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectContractParty;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 合同签约方Mapper接口
 *
 * @author yxzz
 */
@Mapper
public interface ProjectContractPartyMapper {
    
    /**
     * 新增合同签约方
     */
    int insert(ProjectContractParty projectContractParty);
    
    /**
     * 根据合同ID查询签约方列表
     */
    List<ProjectContractParty> selectByContractId(@Param("contractId") Long contractId);
    
    /**
     * 根据合同ID删除签约方
     */
    int deleteByContractId(@Param("contractId") Long contractId);
}