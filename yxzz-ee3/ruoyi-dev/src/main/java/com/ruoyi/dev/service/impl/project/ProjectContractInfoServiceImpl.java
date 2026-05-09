package com.ruoyi.dev.service.impl.project;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.domain.ProjectContractFile;
import com.ruoyi.dev.domain.ProjectContractInfo;
import com.ruoyi.dev.domain.ProjectContractParty;
import com.ruoyi.dev.domain.vo.ContractTemplateVO;
import com.ruoyi.dev.mapper.ProjectContractFileMapper;
import com.ruoyi.dev.mapper.ProjectContractInfoMapper;
import com.ruoyi.dev.mapper.ProjectContractPartyMapper;
import com.ruoyi.dev.service.project.IProjectContractInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 项目合同信息Service业务层处理
 *
 * @author yxzz
 */
@Service
public class ProjectContractInfoServiceImpl implements IProjectContractInfoService {

    @Autowired
    private ProjectContractInfoMapper projectContractInfoMapper;

    @Autowired
    private ProjectContractPartyMapper projectContractPartyMapper;

    @Autowired
    private ProjectContractFileMapper projectContractFileMapper;

    /**
     * 获取项目合同信息
     *
     * @param applicationId 立项申请ID
     * @return 合同信息
     */
    @Override
    public ProjectContractInfo getContractInfoByApplicationId(Long applicationId) {
        // 查询合同信息
        List<ProjectContractInfo> contractInfoList = projectContractInfoMapper.selectByApplicationId(applicationId);
        ProjectContractInfo contractInfo = contractInfoList.isEmpty() ? null : contractInfoList.get(0);
        
        if (contractInfo != null) {
            // 查询合同文件列表
            List<ProjectContractFile> files = projectContractFileMapper.selectByContractId(contractInfo.getId());
            contractInfo.setFiles(files);
            
            // 查询甲方和乙方信息
            List<ProjectContractParty> parties = projectContractPartyMapper.selectByContractId(contractInfo.getId());
            
            for (ProjectContractParty party : parties) {
                if ("A".equals(party.getPartyType())) {
                    contractInfo.setPartyA(party);
                } else if ("B".equals(party.getPartyType())) {
                    contractInfo.setPartyB(party);
                }
            }
        }
        
        return contractInfo;
    }

    /**
     * 保存或更新项目合同信息
     *
     * @param contractInfo 合同信息
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> saveOrUpdateContractInfo(ProjectContractInfo contractInfo) {
        Map<String, Object> result = new HashMap<>();
        
        // 查询是否已存在
        ProjectContractInfo existingInfo = getContractInfoByApplicationId(contractInfo.getApplicationId());
        
        if (existingInfo != null) {
            // 更新合同基本信息
            existingInfo.setName(contractInfo.getName());
            existingInfo.setContractNo(contractInfo.getContractNo());
            existingInfo.setType(contractInfo.getType());
            existingInfo.setAmount(contractInfo.getAmount());
            existingInfo.setSoftwareAmount(contractInfo.getSoftwareAmount());
            existingInfo.setSignDate(contractInfo.getSignDate());
            existingInfo.setDuration(contractInfo.getDuration());
            existingInfo.setDurationUnit(contractInfo.getDurationUnit());
            existingInfo.setSummary(contractInfo.getSummary());
            existingInfo.setTemplateId(contractInfo.getTemplateId());
            existingInfo.setUpdateBy(SecurityUtils.getUsername());
            existingInfo.setUpdateUserId(SecurityUtils.getUserId().toString());
            existingInfo.setUpdateTime(DateUtils.getNowDate());
            
            projectContractInfoMapper.updateById(existingInfo);
            
            // 删除原有签约方信息
            projectContractPartyMapper.deleteByContractId(existingInfo.getId());
            
            // 保存甲方信息
            if (contractInfo.getPartyA() != null) {
                ProjectContractParty partyA = contractInfo.getPartyA();
                partyA.setContractId(existingInfo.getId());
                partyA.setPartyType("A");
                partyA.setCreateTime(DateUtils.getNowDate());
                partyA.setUpdateTime(DateUtils.getNowDate());
                partyA.setDelFlag("0");
                projectContractPartyMapper.insert(partyA);
            }
            
            // 保存乙方信息
            if (contractInfo.getPartyB() != null) {
                ProjectContractParty partyB = contractInfo.getPartyB();
                partyB.setContractId(existingInfo.getId());
                partyB.setPartyType("B");
                partyB.setCreateTime(DateUtils.getNowDate());
                partyB.setUpdateTime(DateUtils.getNowDate());
                partyB.setDelFlag("0");
                projectContractPartyMapper.insert(partyB);
            }
            
            // 保存新的合同文件
            if (contractInfo.getFiles() != null && !contractInfo.getFiles().isEmpty()) {
                for (ProjectContractFile file : contractInfo.getFiles()) {
                    // 检查文件是否已存在
                    if (projectContractFileMapper.checkFileExists(existingInfo.getId(), file.getFileId()) == 0) {
                        file.setContractId(existingInfo.getId());
                        file.setCreateTime(DateUtils.getNowDate());
                        file.setDelFlag("0");
                        projectContractFileMapper.insert(file);
                    }
                }
            }
            
            result.put("id", existingInfo.getId());
            result.put("applicationId", existingInfo.getApplicationId());
        } else {
            // 新增合同基本信息
            contractInfo.setCreateBy(SecurityUtils.getUsername());
            contractInfo.setCreateUserId(SecurityUtils.getUserId().toString());
            contractInfo.setCreateTime(DateUtils.getNowDate());
            contractInfo.setUpdateBy(SecurityUtils.getUsername());
            contractInfo.setUpdateUserId(SecurityUtils.getUserId().toString());
            contractInfo.setUpdateTime(DateUtils.getNowDate());
            contractInfo.setDelFlag("0");
            
            projectContractInfoMapper.insert(contractInfo);
            
            // 保存甲方信息
            if (contractInfo.getPartyA() != null) {
                ProjectContractParty partyA = contractInfo.getPartyA();
                partyA.setContractId(contractInfo.getId());
                partyA.setPartyType("A");
                partyA.setCreateTime(DateUtils.getNowDate());
                partyA.setUpdateTime(DateUtils.getNowDate());
                partyA.setDelFlag("0");
                projectContractPartyMapper.insert(partyA);
            }
            
            // 保存乙方信息
            if (contractInfo.getPartyB() != null) {
                ProjectContractParty partyB = contractInfo.getPartyB();
                partyB.setContractId(contractInfo.getId());
                partyB.setPartyType("B");
                partyB.setCreateTime(DateUtils.getNowDate());
                partyB.setUpdateTime(DateUtils.getNowDate());
                partyB.setDelFlag("0");
                projectContractPartyMapper.insert(partyB);
            }
            
            // 保存合同文件
            if (contractInfo.getFiles() != null && !contractInfo.getFiles().isEmpty()) {
                for (ProjectContractFile file : contractInfo.getFiles()) {
                    file.setContractId(contractInfo.getId());
                    file.setCreateTime(DateUtils.getNowDate());
                    file.setDelFlag("0");
                    projectContractFileMapper.insert(file);
                }
            }
            
            result.put("id", contractInfo.getId());
            result.put("applicationId", contractInfo.getApplicationId());
        }
        
        return result;
    }

    /**
     * 获取合同模板列表
     *
     * @return 合同模板列表
     */
    @Override
    public List<ContractTemplateVO> getContractTemplates() {
        // 这里可以从数据库或配置文件中获取模板列表
        // 示例数据
        List<ContractTemplateVO> templates = new ArrayList<>();
        
        ContractTemplateVO template1 = new ContractTemplateVO();
        template1.setId("1");
        template1.setName("软件开发合同（标准版）");
        template1.setDescription("适用于常规软件定制开发项目，包含需求分析、设计、开发、测试、部署和维护等内容。");
        template1.setUrl("http://file-server.example.com/templates/software_dev_standard.docx");
        templates.add(template1);
        
        ContractTemplateVO template2 = new ContractTemplateVO();
        template2.setId("2");
        template2.setName("技术服务合同（咨询版）");
        template2.setDescription("适用于IT技术咨询、培训等服务类项目，不包含具体的软件开发内容。");
        template2.setUrl("http://file-server.example.com/templates/tech_service_consulting.docx");
        templates.add(template2);
        
        ContractTemplateVO template3 = new ContractTemplateVO();
        template3.setId("3");
        template3.setName("系统集成合同（综合版）");
        template3.setDescription("适用于包含软硬件采购、实施、培训等在内的综合性系统集成项目。");
        template3.setUrl("http://file-server.example.com/templates/system_integration.docx");
        templates.add(template3);
        
        return templates;
    }

    /**
     * 删除合同文件关联
     *
     * @param fileId 文件ID
     * @return 结果
     */
    @Override
    public boolean deleteContractFile(String fileId) {
        ProjectContractFile file = projectContractFileMapper.selectByFileId(fileId);
        if (file != null) {
            file.setDelFlag("2");
            return projectContractFileMapper.updateById(file) > 0;
        }
        
        return false;
    }
}