package com.ruoyi.dev.service.project;

import com.ruoyi.dev.domain.vo.ProjectFinanceCostVO;

/**
 * 项目财务Service接口
 *
 * @author yxzz
 */
public interface IProjectFinanceService {

    /**
     * 获取项目财务成本核算明细
     *
     * @param applicationId 立项申请ID
     * @return 财务成本核算信息
     */
    ProjectFinanceCostVO getCostByApplicationId(Long applicationId);
}