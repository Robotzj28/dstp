package com.ruoyi.dev.service.impl.project;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.domain.ProjectApplication;
import com.ruoyi.dev.domain.ProjectBenefitAnalysis;
import com.ruoyi.dev.domain.ProjectRequirementFile;
import com.ruoyi.dev.domain.dto.AssessmentCompletionDTO;
import com.ruoyi.dev.domain.dto.BenefitAnalysisUpdateDTO;
import com.ruoyi.dev.enums.ApplicationStatus;
import com.ruoyi.dev.enums.EvaluationStatus;
import com.ruoyi.dev.enums.ProjectStage;
import com.ruoyi.dev.enums.ReviewStatus;
import com.ruoyi.dev.mapper.*;
import com.ruoyi.dev.service.project.IProjectApplicationService;
import com.ruoyi.dev.service.project.IProjectBenefitAnalysisService;
import com.ruoyi.system.service.ISysConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * 立项申请Service业务层处理
 *
 * @author yxzz
 */
@Service
public class ProjectApplicationServiceImpl implements IProjectApplicationService {

    @Autowired
    private ProjectApplicationMapper projectApplicationMapper;

    @Autowired
    private ProjectRequirementFileMapper projectRequirementFileMapper;
    
    @Autowired
    private ProjectWorkItemMapper projectWorkItemMapper;
    
    @Autowired
    private ProjectApplicationHistoryMapper applicationHistoryMapper;
    
    @Autowired
    private ProjectWorkItemHistoryMapper workItemHistoryMapper;
    
    @Autowired
    private IProjectBenefitAnalysisService projectBenefitAnalysisService;

    @Autowired
    private ISysConfigService sysConfigService;

    /**
     * 查询立项申请详情
     *
     * @param id 立项申请ID
     * @return 立项申请信息
     */
    @Override
    public ProjectApplication getApplicationById(Long id) {
        // 查询基本信息
        return Optional.ofNullable(projectApplicationMapper.selectById(id))
                .map(application -> {
                    // 查询需求文件
                    List<ProjectRequirementFile> files = projectRequirementFileMapper.selectRequirementFilesByApplicationId(id);
                    application.setRequirementFiles(files);
                    
                    // 查询收益成本分析信息
                    ProjectBenefitAnalysis benefitAnalysis = projectBenefitAnalysisService.getBenefitAnalysisByApplicationId(id);
                    application.setBenefitAnalysis(benefitAnalysis);
                    
                    return application;
                })
                .orElse(null);
    }

    /**
     * 分页查询立项申请列表
     *
     * @param projectApplication 立项申请信息
     * @return 立项申请集合
     */
    @Override
    public List<ProjectApplication> listApplications(ProjectApplication projectApplication) {
        List<ProjectApplication> applications = projectApplicationMapper.selectProjectApplicationList(projectApplication);
        
        // 为每个申请查询关联的需求文件和收益成本分析信息
        if (applications != null && !applications.isEmpty()) {
            applications.forEach(app -> {
                List<ProjectRequirementFile> files = projectRequirementFileMapper.selectRequirementFilesByApplicationId(app.getId());
                app.setRequirementFiles(files);
                
                ProjectBenefitAnalysis benefitAnalysis = projectBenefitAnalysisService.getBenefitAnalysisByApplicationId(app.getId());
                app.setBenefitAnalysis(benefitAnalysis);
            });
        }
        
        return applications;
    }

    /**
     * 新增立项申请
     *
     * @param projectApplication 立项申请信息
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long insertApplication(ProjectApplication projectApplication) {
        // 设置默认状态为草稿
        if (StringUtils.isEmpty(projectApplication.getStatus())) {
            projectApplication.setStatus(ApplicationStatus.DRAFT.getCode());
        }
        // 设置评估状态为未评估
        projectApplication.setEvaluationStatus(EvaluationStatus.NOT_EVALUATED.getCode());
        
        // 设置创建者信息
        projectApplication.setCreateBy(SecurityUtils.getUsername());
        projectApplication.setCreateUserId(SecurityUtils.getUserId().toString());
        projectApplication.setCreateTime(DateUtils.getNowDate());
        projectApplication.setStage(ProjectStage.PROJECT_APPLICATION.getCode());
        // 设置申请人信息
        Optional.ofNullable(projectApplication.getApplicant())
                .filter(StringUtils::isNotEmpty)
                .orElseGet(() -> {
                    projectApplication.setApplicant(SecurityUtils.getUsername());
                    return projectApplication.getApplicant();
                });
        
        Optional.ofNullable(projectApplication.getApplicantId())
                .orElseGet(() -> {
                    projectApplication.setApplicantId(SecurityUtils.getUserId().toString());
                    return projectApplication.getApplicantId();
                });
        
        // 如果没有设置申请日期，设置为当前日期
        projectApplication.setApplicationDate(
                Optional.ofNullable(projectApplication.getApplicationDate())
                        .orElseGet(DateUtils::getNowDate)
        );
        
        // 保存立项申请
        projectApplicationMapper.insert(projectApplication);
        
        // 保存需求文件
        Optional.ofNullable(projectApplication.getRequirementFiles())
                .ifPresent(files -> {
                    files.forEach(file -> {
                        file.setApplicationId(projectApplication.getId());
                        file.setCreateBy(SecurityUtils.getUsername());
                        file.setCreateUserId(SecurityUtils.getUserId().toString());
                        file.setCreateTime(DateUtils.getNowDate());
                        projectRequirementFileMapper.insert(file);
                    });
                });
        
        return projectApplication.getId();
    }

    /**
     * 修改立项申请
     *
     * @param projectApplication 立项申请信息
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateApplication(ProjectApplication projectApplication) {
        // 检查申请状态，只有草稿状态可以修改
        ProjectApplication existingApp = projectApplicationMapper.selectById(projectApplication.getId());
        if (existingApp == null) {
            return false;
        }
        
//        if (!ApplicationStatus.DRAFT.getCode().equals(existingApp.getStatus())) {
//            throw new RuntimeException("只有草稿状态的申请才能修改");
//        }

        // 设置更新者信息
        projectApplication.setUpdateBy(SecurityUtils.getUsername());
        projectApplication.setUpdateUserId(SecurityUtils.getUserId().toString());
        projectApplication.setUpdateTime(DateUtils.getNowDate());
        
        // 更新立项申请
        projectApplicationMapper.updateById(projectApplication);
        
        // 处理需求文件
        Optional.ofNullable(projectApplication.getRequirementFiles())
                .ifPresent(files -> {
                    // 先删除原有的需求文件
                    projectRequirementFileMapper.deleteRequirementFilesByApplicationId(projectApplication.getId());
                    
                    // 重新插入需求文件
                    files.forEach(file -> {
                        file.setApplicationId(projectApplication.getId());
                        file.setCreateBy(SecurityUtils.getUsername());
                        file.setCreateUserId(SecurityUtils.getUserId().toString());
                        file.setCreateTime(DateUtils.getNowDate());
                        projectRequirementFileMapper.insert(file);
                    });
                });
        
        return true;
    }

    /**
     * 删除立项申请
     *
     * @param id 立项申请ID
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteApplication(Long id) {
        // 检查申请状态，只有草稿状态可以删除
        ProjectApplication existingApp = projectApplicationMapper.selectById(id);
        if (existingApp == null) {
            return false;
        }
        
        if (!ApplicationStatus.DRAFT.getCode().equals(existingApp.getStatus())) {
            throw new RuntimeException("只有草稿状态的申请才能删除");
        }
        
        // 删除需求文件
        projectRequirementFileMapper.deleteRequirementFilesByApplicationId(id);
        
        // 删除收益成本分析信息
        projectBenefitAnalysisService.deleteBenefitAnalysisByApplicationId(id);
        
        // 删除立项申请
        return projectApplicationMapper.deleteById(id) > 0;
    }

    /**
     * 提交立项申请
     *
     * @param id 立项申请ID
     * @return 结果
     */
    @Override
    public boolean submitApplication(Long id) {
        // 检查申请是否存在
        ProjectApplication existingApp = projectApplicationMapper.selectById(id);
        if (existingApp == null) {
            return false;
        }
        // 只有草稿状态可以提交
        if (!ApplicationStatus.DRAFT.getCode().equals(existingApp.getStatus())) {
            throw new RuntimeException("只有草稿状态的申请才能提交");
        }
        ProjectApplication updateApp = new ProjectApplication();
        updateApp.setId(id);
        updateApp.setStatus(ApplicationStatus.SUBMITTED.getCode());
        updateApp.setStage(ProjectStage.REQUIREMENTS_ASSESSMENT.getCode()); //需求评估阶段
        updateApp.setEvaluationStatus(EvaluationStatus.NOT_EVALUATED.getCode());
        updateApp.setUpdateBy(SecurityUtils.getUsername());
        updateApp.setUpdateUserId(SecurityUtils.getUserId().toString());
        updateApp.setUpdateTime(DateUtils.getNowDate());
        
        return projectApplicationMapper.updateById(updateApp) > 0;
    }

    /**
     * 完成评估
     *
     * @param id 立项申请ID
     * @param assessmentDTO 评估信息
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean completeAssessment(Long id, AssessmentCompletionDTO assessmentDTO) {
        // 检查申请是否存在
        ProjectApplication existingApp = projectApplicationMapper.selectById(id);
        if (existingApp == null) {
            return false;
        }
        
//        // 检查状态是否为待评估
//        if (!EvaluationStatus.EVALUATING.getCode().equals(existingApp.getEvaluationStatus())) {
//            throw new RuntimeException("只有待评估状态的申请才能完成评估");
//        }
//
        // 更新评估状态和评审状态
        ProjectApplication updateApp = new ProjectApplication();
        updateApp.setId(id);
        updateApp.setEvaluationStatus(EvaluationStatus.EVALUATED.getCode());
        updateApp.setStage(ProjectStage.PROJECT_REVIEW.getCode()); //项目评审阶段
        // 设置评审状态为待评审
        updateApp.setReviewStatus(ReviewStatus.PENDING.getCode());
        updateApp.setRemark(assessmentDTO.getConclusion());
        updateApp.setUpdateBy(assessmentDTO.getEvaluationUser());
        updateApp.setUpdateUserId(assessmentDTO.getEvaluationUserId());
        updateApp.setUpdateTime(DateUtils.getNowDate());
        
        // 生成唯一的评估批次号
//        String assessmentBatchNo = generateAssessmentBatchNo();
        
        // 保存评估数据到历史表
//        saveAssessmentToHistory(existingApp, assessmentDTO, assessmentBatchNo);
        
        return projectApplicationMapper.updateById(updateApp) > 0;
    }

    /**
     * 更新收益成本分析信息
     *
     * @param id 立项申请ID
     * @param benefitAnalysisDTO 收益成本分析信息
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateBenefitAnalysis(Long id, BenefitAnalysisUpdateDTO benefitAnalysisDTO) {
        // 检查申请是否存在
        ProjectApplication existingApp = projectApplicationMapper.selectById(id);
        if (existingApp == null) {
            return false;
        }
        
        // 从系统配置中获取税率和直接税的值
        String taxRateConfig = sysConfigService.selectConfigByKey("project.tax.rate");
        String directTaxConfig = sysConfigService.selectConfigByKey("project.tax.direct.tax");
        
        // 查询是否已存在收益成本分析信息
        ProjectBenefitAnalysis existingAnalysis = projectBenefitAnalysisService.getBenefitAnalysisByApplicationId(id);
        
        if (existingAnalysis != null) {
            // 更新现有记录
            existingAnalysis.setCostMethodAmount(benefitAnalysisDTO.getCostMethodAmount());
            existingAnalysis.setPerCapitaOutputAmount(benefitAnalysisDTO.getPerCapitaOutputAmount());
            // 使用系统配置的税率
            if (StringUtils.isNotEmpty(taxRateConfig)) {
                existingAnalysis.setTaxRate(new java.math.BigDecimal(taxRateConfig));
            } else {
                // 如果配置不存在，使用传入的值作为备用
                existingAnalysis.setTaxRate(benefitAnalysisDTO.getTaxRate());
            }
            existingAnalysis.setCalculationRuleId(benefitAnalysisDTO.getCalculationRuleId());
            return projectBenefitAnalysisService.updateBenefitAnalysis(existingAnalysis);
        } else {
            // 创建新记录
            ProjectBenefitAnalysis newAnalysis = new ProjectBenefitAnalysis();
            newAnalysis.setApplicationId(id);
            newAnalysis.setCostMethodAmount(benefitAnalysisDTO.getCostMethodAmount());
            newAnalysis.setPerCapitaOutputAmount(benefitAnalysisDTO.getPerCapitaOutputAmount());
            // 使用系统配置的税率
            if (StringUtils.isNotEmpty(taxRateConfig)) {
                newAnalysis.setTaxRate(new java.math.BigDecimal(taxRateConfig));
            } else {
                // 如果配置不存在，使用传入的值作为备用
                newAnalysis.setTaxRate(benefitAnalysisDTO.getTaxRate());
            }
            newAnalysis.setCalculationRuleId(benefitAnalysisDTO.getCalculationRuleId());
            return projectBenefitAnalysisService.insertBenefitAnalysis(newAnalysis);
        }
    }
}