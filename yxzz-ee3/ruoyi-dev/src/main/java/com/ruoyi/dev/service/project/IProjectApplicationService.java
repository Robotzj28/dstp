package com.ruoyi.dev.service.project;

import com.ruoyi.dev.domain.ProjectApplication;
import com.ruoyi.dev.domain.dto.AssessmentCompletionDTO;
import com.ruoyi.dev.domain.dto.BenefitAnalysisUpdateDTO;

import java.util.List;

/**
 * 立项申请Service接口
 *
 * @author yxzz
 */
public interface IProjectApplicationService {

    /**
     * 查询立项申请详情
     *
     * @param id 立项申请ID
     * @return 立项申请信息
     */
    ProjectApplication getApplicationById(Long id);

    /**
     * 分页查询立项申请列表
     *
     * @param projectApplication 立项申请信息
     * @return 立项申请集合
     */
    List<ProjectApplication> listApplications(ProjectApplication projectApplication);

    /**
     * 新增立项申请
     *
     * @param projectApplication 立项申请信息
     * @return 结果
     */
    Long insertApplication(ProjectApplication projectApplication);

    /**
     * 修改立项申请
     *
     * @param projectApplication 立项申请信息
     * @return 结果
     */
    boolean updateApplication(ProjectApplication projectApplication);

    /**
     * 删除立项申请
     *
     * @param id 立项申请ID
     * @return 结果
     */
    boolean deleteApplication(Long id);
    
    /**
     * 提交立项申请
     *
     * @param id 立项申请ID
     * @return 结果
     */
    boolean submitApplication(Long id);
    
    /**
     * 完成评估
     *
     * @param id 立项申请ID
     * @param assessmentDTO 评估信息
     * @return 结果
     */
    boolean completeAssessment(Long id, AssessmentCompletionDTO assessmentDTO);
    
    /**
     * 更新收益成本分析信息
     *
     * @param id 立项申请ID
     * @param benefitAnalysisDTO 收益成本分析信息
     * @return 结果
     */
    boolean updateBenefitAnalysis(Long id, BenefitAnalysisUpdateDTO benefitAnalysisDTO);
}