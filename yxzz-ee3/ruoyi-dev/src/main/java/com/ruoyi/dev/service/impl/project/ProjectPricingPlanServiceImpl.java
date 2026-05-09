package com.ruoyi.dev.service.impl.project;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.dev.domain.EmployeeSalary;
import com.ruoyi.dev.domain.ProjectBenefitAnalysis;
import com.ruoyi.dev.domain.ProjectPricingPlan;
import com.ruoyi.dev.domain.ProjectWorkItem;
import com.ruoyi.dev.mapper.EmployeeSalaryMapper;
import com.ruoyi.dev.mapper.ProjectPricingPlanMapper;
import com.ruoyi.dev.mapper.ProjectWorkItemMapper;
import com.ruoyi.dev.service.project.IProjectBenefitAnalysisService;
import com.ruoyi.dev.service.project.IProjectPricingPlanService;
import com.ruoyi.system.service.ISysConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/**
 * 项目报价计划Service业务层处理
 *
 * @author yxzz
 */
@Service
public class ProjectPricingPlanServiceImpl implements IProjectPricingPlanService {

    @Autowired
    private ProjectPricingPlanMapper pricingPlanMapper;

    @Autowired
    private ProjectWorkItemMapper workItemMapper;

    @Autowired
    @Lazy
    private IProjectBenefitAnalysisService projectBenefitAnalysisService;
    
    @Autowired
    private ISysConfigService sysConfigService;

    @Autowired
    private EmployeeSalaryMapper employeeSalaryMapper;

    // 每月工作天数，用于计算日薪
    private static final int WORK_DAYS_PER_MONTH = 22;

    /**
     * 根据立项申请ID查询报价计划列表
     *
     * @param applicationId 立项申请ID
     * @return 报价计划列表
     */
    @Override
    public List<ProjectPricingPlan> getPricingPlansByApplicationId(Long applicationId) {
        return pricingPlanMapper.selectPricingPlansByApplicationId(applicationId);
    }


    /**
     * 新增报价计划
     *
     * @param pricingPlan 报价计划信息
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean insertPricingPlan(ProjectPricingPlan pricingPlan) {
        // 设置创建者信息
        pricingPlan.setCreateBy(SecurityUtils.getUsername());
        pricingPlan.setCreateUserId(SecurityUtils.getUserId().toString());
        pricingPlan.setCreateTime(DateUtils.getNowDate());

        // 计算金额
        calculateAmounts(pricingPlan);

        return pricingPlanMapper.insert(pricingPlan) > 0;
    }

    /**
     * 批量新增报价计划
     *
     * @param pricingPlans 报价计划列表
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean batchInsertPricingPlans(List<ProjectPricingPlan> pricingPlans) {
        if (pricingPlans == null || pricingPlans.isEmpty()) {
            return false;
        }

        // 设置创建者信息和计算金额
        for (ProjectPricingPlan pricingPlan : pricingPlans) {
            pricingPlan.setCreateBy(SecurityUtils.getUsername());
            pricingPlan.setCreateUserId(SecurityUtils.getUserId().toString());
            pricingPlan.setCreateTime(DateUtils.getNowDate());

            // 计算金额
            calculateAmounts(pricingPlan);
        }

        return pricingPlanMapper.batchInsertPricingPlans(pricingPlans) > 0;
    }

    /**
     * 修改报价计划
     *
     * @param pricingPlan 报价计划信息
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updatePricingPlan(ProjectPricingPlan pricingPlan) {
        // 设置更新者信息
        pricingPlan.setUpdateBy(SecurityUtils.getUsername());
        pricingPlan.setUpdateUserId(SecurityUtils.getUserId().toString());
        pricingPlan.setUpdateTime(DateUtils.getNowDate());

        // 计算金额
        calculateAmounts(pricingPlan);

        return pricingPlanMapper.updateById(pricingPlan) > 0;
    }

    /**
     * 删除报价计划
     *
     * @param id 报价计划ID
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deletePricingPlan(Long id) {
        return pricingPlanMapper.deleteById(id) > 0;
    }

    /**
     * 根据立项申请ID删除报价计划
     *
     * @param applicationId 立项申请ID
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deletePricingPlansByApplicationId(Long applicationId) {
        return pricingPlanMapper.deletePricingPlansByApplicationId(applicationId) > 0;
    }

    /**
     * 根据收益成本分析ID删除报价计划
     *
     * @param benefitAnalysisId 收益成本分析ID
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deletePricingPlansByBenefitAnalysisId(Long benefitAnalysisId) {
        return pricingPlanMapper.deletePricingPlansByBenefitAnalysisId(benefitAnalysisId) > 0;
    }

    /**
     * 初始化项目报价计划
     *
     * @param applicationId 立项申请ID
     * @param benefitAnalysisId 收益成本分析ID
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean initializePricingPlans(Long applicationId, Long benefitAnalysisId) {
        // 先删除已有的报价计划
        deletePricingPlansByApplicationId(applicationId);

        // 获取收益成本分析信息
        ProjectBenefitAnalysis benefitAnalysis = projectBenefitAnalysisService.getById(benefitAnalysisId);
        if (benefitAnalysis == null) {
            return false;
        }

        // 获取工作项列表
        List<ProjectWorkItem> workItems = workItemMapper.selectWorkItemsByApplicationId(applicationId);
        if (workItems == null || workItems.isEmpty()) {
            return false;
        }

        // 创建报价计划列表
        List<ProjectPricingPlan> pricingPlans = new ArrayList<>();

        // 计算总工作量
        int totalWorkload = workItems.stream()
                .mapToInt(ProjectWorkItem::getWorkload)
                .sum();

        // 从工作项中提取数据创建报价计划
        for (ProjectWorkItem workItem : workItems) {
            ProjectPricingPlan pricingPlan = new ProjectPricingPlan();
            pricingPlan.setApplicationId(applicationId);
            pricingPlan.setBenefitAnalysisId(benefitAnalysisId);
            pricingPlan.setCategory(workItem.getCategory());
            pricingPlan.setModule(workItem.getModule());
            pricingPlan.setFunctionCategory(workItem.getFunctionCategory());
            pricingPlan.setFunctionDescription(workItem.getFunctionDescription());
            pricingPlan.setWorkload(workItem.getWorkload());
            pricingPlan.setStaffName(workItem.getAssignedTo());
            pricingPlan.setStaffId(workItem.getAssignedUserId());
            pricingPlan.setDepartmentName(workItem.getDepartmentName());
            pricingPlan.setDepartmentId(workItem.getDepartmentId());
            pricingPlan.setPositionName(workItem.getPositionName());
            pricingPlan.setPositionId(workItem.getPositionId());

            // 根据员工ID获取基本工资，计算成本单价 = (基本工资+岗位工资+绩效工资+社保) / 22
            BigDecimal costUnitPrice = calculateCostUnitPrice(workItem.getAssignedUserId(), workItem.getAssignedTo(), workItem.getPositionName());
            pricingPlan.setCostUnitPrice(costUnitPrice);

            // 设置状态为草稿
            pricingPlan.setStatus("DRAFT");

            // 设置备注
            pricingPlan.setRemark(workItem.getNote());

            pricingPlans.add(pricingPlan);
        }

        // 批量插入报价计划
        boolean result = batchInsertPricingPlans(pricingPlans);
        
        // 如果插入成功，计算整体报价和税费
        if (result) {
            calculateOverallPricing(applicationId, benefitAnalysisId, totalWorkload);
        }
        
        return result;
    }
    
    /**
     * 计算成本单价 = 基本工资 / 22
     * 
     * @param employeeId 员工ID
     * @param employeeName 员工姓名
     * @param positionName 岗位名称
     * @return 成本单价
     */
    private BigDecimal calculateCostUnitPrice(String employeeId, String employeeName, String positionName) {
        // 默认成本单价
        BigDecimal defaultCostUnitPrice = new BigDecimal("1000.00");
        
        // 如果员工ID为空，返回默认值
        if (employeeId == null || employeeId.isEmpty()) {
            return defaultCostUnitPrice;
        }
        
        // 查询员工工资信息
        EmployeeSalary salary = employeeSalaryMapper.selectEmployeeSalaryByEmployeeId(employeeId);
        
        // 如果找到工资信息，计算成本单价 = (基本工资+岗位工资+绩效工资+社保) / 22
        if (salary != null && salary.getBasicSalary() != null) {
            BigDecimal totalSalary = salary.getBasicSalary();
            
            // 添加岗位工资
            if (salary.getPositionSalary() != null) {
                totalSalary = totalSalary.add(salary.getPositionSalary());
            }
            
            // 添加绩效工资
            if (salary.getPerformanceSalary() != null) {
                totalSalary = totalSalary.add(salary.getPerformanceSalary());
            }
            
            // 添加社保
            if (salary.getSocialSecurity() != null) {
                totalSalary = totalSalary.add(salary.getSocialSecurity());
            }
            
            return totalSalary.divide(new BigDecimal(WORK_DAYS_PER_MONTH), 2, RoundingMode.HALF_UP);
        }
        
        // 如果没有找到工资信息，根据岗位名称估算基本工资
        BigDecimal baseSalary = getEstimatedBaseSalaryByPosition(positionName);
        
        // 计算成本单价 = 基本工资 / 22
        return baseSalary.divide(new BigDecimal(WORK_DAYS_PER_MONTH), 2, RoundingMode.HALF_UP);
    }
    
    /**
     * 根据岗位名称估算基本工资
     * 
     * @param positionName 岗位名称
     * @return 估算的基本工资
     */
    private BigDecimal getEstimatedBaseSalaryByPosition(String positionName) {
        // 根据岗位名称模拟基本工资数据
        if (positionName == null) {
            return new BigDecimal("6000");
        }
        
        if (positionName.contains("经理") || positionName.contains("主管")) {
            return new BigDecimal("8000");
        } else if (positionName.contains("架构师") || positionName.contains("高级")) {
            return new BigDecimal("7500");
        } else if (positionName.contains("工程师") || positionName.contains("开发")) {
            return new BigDecimal("6500");
        } else if (positionName.contains("设计")) {
            return new BigDecimal("6000");
        } else if (positionName.contains("测试")) {
            return new BigDecimal("5500");
        } else {
            return new BigDecimal("5000");
        }
    }
    
    /**
     * 计算整体报价和税费
     * 
     * @param applicationId 立项申请ID
     * @param benefitAnalysisId 收益成本分析ID
     * @param totalWorkload 总工作量
     */
    private void calculateOverallPricing(Long applicationId, Long benefitAnalysisId, int totalWorkload) {
        // 获取所有报价计划
        List<ProjectPricingPlan> pricingPlans = pricingPlanMapper.selectPricingPlansByApplicationId(applicationId);
        if (pricingPlans == null || pricingPlans.isEmpty()) {
            return;
        }
        
        // 从系统配置中获取税率和直接税的值
        String taxRateConfig = sysConfigService.selectConfigByKey("project.tax.rate");
        String directTaxConfig = sysConfigService.selectConfigByKey("project.tax.direct.tax");
        
        // 获取收益成本分析信息
        ProjectBenefitAnalysis benefitAnalysis = projectBenefitAnalysisService.getById(benefitAnalysisId);
        if (benefitAnalysis == null) {
            return;
        }
        
        // 确定使用的税率
        BigDecimal taxRate;
        if (StringUtils.isNotEmpty(taxRateConfig)) {
            taxRate = new BigDecimal(taxRateConfig);
        } else if (benefitAnalysis.getTaxRate() != null) {
            taxRate = benefitAnalysis.getTaxRate();
        } else {
            taxRate = new BigDecimal("3"); // 默认税率3%
        }
        
        // 1. 计算总工作量
        if (totalWorkload <= 0) {
            totalWorkload = pricingPlans.stream()
                    .mapToInt(ProjectPricingPlan::getWorkload)
                    .sum();
            
            if (totalWorkload <= 0) {
                return; // 无法继续计算
            }
        }
        
        // 2. 使用人均产值金额作为总报价
        BigDecimal totalQuote = benefitAnalysis.getPerCapitaOutputAmount();
        if (totalQuote == null || totalQuote.compareTo(BigDecimal.ZERO) <= 0) {
            // 如果人均产值金额为空或小于等于0，则使用默认计算方式
            // 设置初始报价单价为成本单价的1.2倍
            for (ProjectPricingPlan pricingPlan : pricingPlans) {
                if (pricingPlan.getCostUnitPrice() != null) {
                    pricingPlan.setQuoteUnitPrice(pricingPlan.getCostUnitPrice().multiply(new BigDecimal("1.2")).setScale(2, RoundingMode.HALF_UP));
                    calculateAmounts(pricingPlan);
                }
            }
            
            // 计算报价共计（所有项目的报价合计之和）
            totalQuote = pricingPlans.stream()
                    .map(ProjectPricingPlan::getQuoteTotal)
                    .filter(quote -> quote != null)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
        }
        
        // 3. 计算税费 = 报价共计 × 税率
        BigDecimal taxRateDecimal = taxRate.divide(new BigDecimal("100"), 4, RoundingMode.HALF_UP);
        BigDecimal taxAmount = totalQuote.multiply(taxRateDecimal).setScale(2, RoundingMode.HALF_UP);
        
        // 4. 计算直接税 = 报价共计 × 直接税比例
        BigDecimal directTaxRate = BigDecimal.ZERO;
        if (StringUtils.isNotEmpty(directTaxConfig)) {
            directTaxRate = new BigDecimal(directTaxConfig);
        } else {
            directTaxRate = new BigDecimal("0"); // 默认直接税为0%
        }
        
        BigDecimal directTaxRateDecimal = directTaxRate.divide(new BigDecimal("100"), 4, RoundingMode.HALF_UP);
        BigDecimal directTaxAmount = totalQuote.multiply(directTaxRateDecimal).setScale(2, RoundingMode.HALF_UP);
        
        // 5. 计算小计报价合计 = 报价共计 - 税费 - 直接税
        BigDecimal subtotalQuote = totalQuote.subtract(taxAmount).subtract(directTaxAmount);
        
        // 5. 计算每人每日报价单价 = 小计报价合计 ÷ 总工作量
        BigDecimal unitQuotePrice = BigDecimal.ZERO;
        if (totalWorkload > 0) {
            unitQuotePrice = subtotalQuote.divide(new BigDecimal(totalWorkload), 2, RoundingMode.HALF_UP);
        }
        
        // 6. 更新每个报价计划的报价单价
        for (ProjectPricingPlan pricingPlan : pricingPlans) {
            // 设置税率
            pricingPlan.setTaxRate(taxRate);
            
            // 设置报价单价 = 小计报价合计 ÷ 总工作量
            pricingPlan.setQuoteUnitPrice(unitQuotePrice);
            
            // 重新计算金额
            calculateAmounts(pricingPlan);
            
            // 设置税费和小计报价合计
            if (pricingPlan.getQuoteTotal() != null) {
                // 按比例分配税费
                BigDecimal planTaxAmount = BigDecimal.ZERO;
                BigDecimal planDirectTaxAmount = BigDecimal.ZERO;
                if (totalQuote.compareTo(BigDecimal.ZERO) > 0) {
                    // 计算税费分配
                    planTaxAmount = pricingPlan.getQuoteTotal()
                            .divide(totalQuote, 6, RoundingMode.HALF_UP)
                            .multiply(taxAmount)
                            .setScale(2, RoundingMode.HALF_UP);
                    
                    // 计算直接税分配
                    planDirectTaxAmount = pricingPlan.getQuoteTotal()
                            .divide(totalQuote, 6, RoundingMode.HALF_UP)
                            .multiply(directTaxAmount)
                            .setScale(2, RoundingMode.HALF_UP);
                }
                pricingPlan.setTaxAmount(planTaxAmount);
                
                // 设置直接税相关字段
                pricingPlan.setDirectTaxRate(directTaxRate);
                pricingPlan.setDirectTaxAmount(planDirectTaxAmount);
                
                // 计算小计报价合计 = 报价合计 - 税费 - 直接税
                pricingPlan.setSubtotalQuote(pricingPlan.getQuoteTotal().subtract(planTaxAmount).subtract(planDirectTaxAmount));
            }
            
            // 更新报价计划
            pricingPlanMapper.updateById(pricingPlan);
        }
    }
    
    /**
     * 计算报价计划金额
     * 
     * @param pricingPlan 报价计划
     */
    private void calculateAmounts(ProjectPricingPlan pricingPlan) {
        // 计算成本合计 = 成本单价 * 工作量
        if (pricingPlan.getCostUnitPrice() != null && pricingPlan.getWorkload() != null) {
            BigDecimal costTotal = pricingPlan.getCostUnitPrice().multiply(new BigDecimal(pricingPlan.getWorkload()));
            pricingPlan.setCostTotal(costTotal);
        }
        
        // 计算报价合计 = 报价单价 * 工作量
        if (pricingPlan.getQuoteUnitPrice() != null && pricingPlan.getWorkload() != null) {
            BigDecimal quoteTotal = pricingPlan.getQuoteUnitPrice().multiply(new BigDecimal(pricingPlan.getWorkload()));
            pricingPlan.setQuoteTotal(quoteTotal);
        }
        
        // 计算利润 = 报价单价 - 成本单价
        if (pricingPlan.getQuoteUnitPrice() != null && pricingPlan.getCostUnitPrice() != null) {
            BigDecimal profit = pricingPlan.getQuoteUnitPrice().subtract(pricingPlan.getCostUnitPrice());
            pricingPlan.setProfit(profit);
        }
        
        // 计算利润合计 = 报价合计 - 成本合计
        if (pricingPlan.getQuoteTotal() != null && pricingPlan.getCostTotal() != null) {
            BigDecimal profitTotal = pricingPlan.getQuoteTotal().subtract(pricingPlan.getCostTotal());
            pricingPlan.setProfitTotal(profitTotal);
        }
        
        // 计算利润率 = 利润合计 / 报价合计 * 100%
        if (pricingPlan.getProfitTotal() != null && pricingPlan.getQuoteTotal() != null 
                && pricingPlan.getQuoteTotal().compareTo(BigDecimal.ZERO) > 0) {
            BigDecimal profitRate = pricingPlan.getProfitTotal().divide(pricingPlan.getQuoteTotal(), 4, RoundingMode.HALF_UP)
                    .multiply(new BigDecimal("100")).setScale(2, RoundingMode.HALF_UP);
            pricingPlan.setProfitRate(profitRate);
        }
    }

    /**
     * 批量修改报价计划
     *
     * @param pricingPlans 报价计划列表
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean batchUpdatePricingPlan(List<ProjectPricingPlan> pricingPlans) {

        if (pricingPlans == null || pricingPlans.isEmpty()) {
            return false;
        }
        //删除原有的
//        deletePricingPlansByApplicationId(pricingPlans.get(0).getApplicationId());
        boolean result = true;
        for (ProjectPricingPlan pricingPlan : pricingPlans) {
            // 设置更新者信息
            pricingPlan.setUpdateBy(SecurityUtils.getUsername());
            pricingPlan.setUpdateUserId(SecurityUtils.getUserId().toString());
            pricingPlan.setUpdateTime(DateUtils.getNowDate());
            
            if (pricingPlanMapper.updateById(pricingPlan) <= 0) {
                result = false;
            }
        }
        return result;
    }
}