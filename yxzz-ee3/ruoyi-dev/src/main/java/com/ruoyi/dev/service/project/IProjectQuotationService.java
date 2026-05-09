package com.ruoyi.dev.service.project;

import com.ruoyi.dev.domain.ProjectQuotation;

import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

/**
 * 项目报价单Service接口
 *
 * @author yxzz
 */
public interface IProjectQuotationService {

    /**
     * 获取项目报价单列表
     *
     * @param applicationId 立项申请ID
     * @return 报价单列表
     */
    List<ProjectQuotation> getQuotationListByApplicationId(Long applicationId);

    /**
     * 获取项目报价单详情
     *
     * @param quotationId 报价单ID
     * @return 报价单详情
     */
    ProjectQuotation getQuotationById(Long quotationId);

    /**
     * 创建报价单
     *
     * @param quotation 报价单信息
     * @return 结果
     */
    Map<String, Object> createQuotation(ProjectQuotation quotation);

    /**
     * 更新报价单
     *
     * @param quotation 报价单信息
     * @return 结果
     */
    Map<String, Object> updateQuotation(ProjectQuotation quotation);

    /**
     * 导出报价单
     *
     * @param response 响应对象
     * @param id 报价单ID
     * @param format 导出格式
     */
    void exportQuotation(HttpServletResponse response, Long id, String format);
}