package com.ruoyi.dev.service.impl.project;


import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.file.FileTypeUtils;
import com.ruoyi.dev.domain.*;
import com.ruoyi.dev.mapper.ProjectContractFileMapper;
import com.ruoyi.dev.service.project.IProjectContractInfoService;
import com.ruoyi.dev.service.project.IProjectExecutionService;
import com.ruoyi.dev.service.project.IProjectMilestoneInfoService;
import com.ruoyi.dev.service.project.IProjectPaymentInfoService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;

/**
 * 项目执行计划Service实现
 *
 * @author yxzz
 */
@Service
public class ProjectExecutionServiceImpl implements IProjectExecutionService {

    @Autowired
    private IProjectContractInfoService projectContractInfoService;

    @Autowired
    private IProjectPaymentInfoService projectPaymentInfoService;

    @Autowired
    private IProjectMilestoneInfoService projectMilestoneInfoService;

    @Autowired
    private ProjectContractFileMapper projectContractFileMapper;

    @Override
    public List<Map<String, Object>> listProjects(String keyword, String status) {
        // TODO: 实现从数据库查询项目列表
        List<Map<String, Object>> projects = new ArrayList<>();
        Map<String, Object> project = new HashMap<>();
        project.put("id", 1L);
        project.put("projectName", "示例项目");
        project.put("projectManager", "张三");
        project.put("organization", "示例单位");
        project.put("contactPerson", "李四");
        project.put("description", "这是一个示例项目");
        project.put("requirements", "示例需求");
        project.put("status", "未提交");
        projects.add(project);
        return projects;
    }

    @Override
    public Map<String, Object> getProjectDetail(Long projectId) {
        Map<String, Object> detail = new HashMap<>();
        detail.put("id", projectId);
        detail.put("projectName", "示例项目");
        
        // 获取合同信息
        ProjectContractInfo contractInfo = projectContractInfoService.getContractInfoByApplicationId(projectId);
        ContractForm contractForm = new ContractForm();
        if (contractInfo != null) {
            BeanUtils.copyProperties(contractInfo, contractForm);
            
            // 手动设置甲方信息
            if (contractInfo.getPartyA() != null) {
                ContractForm.ContractParty partyA = new ContractForm.ContractParty();
                partyA.setName(contractInfo.getPartyA().getName());
                partyA.setCreditCode(contractInfo.getPartyA().getCreditCode());
                partyA.setLegalRep(contractInfo.getPartyA().getLegalRep());
                partyA.setContact(contractInfo.getPartyA().getContact());
                partyA.setPhone(contractInfo.getPartyA().getPhone());
                partyA.setAddress(contractInfo.getPartyA().getAddress());
                contractForm.setPartyA(partyA);
            }
            
            // 手动设置乙方信息
            if (contractInfo.getPartyB() != null) {
                ContractForm.ContractParty partyB = new ContractForm.ContractParty();
                partyB.setName(contractInfo.getPartyB().getName());
                partyB.setCreditCode(contractInfo.getPartyB().getCreditCode());
                partyB.setLegalRep(contractInfo.getPartyB().getLegalRep());
                partyB.setContact(contractInfo.getPartyB().getContact());
                partyB.setPhone(contractInfo.getPartyB().getPhone());
                partyB.setAddress(contractInfo.getPartyB().getAddress());
                contractForm.setPartyB(partyB);
            }
            
            // 获取回款条件
            ProjectPaymentInfo paymentInfo = projectPaymentInfoService.getPaymentInfoByApplicationId(projectId);
            if (paymentInfo != null && paymentInfo.getStages() != null) {
                List<ContractForm.PaymentTerm> paymentTerms = new ArrayList<>();
                for (ProjectPaymentStage stage : paymentInfo.getStages()) {
                    ContractForm.PaymentTerm term = new ContractForm.PaymentTerm();
                    term.setStage(stage.getName());
                    term.setPercentage(stage.getPercentage().doubleValue());
                    term.setAmount(stage.getAmount().doubleValue());
                    term.setCondition(stage.getStatusCondition());
                    paymentTerms.add(term);
                }
                contractForm.setPaymentTerms(paymentTerms);
            }
            
            // 获取里程碑计划
            ProjectMilestoneInfo milestoneInfo = projectMilestoneInfoService.getMilestoneInfoByApplicationId(projectId);
            if (milestoneInfo != null && milestoneInfo.getMilestones() != null) {
                List<ContractForm.Milestone> milestones = new ArrayList<>();
                for (ProjectMilestone ms : milestoneInfo.getMilestones()) {
                    ContractForm.Milestone milestone = new ContractForm.Milestone();
                    milestone.setName(ms.getName());
                    milestone.setPlannedDate(ms.getPlanDate());
                    milestone.setDeliverables(ms.getDeliverable());
                    milestones.add(milestone);
                }
                contractForm.setMilestones(milestones);
            }
            
            detail.put("contractForm", contractForm);
        } else {
            detail.put("contractForm", new ContractForm());
        }
        
        return detail;
    }

    @Override
    public List<ProjectFile> listContractFiles(Long projectId) {
        // 获取合同信息
        ProjectContractInfo contractInfo = projectContractInfoService.getContractInfoByApplicationId(projectId);
        if (contractInfo != null && contractInfo.getFiles() != null) {
            // 将 ProjectContractFile 转换为 ProjectFile
            List<ProjectFile> files = new ArrayList<>();
            for (ProjectContractFile contractFile : contractInfo.getFiles()) {
                ProjectFile file = new ProjectFile();
                file.setUserFileId(contractFile.getFileId());
                file.setFileName(contractFile.getName());
                file.setUploadTime(DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", contractFile.getCreateTime()));
                files.add(file);
            }
            return files;
        }
        return new ArrayList<>();
    }

    @Override
    public void uploadContractFile(Long projectId, String fileName, String uploadTime, String userFileId) {
        try {
            // 获取合同信息
            ProjectContractInfo contractInfo = projectContractInfoService.getContractInfoByApplicationId(projectId);
            if (contractInfo == null) {
                throw new RuntimeException("未找到对应的合同信息");
            }

            // 保存文件信息到合同文件表
            ProjectContractFile contractFile = new ProjectContractFile();
            contractFile.setContractId(contractInfo.getId());
            contractFile.setFileId(userFileId);
            contractFile.setName(fileName);
            contractFile.setFileUrl("/file/" + userFileId);  // 根据实际文件服务的URL规则调整
            contractFile.setFileType(FileTypeUtils.getFileType(fileName));
            contractFile.setCreator(SecurityUtils.getUsername());
            contractFile.setCreatorId(SecurityUtils.getUserId().toString());
            contractFile.setCreateTime(DateUtils.parseDate(uploadTime));
            contractFile.setDelFlag("0");

            projectContractFileMapper.insert(contractFile);
        } catch (Exception e) {
            throw new RuntimeException("保存文件信息失败：" + e.getMessage(), e);
        }
    }

    @Override
    public void deleteContractFile(Long projectId, String userFileId) {
        try {
            // 获取合同信息
            ProjectContractInfo contractInfo = projectContractInfoService.getContractInfoByApplicationId(projectId);
            if (contractInfo == null) {
                throw new RuntimeException("未找到对应的合同信息");
            }

            // 逻辑删除文件记录
            ProjectContractFile updateFile = new ProjectContractFile();
            updateFile.setContractId(contractInfo.getId());
            updateFile.setFileId(userFileId);
            updateFile.setDelFlag("1");
            updateFile.setUpdateTime(new Date());
            updateFile.setUpdater(SecurityUtils.getUsername());
            updateFile.setUpdaterId(SecurityUtils.getUserId().toString());

            int rows = projectContractFileMapper.updateByFileId(updateFile);
            if (rows == 0) {
                throw new RuntimeException("未找到对应的文件记录");
            }
        } catch (Exception e) {
            throw new RuntimeException("删除文件失败：" + e.getMessage(), e);
        }
    }

    @Override
    public byte[] getContractFile(Long projectId, String fileId) {
        // TODO: 实现文件下载逻辑
        return new byte[0];
    }

    @Override
    public List<ProjectFile> listRequirementFiles(Long projectId) {
        // TODO: 实现从数据库查询需求清单文件列表
        return new ArrayList<>();
    }

    @Override
    public byte[] getRequirementFile(Long projectId, String fileId) {
        // TODO: 实现文件下载逻辑
        return new byte[0];
    }

    @Override
    @Transactional
    public boolean saveContract(Long projectId, ContractForm contractForm) {
        // 将ContractForm转换为ProjectContractInfo
        ProjectContractInfo contractInfo = new ProjectContractInfo();
        contractInfo.setApplicationId(projectId);
        contractInfo.setName(contractForm.getName());
        contractInfo.setContractNo(contractForm.getContractNo());
        contractInfo.setType(contractForm.getType());
        contractInfo.setAmount(contractForm.getAmount() != null ? new BigDecimal(contractForm.getAmount()) : null);
        contractInfo.setSoftwareAmount(contractForm.getSoftwareAmount() != null ? new BigDecimal(contractForm.getSoftwareAmount()) : null);
        contractInfo.setSignDate(contractForm.getSignDate());
        contractInfo.setDuration(contractForm.getDuration());
        contractInfo.setDurationUnit(contractForm.getDurationUnit());
        contractInfo.setSummary(contractForm.getSummary());
        contractInfo.setDelFlag("0");

        // 设置甲方信息
        if (contractForm.getPartyA() != null) {
            ProjectContractParty partyA = new ProjectContractParty();
            ContractForm.ContractParty formPartyA = contractForm.getPartyA();
            partyA.setPartyType("A");
            partyA.setName(formPartyA.getName());
            partyA.setCreditCode(formPartyA.getCreditCode());
            partyA.setLegalRep(formPartyA.getLegalRep());
            partyA.setContact(formPartyA.getContact());
            partyA.setPhone(formPartyA.getPhone());
            partyA.setAddress(formPartyA.getAddress());
            partyA.setDelFlag("0");
            partyA.setCreateTime(DateUtils.getNowDate());
            partyA.setUpdateTime(DateUtils.getNowDate());
            contractInfo.setPartyA(partyA);
        }

        // 设置乙方信息
        if (contractForm.getPartyB() != null) {
            ProjectContractParty partyB = new ProjectContractParty();
            ContractForm.ContractParty formPartyB = contractForm.getPartyB();
            partyB.setPartyType("B");
            partyB.setName(formPartyB.getName());
            partyB.setCreditCode(formPartyB.getCreditCode());
            partyB.setLegalRep(formPartyB.getLegalRep());
            partyB.setContact(formPartyB.getContact());
            partyB.setPhone(formPartyB.getPhone());
            partyB.setAddress(formPartyB.getAddress());
            partyB.setDelFlag("0");
            partyB.setCreateTime(DateUtils.getNowDate());
            partyB.setUpdateTime(DateUtils.getNowDate());
            contractInfo.setPartyB(partyB);
        }

        // 保存合同信息
        Map<String, Object> result = projectContractInfoService.saveOrUpdateContractInfo(contractInfo);

        if (result != null && !result.isEmpty()) {
            // 保存回款条件
            if (contractForm.getPaymentTerms() != null && !contractForm.getPaymentTerms().isEmpty()) {
                ProjectPaymentInfo paymentInfo = new ProjectPaymentInfo();
                paymentInfo.setApplicationId(projectId);
                paymentInfo.setPaymentMethod("分期回款");  // 根据实际情况设置
                paymentInfo.setTotalAmount(contractInfo.getAmount());
                paymentInfo.setCreateBy(SecurityUtils.getUsername());
                paymentInfo.setCreateUserId(SecurityUtils.getUserId().toString());
                paymentInfo.setCreateTime(DateUtils.getNowDate());
                paymentInfo.setUpdateBy(SecurityUtils.getUsername());
                paymentInfo.setUpdateUserId(SecurityUtils.getUserId().toString());
                paymentInfo.setUpdateTime(DateUtils.getNowDate());
                paymentInfo.setDelFlag("0");

                List<ProjectPaymentStage> stages = new ArrayList<>();
                for (ContractForm.PaymentTerm term : contractForm.getPaymentTerms()) {
                    ProjectPaymentStage stage = new ProjectPaymentStage();
                    stage.setName(term.getStage());
                    stage.setPercentage(new BigDecimal(term.getPercentage()));
                    stage.setAmount(new BigDecimal(term.getAmount()));
                    stage.setStatusCondition(term.getCondition());
                    stage.setCreateTime(DateUtils.getNowDate());
                    stage.setUpdateTime(DateUtils.getNowDate());
                    stage.setDelFlag("0");
                    stages.add(stage);
                }
                paymentInfo.setStages(stages);
                projectPaymentInfoService.saveOrUpdatePaymentInfo(paymentInfo);
            }

            // 保存里程碑计划
            if (contractForm.getMilestones() != null && !contractForm.getMilestones().isEmpty()) {
                ProjectMilestoneInfo milestoneInfo = new ProjectMilestoneInfo();
                milestoneInfo.setApplicationId(projectId);
                milestoneInfo.setProjectStartDate(DateUtils.getNowDate());  // 根据实际情况设置

                // 设置项目结束日期为最后一个里程碑的计划日期
                Date endDate = contractForm.getMilestones().stream()
                        .map(ContractForm.Milestone::getPlannedDate)
                        .max(Date::compareTo)
                        .orElse(DateUtils.getNowDate());
                milestoneInfo.setProjectEndDate(endDate);

                // 计算总工期（天数）
                long diffInMillies = endDate.getTime() - milestoneInfo.getProjectStartDate().getTime();
                String totalDuration = String.valueOf((int) (diffInMillies / (1000 * 60 * 60 * 24)) + 1);
                milestoneInfo.setTotalDuration(totalDuration);

                milestoneInfo.setCreateBy(SecurityUtils.getUsername());
                milestoneInfo.setCreateUserId(SecurityUtils.getUserId().toString());
                milestoneInfo.setCreateTime(DateUtils.getNowDate());
                milestoneInfo.setUpdateBy(SecurityUtils.getUsername());
                milestoneInfo.setUpdateUserId(SecurityUtils.getUserId().toString());
                milestoneInfo.setUpdateTime(DateUtils.getNowDate());
                milestoneInfo.setDelFlag("0");

                List<ProjectMilestone> milestones = new ArrayList<>();
                for (ContractForm.Milestone milestone : contractForm.getMilestones()) {
                    ProjectMilestone ms = new ProjectMilestone();
                    ms.setName(milestone.getName());
                    ms.setPlanDate(milestone.getPlannedDate());
                    ms.setDeliverable(milestone.getDeliverables());

                    // 计算每个里程碑的工期和进度占比
                    if (milestone.getPlannedDate() != null) {
                        Date startDate = milestoneInfo.getProjectStartDate();
                        if (milestones.size() > 0) {
                            ProjectMilestone lastMilestone = milestones.get(milestones.size() - 1);
                            startDate = lastMilestone.getPlanDate();
                        }
                        long milestoneDiffInMillies = milestone.getPlannedDate().getTime() - startDate.getTime();
                        int duration = (int) (milestoneDiffInMillies / (1000 * 60 * 60 * 24)) + 1;
                        ms.setDuration(duration);

                        // 默认平均分配进度占比
                        ms.setPercentage(100 / contractForm.getMilestones().size());
                    } else {
                        ms.setDuration(0);
                        ms.setPercentage(0);
                    }

                    ms.setCreateTime(DateUtils.getNowDate());
                    ms.setUpdateTime(DateUtils.getNowDate());
                    ms.setDelFlag("0");
                    milestones.add(ms);
                }
                milestoneInfo.setMilestones(milestones);
                projectMilestoneInfoService.saveOrUpdateMilestoneInfo(milestoneInfo);
            }
        }

        return result != null && !result.isEmpty();
    }
}