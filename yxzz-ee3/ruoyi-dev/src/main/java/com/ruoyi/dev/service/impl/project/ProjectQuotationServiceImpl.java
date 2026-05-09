package com.ruoyi.dev.service.impl.project;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.dev.domain.ProjectQuotation;
import com.ruoyi.dev.domain.ProjectQuotationItem;
import com.ruoyi.dev.mapper.ProjectQuotationItemMapper;
import com.ruoyi.dev.mapper.ProjectQuotationMapper;
import com.ruoyi.dev.service.project.IProjectQuotationService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 项目报价单Service实现
 *
 * @author yxzz
 */
@Service
public class ProjectQuotationServiceImpl implements IProjectQuotationService {

    @Autowired
    private ProjectQuotationMapper quotationMapper;

    @Autowired
    private ProjectQuotationItemMapper quotationItemMapper;

    /**
     * 获取项目报价单列表
     *
     * @param applicationId 立项申请ID
     * @return 报价单列表
     */
    @Override
    public List<ProjectQuotation> getQuotationListByApplicationId(Long applicationId) {
        ProjectQuotation queryParam = new ProjectQuotation();
        queryParam.setApplicationId(applicationId);
        queryParam.setDelFlag("0");
        return quotationMapper.selectList(queryParam);
    }

    /**
     * 获取项目报价单详情
     *
     * @param quotationId 报价单ID
     * @return 报价单详情
     */
    @Override
    public ProjectQuotation getQuotationById(Long quotationId) {
        // 获取报价单基本信息
        ProjectQuotation quotation = quotationMapper.selectById(quotationId);
        if (quotation == null) {
            return null;
        }

        // 获取报价项目明细
        ProjectQuotationItem queryParam = new ProjectQuotationItem();
        queryParam.setQuotationId(quotationId);
        queryParam.setDelFlag("0");
        List<ProjectQuotationItem> items = quotationItemMapper.selectList(queryParam);
        quotation.setItems(items);

        // 计算汇总信息
        calculateSummary(quotation);

        return quotation;
    }

    /**
     * 创建报价单
     *
     * @param quotation 报价单信息
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> createQuotation(ProjectQuotation quotation) {
        Map<String, Object> result = new HashMap<>();

        // 设置报价日期
        if (quotation.getQuotationDate() == null) {
            quotation.setQuotationDate(DateUtils.getNowDate());
        }

        // 默认非活跃状态
        if (quotation.getIsActive() == null) {
            quotation.setIsActive(false);
        }
        
        // 设置删除标志
        quotation.setDelFlag("0");

        // 如果设置为活跃，则将同一申请下的其他报价单设置为非活跃
        if (Boolean.TRUE.equals(quotation.getIsActive())) {
            updateOtherQuotationsToInactive(quotation.getApplicationId());
        }

        // 保存报价单基本信息
        quotationMapper.insert(quotation);
        Long quotationId = quotation.getId();

        // 保存报价项目明细
        if (quotation.getItems() != null && !quotation.getItems().isEmpty()) {
            for (ProjectQuotationItem item : quotation.getItems()) {
                item.setQuotationId(quotationId);
                item.setDelFlag("0");
                quotationItemMapper.insert(item);
            }
        }

        result.put("id", quotationId);
        result.put("applicationId", quotation.getApplicationId());
        return result;
    }

    /**
     * 更新报价单
     *
     * @param quotation 报价单信息
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> updateQuotation(ProjectQuotation quotation) {
        Map<String, Object> result = new HashMap<>();
        Long quotationId = quotation.getId();

        // 检查报价单是否存在
        ProjectQuotation existingQuotation = quotationMapper.selectById(quotationId);
        if (existingQuotation == null) {
            throw new RuntimeException("报价单不存在");
        }

        // 如果设置为活跃，则将同一申请下的其他报价单设置为非活跃
        if (Boolean.TRUE.equals(quotation.getIsActive())) {
            updateOtherQuotationsToInactive(quotation.getApplicationId());
        }

        // 更新报价单基本信息
        quotationMapper.updateById(quotation);

        // 更新报价项目明细
        if (quotation.getItems() != null && !quotation.getItems().isEmpty()) {
            // 先逻辑删除原有明细
            ProjectQuotationItem deleteParam = new ProjectQuotationItem();
            deleteParam.setQuotationId(quotationId);
            deleteParam.setDelFlag("2");
            quotationItemMapper.updateByQuotationId(deleteParam);

            // 再插入新明细
            for (ProjectQuotationItem item : quotation.getItems()) {
                item.setQuotationId(quotationId);
                item.setDelFlag("0");
                quotationItemMapper.insert(item);
            }
        }

        result.put("id", quotationId);
        result.put("applicationId", quotation.getApplicationId());
        return result;
    }

    /**
     * 导出报价单
     *
     * @param response 响应对象
     * @param id 报价单ID
     * @param format 导出格式
     */
    @Override
    public void exportQuotation(HttpServletResponse response, Long id, String format) {
        // 获取报价单详情
        ProjectQuotation quotation = getQuotationById(id);
        if (quotation == null) {
            throw new RuntimeException("报价单不存在");
        }

        // 根据格式导出
        if ("pdf".equalsIgnoreCase(format)) {
            // PDF导出逻辑
            exportQuotationToPdf(response, quotation);
        } else {
            // 默认Excel导出
            exportQuotationToExcel(response, quotation);
        }
    }

    /**
     * 将报价单导出为Excel
     *
     * @param response 响应对象
     * @param quotation 报价单信息
     */
    private void exportQuotationToExcel(HttpServletResponse response, ProjectQuotation quotation) {
        // 构建Excel数据
        List<ProjectQuotationItem> items = quotation.getItems();
        String fileName = "项目报价单_" + quotation.getName() + "_" + DateUtils.dateTimeNow();
        ExcelUtil<ProjectQuotationItem> util = new ExcelUtil<>(ProjectQuotationItem.class);
        util.exportExcel(response, items, fileName);
    }

    /**
     * 将报价单导出为PDF
     *
     * @param response 响应对象
     * @param quotation 报价单信息
     */
    private void exportQuotationToPdf(HttpServletResponse response, ProjectQuotation quotation) {
        // PDF导出逻辑，可以使用iText或其他PDF库
        // 此处为示例，实际实现需要根据PDF库的API进行
        try {
            response.setContentType("application/pdf");
            String fileName = "项目报价单_" + quotation.getName() + "_" + DateUtils.dateTimeNow() + ".pdf";
            response.setHeader("Content-Disposition", "attachment; filename=" + fileName);
            
            // TODO: 使用PDF库生成PDF文档
            // 示例：使用iText库
            // Document document = new Document();
            // PdfWriter.getInstance(document, response.getOutputStream());
            // document.open();
            // ... 添加内容
            // document.close();
        } catch (Exception e) {
            throw new RuntimeException("导出PDF失败", e);
        }
    }

    /**
     * 将同一申请下的其他报价单设置为非活跃
     *
     * @param applicationId 立项申请ID
     */
    private void updateOtherQuotationsToInactive(Long applicationId) {
        ProjectQuotation updateParam = new ProjectQuotation();
        updateParam.setApplicationId(applicationId);
        updateParam.setIsActive(true);
        updateParam.setDelFlag("0");
        updateParam.setIsActive(false);
        
        quotationMapper.updateOtherActiveQuotations(updateParam);
    }

    /**
     * 计算报价单汇总信息
     *
     * @param quotation 报价单
     */
    private void calculateSummary(ProjectQuotation quotation) {
        List<ProjectQuotationItem> items = quotation.getItems();
        if (items == null || items.isEmpty()) {
            quotation.setTotalQuoted(BigDecimal.ZERO);
            quotation.setTaxAmount(BigDecimal.ZERO);
            quotation.setGrandTotalQuoted(BigDecimal.ZERO);
            quotation.setMinNegotiationPrice(BigDecimal.ZERO);
            quotation.setMaxNegotiationPrice(BigDecimal.ZERO);
            return;
        }

        // 计算总报价
        BigDecimal totalQuoted = items.stream()
                .map(ProjectQuotationItem::getQuotedTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        quotation.setTotalQuoted(totalQuoted);

        // 计算税额（假设税率为3%）
        BigDecimal taxAmount = totalQuoted.multiply(new BigDecimal("0.03")).setScale(2, BigDecimal.ROUND_HALF_UP);
        quotation.setTaxAmount(taxAmount);

        // 计算含税总报价
        BigDecimal grandTotalQuoted = totalQuoted.add(taxAmount);
        quotation.setGrandTotalQuoted(grandTotalQuoted);

        // 计算谈判价格范围（假设最低为含税总价的80%，最高为含税总价）
        BigDecimal minNegotiationPrice = grandTotalQuoted.multiply(new BigDecimal("0.8")).setScale(2, BigDecimal.ROUND_HALF_UP);
        quotation.setMinNegotiationPrice(minNegotiationPrice);
        quotation.setMaxNegotiationPrice(grandTotalQuoted);
    }
}