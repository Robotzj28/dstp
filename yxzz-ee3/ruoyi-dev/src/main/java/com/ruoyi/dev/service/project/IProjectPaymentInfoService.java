package com.ruoyi.dev.service.project;

import com.ruoyi.dev.domain.ProjectPaymentInfo;

import java.util.Map;

/**
 * 项目回款条件Service接口
 *
 * @author yxzz
 */
public interface IProjectPaymentInfoService {

    /**
     * 获取项目回款条件信息
     *
     * @param applicationId 立项申请ID
     * @return 回款条件信息
     */
    ProjectPaymentInfo getPaymentInfoByApplicationId(Long applicationId);

    /**
     * 保存或更新项目回款条件信息
     *
     * @param paymentInfo 回款条件信息
     * @return 结果
     */
    Map<String, Object> saveOrUpdatePaymentInfo(ProjectPaymentInfo paymentInfo);
}