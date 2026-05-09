package com.ruoyi.dev.service.impl.project;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.domain.ProjectPaymentInfo;
import com.ruoyi.dev.domain.ProjectPaymentStage;
import com.ruoyi.dev.mapper.ProjectPaymentInfoMapper;
import com.ruoyi.dev.mapper.ProjectPaymentStageMapper;
import com.ruoyi.dev.service.project.IProjectPaymentInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 项目回款条件Service业务层处理
 *
 * @author yxzz
 */
@Service
public class ProjectPaymentInfoServiceImpl implements IProjectPaymentInfoService {

    @Autowired
    private ProjectPaymentInfoMapper projectPaymentInfoMapper;

    @Autowired
    private ProjectPaymentStageMapper projectPaymentStageMapper;

    /**
     * 获取项目回款条件信息
     *
     * @param applicationId 立项申请ID
     * @return 回款条件信息
     */
    @Override
    public ProjectPaymentInfo getPaymentInfoByApplicationId(Long applicationId) {
        // 查询回款条件基本信息
        ProjectPaymentInfo queryInfo = new ProjectPaymentInfo();
        queryInfo.setApplicationId(applicationId);
        queryInfo.setDelFlag("0");
        List<ProjectPaymentInfo> paymentInfos = projectPaymentInfoMapper.selectList(queryInfo);
        ProjectPaymentInfo paymentInfo = paymentInfos.isEmpty() ? null : paymentInfos.get(0);
        
        if (paymentInfo != null) {
            // 查询回款阶段信息
            ProjectPaymentStage stageQuery = new ProjectPaymentStage();
            stageQuery.setPaymentInfoId(paymentInfo.getId());
            stageQuery.setDelFlag("0");
            List<ProjectPaymentStage> stages = projectPaymentStageMapper.selectList(stageQuery);
            paymentInfo.setStages(stages);
        }
        
        return paymentInfo;
    }

    /**
     * 保存或更新项目回款条件信息
     *
     * @param paymentInfo 回款条件信息
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> saveOrUpdatePaymentInfo(ProjectPaymentInfo paymentInfo) {
        Map<String, Object> result = new HashMap<>();
        
        // 查询是否已存在
        ProjectPaymentInfo existingInfo = getPaymentInfoByApplicationId(paymentInfo.getApplicationId());
        
        if (existingInfo != null) {
            // 更新回款条件基本信息
            existingInfo.setPaymentMethod(paymentInfo.getPaymentMethod());
            existingInfo.setTotalAmount(paymentInfo.getTotalAmount());
            existingInfo.setPaymentDate(paymentInfo.getPaymentDate());
            existingInfo.setInvoiceType(paymentInfo.getInvoiceType());
            existingInfo.setTaxRate(paymentInfo.getTaxRate());
            existingInfo.setInvoiceContent(paymentInfo.getInvoiceContent());
            existingInfo.setRemarks(paymentInfo.getRemarks());
            existingInfo.setResponsiblePerson(paymentInfo.getResponsiblePerson());
            existingInfo.setLatestPaymentDate(paymentInfo.getLatestPaymentDate());
            existingInfo.setCompletionPeriod(paymentInfo.getCompletionPeriod());
            existingInfo.setPeriodUnit(paymentInfo.getPeriodUnit());
            existingInfo.setUpdateBy(SecurityUtils.getUsername());
            existingInfo.setUpdateUserId(SecurityUtils.getUserId().toString());
            existingInfo.setUpdateTime(DateUtils.getNowDate());
            
            projectPaymentInfoMapper.updateById(existingInfo);
            
            // 删除原有回款阶段
            ProjectPaymentStage deleteQuery = new ProjectPaymentStage();
            deleteQuery.setPaymentInfoId(existingInfo.getId());
            List<ProjectPaymentStage> existingStages = projectPaymentStageMapper.selectList(deleteQuery);
            for (ProjectPaymentStage stage : existingStages) {
                projectPaymentStageMapper.deleteById(stage.getId());
            }
            
            // 保存新的回款阶段
            if (paymentInfo.getStages() != null && !paymentInfo.getStages().isEmpty()) {
                for (ProjectPaymentStage stage : paymentInfo.getStages()) {
                    stage.setPaymentInfoId(existingInfo.getId());
                    stage.setCreateTime(DateUtils.getNowDate());
                    stage.setUpdateTime(DateUtils.getNowDate());
                    stage.setDelFlag("0");
                    projectPaymentStageMapper.insert(stage);
                }
            }
            
            result.put("id", existingInfo.getId());
            result.put("applicationId", existingInfo.getApplicationId());
        } else {
            // 新增回款条件基本信息
            paymentInfo.setCreateBy(SecurityUtils.getUsername());
            paymentInfo.setCreateUserId(SecurityUtils.getUserId().toString());
            paymentInfo.setCreateTime(DateUtils.getNowDate());
            paymentInfo.setUpdateBy(SecurityUtils.getUsername());
            paymentInfo.setUpdateUserId(SecurityUtils.getUserId().toString());
            paymentInfo.setUpdateTime(DateUtils.getNowDate());
            paymentInfo.setDelFlag("0");
            
            projectPaymentInfoMapper.insert(paymentInfo);
            
            // 保存回款阶段
            if (paymentInfo.getStages() != null && !paymentInfo.getStages().isEmpty()) {
                for (ProjectPaymentStage stage : paymentInfo.getStages()) {
                    stage.setPaymentInfoId(paymentInfo.getId());
                    stage.setCreateTime(DateUtils.getNowDate());
                    stage.setUpdateTime(DateUtils.getNowDate());
                    stage.setDelFlag("0");
                    projectPaymentStageMapper.insert(stage);
                }
            }
            
            result.put("id", paymentInfo.getId());
            result.put("applicationId", paymentInfo.getApplicationId());
        }
        
        return result;
    }
}