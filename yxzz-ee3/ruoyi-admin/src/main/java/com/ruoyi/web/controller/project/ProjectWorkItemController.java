package com.ruoyi.web.controller.project;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.annotation.RequiresPermissions;
import com.ruoyi.dev.domain.ProjectWorkItem;
import com.ruoyi.dev.domain.dto.ProjectWorkItemBatchDTO;
import com.ruoyi.dev.service.project.IProjectWorkItemService;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.*;

/**
 * 项目工作项Controller
 *
 * @author yxzz
 */
@RestController
@RequestMapping("/project/workitem")
public class ProjectWorkItemController extends BaseController {
    
    @Autowired
    private IProjectWorkItemService projectWorkItemService;

    /**
     * 获取工作项列表
     */
    @RequiresPermissions("project:workitem:list")
    @GetMapping("/list/{applicationId}")
    public AjaxResult list(@PathVariable("applicationId") Long applicationId) {
        List<ProjectWorkItem> list = projectWorkItemService.listWorkItemsByApplicationId(applicationId);
        return success(list);
    }

    /**
     * 导出工作项列表
     */
    @RequiresPermissions("project:workitem:export")
    @Log(title = "项目工作项", businessType = BusinessType.EXPORT)
    @PostMapping("/export/{applicationId}")
    public void export(HttpServletResponse response, @PathVariable("applicationId") Long applicationId) {
        List<ProjectWorkItem> list = projectWorkItemService.listWorkItemsByApplicationId(applicationId);
        ExcelUtil<ProjectWorkItem> util = new ExcelUtil<>(ProjectWorkItem.class);
        util.exportExcel(response, list, "项目工作项");
    }

    
    /**
     * 获取自定义导入模板（易服务迁移）
     * 
     * @param applicationId 立项申请ID
     * @param response HTTP响应
     * @throws IOException IO异常
     */
    @RequiresPermissions("project:workitem:import")
    @GetMapping("/customImportTemplate/{applicationId}")
    public void getCustomImportTemplate(@PathVariable("applicationId") Long applicationId, HttpServletResponse response) throws IOException {
        // 从静态资源目录加载模板
        try (InputStream is = new ClassPathResource("static/导入模版.xlsx").getInputStream();
             Workbook workbook = new XSSFWorkbook(is)) {
            
            // 获取第一个工作表
            Sheet sheet = workbook.getSheetAt(0);
            
            // 获取项目信息
            Map<String, Object> projectInfo = projectWorkItemService.getProjectInfoByApplicationId(applicationId);
            String projectName = projectInfo != null && projectInfo.get("projectName") != null ? 
                                projectInfo.get("projectName").toString() : "";
            String customerName = projectInfo != null && projectInfo.get("customerName") != null ? 
                                 projectInfo.get("customerName").toString() : "";
            String contactPerson = projectInfo != null && projectInfo.get("contactPerson") != null ? 
                                  projectInfo.get("contactPerson").toString() : "";
            String applicationDate = projectInfo != null && projectInfo.get("application_date") != null ? 
                                  projectInfo.get("application_date").toString() : DateUtils.getDate();
            
            // 获取第2行
            Row row2 = sheet.getRow(1);
            if (row2 == null) row2 = sheet.createRow(1);

            // C2 填充 customerName
            Cell c2 = row2.getCell(2);
            if (c2 == null) c2 = row2.createCell(2);
            c2.setCellValue(customerName);
            CellStyle c2Style = workbook.createCellStyle();
            if (c2.getCellStyle() != null) c2Style.cloneStyleFrom(c2.getCellStyle());
            c2Style.setAlignment(HorizontalAlignment.CENTER);
            c2Style.setVerticalAlignment(VerticalAlignment.CENTER);
            c2.setCellStyle(c2Style);

            // G2 填充 contactPerson
            Cell g2 = row2.getCell(6);
            if (g2 == null) g2 = row2.createCell(6);
            g2.setCellValue(contactPerson);
            CellStyle g2Style = workbook.createCellStyle();
            if (g2.getCellStyle() != null) g2Style.cloneStyleFrom(g2.getCellStyle());
            g2Style.setAlignment(HorizontalAlignment.CENTER);
            g2Style.setVerticalAlignment(VerticalAlignment.CENTER);
            g2.setCellStyle(g2Style);

            // J2 填充 applicationDate
            Cell j2 = row2.getCell(9);
            if (j2 == null) j2 = row2.createCell(9);
            j2.setCellValue(applicationDate);
            CellStyle j2Style = workbook.createCellStyle();
            if (j2.getCellStyle() != null) j2Style.cloneStyleFrom(j2.getCellStyle());
            j2Style.setAlignment(HorizontalAlignment.CENTER);
            j2Style.setVerticalAlignment(VerticalAlignment.CENTER);
            j2.setCellStyle(j2Style);

            // B3 填充 projectName，微软雅黑14号，加粗
            Row row3 = sheet.getRow(2);
            if (row3 == null) row3 = sheet.createRow(2);
            Cell b3 = row3.getCell(1);
            if (b3 == null) b3 = row3.createCell(1);
            b3.setCellValue(projectName);
            CellStyle b3Style = workbook.createCellStyle();
            if (b3.getCellStyle() != null) b3Style.cloneStyleFrom(b3.getCellStyle());
            Font font = workbook.createFont();
            font.setFontName("微软雅黑");
            font.setFontHeightInPoints((short) 14);
            font.setBold(true);
            b3Style.setFont(font);
            b3Style.setAlignment(HorizontalAlignment.CENTER);
            b3Style.setVerticalAlignment(VerticalAlignment.CENTER);
            b3.setCellStyle(b3Style);
            
            // 设置响应头
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            String encodedFilename = URLEncoder.encode(projectName + "工作项.xlsx", "UTF-8").replaceAll("\\+", "%20");
            response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + encodedFilename);
            
            // 写入响应输出流
            workbook.write(response.getOutputStream());
        }
    }
    
    /**
     * 安全地添加合并区域，先移除任何重叠的区域
     * 
     * @param sheet 工作表
     * @param region 要添加的合并区域
     */
    private void safelyAddMergedRegion(Sheet sheet, CellRangeAddress region) {
        // 检查区域是否至少包含2个单元格
        boolean isSingleCell = (region.getFirstRow() == region.getLastRow() && 
                              region.getFirstColumn() == region.getLastColumn());
        
        // 如果是单个单元格，不进行合并
        if (isSingleCell) {
            return;
        }
        
        // 先移除任何重叠的区域
        removeOverlappingMergedRegions(sheet, region);
        
        // 添加新的合并区域
        sheet.addMergedRegion(region);
    }
    
    /**
     * 移除与指定区域重叠的所有合并区域
     * 
     * @param sheet 工作表
     * @param newRegion 新的合并区域
     */
    private void removeOverlappingMergedRegions(Sheet sheet, CellRangeAddress newRegion) {
        for (int i = sheet.getNumMergedRegions() - 1; i >= 0; i--) {
            CellRangeAddress existingRegion = sheet.getMergedRegion(i);
            
            // 检查是否有重叠
            if (regionsOverlap(existingRegion, newRegion)) {
                sheet.removeMergedRegion(i);
            }
        }
    }
    
    /**
     * 检查两个合并区域是否重叠
     * 
     * @param region1 第一个区域
     * @param region2 第二个区域
     * @return 如果重叠返回true，否则返回false
     */
    private boolean regionsOverlap(CellRangeAddress region1, CellRangeAddress region2) {
        // 检查行是否重叠
        boolean rowsOverlap = !(region1.getLastRow() < region2.getFirstRow() || 
                                region1.getFirstRow() > region2.getLastRow());
        
        // 检查列是否重叠
        boolean colsOverlap = !(region1.getLastColumn() < region2.getFirstColumn() || 
                               region1.getFirstColumn() > region2.getLastColumn());
        
        // 如果行和列都重叠，则区域重叠
        return rowsOverlap && colsOverlap;
    }

    
    /**
     * 获取空白自定义导入模板（易服务迁移）
     */
    @RequiresPermissions("project:workitem:import")
    @GetMapping("/customImportTemplate")
    public void getBlankCustomImportTemplate(HttpServletResponse response) throws IOException {
        // 从静态资源目录加载模板
        try (InputStream is = new ClassPathResource("static/导入模版.xlsx").getInputStream();
             Workbook workbook = new XSSFWorkbook(is)) {
            
            // 获取第一个工作表
            Sheet sheet = workbook.getSheetAt(0);
            
            // 确保有客户信息行（第2行）
            Row customerRow = sheet.getRow(1);
            if (customerRow == null) {
                customerRow = sheet.createRow(1);
            }
            
            // C2列 客户名称
            Cell customerNameLabel = customerRow.getCell(1);
            if (customerNameLabel == null) {
                customerNameLabel = customerRow.createCell(1);
            }
            customerNameLabel.setCellValue("客户名称:");
            
            // G2列 联络人
            Cell contactLabel = customerRow.getCell(5);
            if (contactLabel == null) {
                contactLabel = customerRow.createCell(5);
            }
            contactLabel.setCellValue("联络人:");
            
            // I2列 评估日期
            Cell dateLabel = customerRow.getCell(8);
            if (dateLabel == null) {
                dateLabel = customerRow.createCell(8);
            }
            dateLabel.setCellValue("评估日期:");
            
            // A3行 项目名称
            Row titleRow = sheet.getRow(2);
            if (titleRow == null) {
                titleRow = sheet.createRow(2);
            }
            
            // 检查并删除所有与第3行相关的合并区域
            for (int i = sheet.getNumMergedRegions() - 1; i >= 0; i--) {
                CellRangeAddress region = sheet.getMergedRegion(i);
                if (region.getFirstRow() == 2) {
                    sheet.removeMergedRegion(i);
                }
            }
            
            Cell titleCell = titleRow.getCell(0);
            if (titleCell == null) {
                titleCell = titleRow.createCell(0);
            }
            
            // 获取原有样式并设置字体和对齐方式
            CellStyle existingTitleStyle = titleCell.getCellStyle();
            if (existingTitleStyle != null) {
                CellStyle titleStyle = workbook.createCellStyle();
                titleStyle.cloneStyleFrom(existingTitleStyle);
                
                // 只修改字体和对齐方式，保留边框样式
                Font titleFont = workbook.createFont();
                titleFont.setFontName("微软雅黑");
                titleFont.setBold(true);
                titleFont.setFontHeightInPoints((short) 14);
                titleStyle.setFont(titleFont);
                titleStyle.setAlignment(HorizontalAlignment.CENTER);
                titleStyle.setVerticalAlignment(VerticalAlignment.CENTER);
                
                titleCell.setCellStyle(titleStyle);
            }
            
            titleCell.setCellValue("项目名称");
            
            // 合并A3-L3单元格
            sheet.addMergedRegion(new CellRangeAddress(2, 2, 0, 11));
            
            // 设置响应头
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            String encodedFilename = URLEncoder.encode("导入模版.xlsx", "UTF-8").replaceAll("\\+", "%20");
            response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + encodedFilename);
            
            // 写入响应输出流
            workbook.write(response.getOutputStream());
        }
    }

    
    /**
     * 导入自定义格式的工作项数据（易服务迁移）
     * 
     * @param file 导入文件
     * @param applicationId 立项申请ID
     * @return 结果
     * @throws Exception 异常信息
     */
    @RequiresPermissions("project:workitem:import")
    @Log(title = "项目工作项", businessType = BusinessType.IMPORT)
    @PostMapping("/importCustomData/{applicationId}")
    public AjaxResult importCustomData(@RequestParam("file") MultipartFile file, 
                                      @PathVariable("applicationId") Long applicationId) throws Exception {
        List<ProjectWorkItem> workItems = new ArrayList<>();
        int successCount = 0;
        int failCount = 0;
        StringBuilder failMsg = new StringBuilder();
        
        try (InputStream is = file.getInputStream();
             Workbook workbook = new XSSFWorkbook(is)) {
            
            // 获取第一个工作表
            Sheet sheet = workbook.getSheetAt(0);
            
            // 从第6行开始读取数据
            int startRow = 5;
            int lastRow = sheet.getLastRowNum();
            
            // 预处理所有合并单元格，创建一个映射表来存储合并单元格的值
            Map<String, String> mergedRegionValues = new HashMap<>();
            for (int i = 0; i < sheet.getNumMergedRegions(); i++) {
                CellRangeAddress region = sheet.getMergedRegion(i);
                // 获取合并区域的第一个单元格的值
                Row firstRow = sheet.getRow(region.getFirstRow());
                if (firstRow != null) {
                    Cell firstCell = firstRow.getCell(region.getFirstColumn());
                    if (firstCell != null) {
                        String value = getCellStringValue(firstCell);
                        // 为合并区域中的每个单元格存储这个值
                        for (int r = region.getFirstRow(); r <= region.getLastRow(); r++) {
                            for (int c = region.getFirstColumn(); c <= region.getLastColumn(); c++) {
                                mergedRegionValues.put(r + ":" + c, value);
                            }
                        }
                    }
                }
            }
            
            // 存储上一行的非空值，用于填充当前行的空值
            Map<Integer, String> lastNonEmptyValues = new HashMap<>();
            
            for (int i = startRow; i <= lastRow; i++) {
                Row row = sheet.getRow(i);
                if (row == null) {
                    continue;
                }
                
                try {
                    // 检查是否是空行（所有关键列都为空）
                    boolean isEmptyRow = true;
                    for (int j = 1; j <= 4; j++) { // 检查B-E列
                        String cellValue = getCellValueWithMerged(row, j, mergedRegionValues);
                        if (cellValue != null && !cellValue.trim().isEmpty()) {
                            isEmptyRow = false;
                            break;
                        }
                    }
                    
                    if (isEmptyRow) {
                        continue;
                    }
                    
                    ProjectWorkItem workItem = new ProjectWorkItem();
                    
                    // B列为类别
                    String category = getCellValueWithMerged(row, 1, mergedRegionValues);
                    if (category != null && !category.trim().isEmpty()) {
                        workItem.setCategory(category);
                        lastNonEmptyValues.put(1, category);
                    } else if (lastNonEmptyValues.containsKey(1)) {
                        // 如果当前单元格为空，使用上一个非空值
                        workItem.setCategory(lastNonEmptyValues.get(1));
                    }
                    
                    // C列为模块
                    String module = getCellValueWithMerged(row, 2, mergedRegionValues);
                    if (module != null && !module.trim().isEmpty()) {
                        workItem.setModule(module);
                        lastNonEmptyValues.put(2, module);
                    } else if (lastNonEmptyValues.containsKey(2)) {
                        workItem.setModule(lastNonEmptyValues.get(2));
                    }
                    
                    // D列为功能类别
                    String functionCategory = getCellValueWithMerged(row, 3, mergedRegionValues);
                    if (functionCategory != null && !functionCategory.trim().isEmpty()) {
                        workItem.setFunctionCategory(functionCategory);
                        lastNonEmptyValues.put(3, functionCategory);
                    } else if (lastNonEmptyValues.containsKey(3)) {
                        workItem.setFunctionCategory(lastNonEmptyValues.get(3));
                    }
                    
                    // E列为功能描述
                    String functionDescription = getCellValueWithMerged(row, 4, mergedRegionValues);
                    if (functionDescription != null && !functionDescription.trim().isEmpty()) {
                        workItem.setFunctionDescription(functionDescription);
                    }
                    
                    // H-K列为数量（工作量），取第一个非空值
                    Integer workload = null;
                    for (int j = 7; j <= 10; j++) {
                        Cell cell = row.getCell(j);
                        if (!isCellEmpty(cell)) {
                            try {
                                if (cell.getCellType() == CellType.NUMERIC) {
                                    workload = (int) cell.getNumericCellValue();
                                } else {
                                    String strValue = getCellStringValue(cell);
                                    if (strValue != null && !strValue.trim().isEmpty()) {
                                        workload = Integer.parseInt(strValue.trim());
                                    }
                                }
                                if (workload != null) {
                                    break;
                                }
                            } catch (NumberFormatException e) {
                                // 如果无法解析为数字，继续检查下一列
                            }
                        }
                    }
                    workItem.setWorkload(workload);
                    
                    // J列为备注
                    String note = getCellValueWithMerged(row, 9, mergedRegionValues);
                    if (note != null && !note.trim().isEmpty()) {
                        workItem.setNote(note);
                    }
                    
                    // 检查必填字段是否都已填写
                    if (workItem.getCategory() == null || workItem.getCategory().trim().isEmpty()) {
                        throw new Exception("类别不能为空");
                    }
                    
                    workItems.add(workItem);
                    successCount++;
                } catch (Exception e) {
                    failCount++;
                    String msg = "<br/>第" + (i + 1) + "行数据导入失败：" + e.getMessage();
                    failMsg.append(msg);
                }
            }
        }
        
        Map<String, Object> result;
        if (!workItems.isEmpty()) {
            // 处理导入的数据
            result = projectWorkItemService.importWorkItems(workItems, applicationId);
        } else {
            result = new HashMap<>();
            result.put("successCount", 0);
            result.put("failCount", failCount);
            result.put("msg", failCount > 0 ? failMsg.toString() : "导入数据为空");
        }
        
        return success(result);
    }
    
    /**
     * 获取单元格的值，考虑合并单元格的情况
     */
    private String getCellValueWithMerged(Row row, int columnIndex, Map<String, String> mergedRegionValues) {
        // 检查是否是合并单元格
        String key = row.getRowNum() + ":" + columnIndex;
        if (mergedRegionValues.containsKey(key)) {
            return mergedRegionValues.get(key);
        }
        
        // 不是合并单元格，直接获取值
        Cell cell = row.getCell(columnIndex);
        if (cell != null) {
            return getCellStringValue(cell);
        }
        return null;
    }
    
    /**
     * 获取单元格的字符串值
     */
    private String getCellStringValue(Cell cell) {
        if (cell == null) {
            return null;
        }
        
        cell.setCellType(CellType.STRING);
        return cell.getStringCellValue();
    }
    
    /**
     * 判断单元格是否为空
     */
    private boolean isCellEmpty(Cell cell) {
        return cell == null || cell.getCellType() == CellType.BLANK || 
               (cell.getCellType() == CellType.STRING && cell.getStringCellValue().trim().isEmpty());
    }

    /**
     * 批量新增工作项
     */
    @RequiresPermissions("project:workitem:add")
    @Log(title = "项目工作项", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult batchAdd(@RequestBody ProjectWorkItemBatchDTO batchDTO) {
        boolean result = projectWorkItemService.batchInsertWorkItems(batchDTO);
        
        if (result) {
            Map<String, Object> data = new HashMap<>();
            data.put("successCount", batchDTO.getWorkItems().size());
            data.put("failCount", 0);
            return success(data);
        } else {
            return error("批量新增工作项失败");
        }
    }

    /**
     * 导出工作项列表（使用自定义模板格式）
     */
    @RequiresPermissions("project:workitem:export")
    @Log(title = "项目工作项", businessType = BusinessType.EXPORT)
    @GetMapping("/exportCustom/{applicationId}")
    public void exportCustom(HttpServletResponse response, @PathVariable("applicationId") Long applicationId) throws IOException {
        // 从静态资源目录加载模板
        try (InputStream is = new ClassPathResource("static/需求评估导出模板.xlsx").getInputStream();
             Workbook workbook = new XSSFWorkbook(is)) {
            
            // 获取第一个工作表
            Sheet sheet = workbook.getSheetAt(0);
            
            // 获取项目信息
            Map<String, Object> projectInfo = projectWorkItemService.getProjectInfoByApplicationId(applicationId);
            String projectName = projectInfo != null && projectInfo.get("projectName") != null ? 
                                projectInfo.get("projectName").toString() : "";
            String customerName = projectInfo != null && projectInfo.get("customerName") != null ? 
                                 projectInfo.get("customerName").toString() : "";
            String contactPerson = projectInfo != null && projectInfo.get("contactPerson") != null ? 
                                  projectInfo.get("contactPerson").toString() : "";
            String applicationDate = projectInfo != null && projectInfo.get("application_date") != null ? 
                                  projectInfo.get("application_date").toString() : DateUtils.getDate();
            
            // 确保有客户信息行（第2行）
            Row customerRow = sheet.getRow(1);
            if (customerRow == null) {
                customerRow = sheet.createRow(1);
            }
            
            // C2列 客户名称
            Cell customerNameLabel = customerRow.getCell(1);
            if (customerNameLabel == null) {
                customerNameLabel = customerRow.createCell(1);
            }
            customerNameLabel.setCellValue("客户名称:");
            
            Cell customerNameValue = customerRow.getCell(2);
            if (customerNameValue == null) {
                customerNameValue = customerRow.createCell(2);
            }
            customerNameValue.setCellValue(customerName);
            
            // G2列 联络人
            Cell contactLabel = customerRow.getCell(5);
            if (contactLabel == null) {
                contactLabel = customerRow.createCell(5);
            }
            contactLabel.setCellValue("联络人:");
            
            Cell contactValue = customerRow.getCell(6);
            if (contactValue == null) {
                contactValue = customerRow.createCell(6);
            }
            contactValue.setCellValue(contactPerson);
            
            // I2列 评估日期
            Cell dateCell = customerRow.getCell(8);
            if (dateCell == null) {
                dateCell = customerRow.createCell(8);
            }
            // 保留原有样式
            CellStyle dateCellStyle = dateCell.getCellStyle();
            if (dateCellStyle == null) {
                dateCellStyle = workbook.createCellStyle();
            }
            dateCell.setCellValue("评估日期:" + applicationDate);
            
            // 确保K2有加粗的右边框
            Cell k2Cell = customerRow.getCell(10);
            if (k2Cell == null) {
                k2Cell = customerRow.createCell(10);
            }
            CellStyle k2Style = workbook.createCellStyle();
            // 复制现有样式（如果有）
            if (k2Cell.getCellStyle() != null) {
                k2Style.cloneStyleFrom(k2Cell.getCellStyle());
            }
            k2Style.setBorderRight(BorderStyle.MEDIUM);
            k2Cell.setCellStyle(k2Style);
            
            // A3行 项目名称
            Row titleRow = sheet.getRow(2);
            if (titleRow == null) {
                titleRow = sheet.createRow(2);
            }
            
            // 检查并删除所有与第3行相关的合并区域
            for (int i = sheet.getNumMergedRegions() - 1; i >= 0; i--) {
                CellRangeAddress region = sheet.getMergedRegion(i);
                if (region.getFirstRow() == 2) {
                    sheet.removeMergedRegion(i);
                }
            }
            
            // 创建项目名称单元格
            Cell titleCell = titleRow.getCell(0);
            if (titleCell == null) {
                titleCell = titleRow.createCell(0);
            }
            titleCell.setCellValue(projectName);
            
            // 创建标题样式（居中对齐）
            CellStyle titleCellStyle = workbook.createCellStyle();
            Font titleFont = workbook.createFont();
            titleFont.setFontName("微软雅黑");
            titleFont.setBold(true);
            titleFont.setFontHeightInPoints((short) 14);
            titleCellStyle.setFont(titleFont);
            titleCellStyle.setAlignment(HorizontalAlignment.CENTER);
            titleCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
            titleCellStyle.setBorderTop(BorderStyle.THIN);
            titleCellStyle.setBorderBottom(BorderStyle.THIN);
            titleCellStyle.setBorderLeft(BorderStyle.THIN);
            titleCellStyle.setBorderRight(BorderStyle.THIN);
            
            // 应用标题样式
            titleCell.setCellStyle(titleCellStyle);
            
            // 确保A3-K3的所有单元格都有相同的样式
            for (int col = 0; col <= 10; col++) {
                Cell cell = titleRow.getCell(col);
                if (cell == null) {
                    cell = titleRow.createCell(col);
                }
                cell.setCellStyle(titleCellStyle);
            }
            
            // 合并A3-K3单元格
            sheet.addMergedRegion(new CellRangeAddress(2, 2, 0, 10));
            
            // 获取工作项数据
            List<ProjectWorkItem> workItems = projectWorkItemService.listWorkItemsByApplicationId(applicationId);
            
            // 用于存储所有类别
            Set<String> allCategories = new HashSet<>();
            List<String> sortedCategories = new ArrayList<>();
            
            // 收集所有类别，但不改变原始数据顺序
            if (workItems != null && !workItems.isEmpty()) {
                // 修改排序逻辑：先按原序号排序，再按类别排序
                workItems.sort((a, b) -> {
                    // 首先按序号排序
                    Integer itemNoA = a.getItemNo();
                    Integer itemNoB = b.getItemNo();
                    if (itemNoA == null) itemNoA = 0;
                    if (itemNoB == null) itemNoB = 0;
                    int itemNoCompare = itemNoA.compareTo(itemNoB);
                    
                    if (itemNoCompare != 0) {
                        return itemNoCompare;
                    }
                    
                    // 如果序号相同，则按类别排序
                    String categoryA = a.getCategory() != null ? a.getCategory() : "";
                    String categoryB = b.getCategory() != null ? b.getCategory() : "";
                    return categoryA.compareTo(categoryB);
                });
                
                // 收集所有类别
                for (ProjectWorkItem item : workItems) {
                    String category = item.getCategory() != null ? item.getCategory() : "";
                    allCategories.add(category);
                }
                
                // 将类别转换为列表并保持原始顺序
                Map<String, Integer> categoryFirstAppearance = new HashMap<>();
                // 创建一个有序的类别列表，按照它们在排序后数据中的首次出现顺序
                List<String> orderedCategories = new ArrayList<>();
                
                for (int i = 0; i < workItems.size(); i++) {
                    String category = workItems.get(i).getCategory() != null ? workItems.get(i).getCategory() : "";
                    if (!categoryFirstAppearance.containsKey(category)) {
                        categoryFirstAppearance.put(category, i);
                        orderedCategories.add(category); // 按首次出现顺序添加类别
                    }
                }
                
                // 使用有序类别列表替代排序后的类别列表
                sortedCategories = orderedCategories;
                
                // 为每个类别分配一个序号，按照它们在排序后数据中的首次出现顺序
                Map<String, Integer> categorySequenceMap = new HashMap<>();
                int seqNo = 1;
                for (String category : sortedCategories) {
                    categorySequenceMap.put(category, seqNo++);
                }
                
                // 不对原始数据进行排序，只为显示序号做处理
                String currentCategory = null;
                
                for (int i = 0; i < workItems.size(); i++) {
                    ProjectWorkItem item = workItems.get(i);
                    String category = item.getCategory() != null ? item.getCategory() : "";
                    
                    // 如果是新类别，更新序号
                    if (!category.equals(currentCategory)) {
                        currentCategory = category;
                        // 获取类别对应的序号
                        Integer categorySeq = categorySequenceMap.get(category);
                        
                        // 设置该类别第一个工作项的显示序号
                        item.setDisplaySequence(categorySeq);
                    } else {
                        // 同一类别的后续工作项，显示序号为null
                        item.setDisplaySequence(null);
                    }
                }
            }
            
            // 从第6行开始填充数据
            int startRow = 5; // Excel中的第6行，索引从0开始
            
            // 先删除现有的数据行（如果有）
            for (int i = sheet.getLastRowNum(); i >= startRow; i--) {
                Row row = sheet.getRow(i);
                if (row != null) {
                    sheet.removeRow(row);
                }
            }
            
            // 创建数据行样式
            // B、C列：微软雅黑10号加粗
            CellStyle bcBoldStyle = workbook.createCellStyle();
            bcBoldStyle.setBorderTop(BorderStyle.THIN);
            bcBoldStyle.setBorderBottom(BorderStyle.THIN);
            bcBoldStyle.setBorderLeft(BorderStyle.THIN);
            bcBoldStyle.setBorderRight(BorderStyle.THIN);
            Font bcFont = workbook.createFont();
            bcFont.setFontName("微软雅黑");
            bcFont.setFontHeightInPoints((short) 10);
            bcFont.setBold(true);
            bcBoldStyle.setFont(bcFont);
            bcBoldStyle.setVerticalAlignment(VerticalAlignment.CENTER);

            // 其他列：微软雅黑10号常规
            CellStyle normalStyle = workbook.createCellStyle();
            normalStyle.setBorderTop(BorderStyle.THIN);
            normalStyle.setBorderBottom(BorderStyle.THIN);
            normalStyle.setBorderLeft(BorderStyle.THIN);
            normalStyle.setBorderRight(BorderStyle.THIN);
            Font normalFont = workbook.createFont();
            normalFont.setFontName("微软雅黑");
            normalFont.setFontHeightInPoints((short) 10);
            normalFont.setBold(false);
            normalStyle.setFont(normalFont);
            normalStyle.setVerticalAlignment(VerticalAlignment.CENTER);
            
            // K列：只有边框，没有其他样式
            CellStyle kColStyle = workbook.createCellStyle();
            kColStyle.setBorderTop(BorderStyle.THIN);
            kColStyle.setBorderBottom(BorderStyle.THIN);
            kColStyle.setBorderLeft(BorderStyle.THIN);
            kColStyle.setBorderRight(BorderStyle.THIN);
            
            // 合计行样式
            CellStyle totalStyle = workbook.createCellStyle();
            totalStyle.setBorderTop(BorderStyle.THIN);
            totalStyle.setBorderBottom(BorderStyle.THIN);
            totalStyle.setBorderLeft(BorderStyle.THIN);
            totalStyle.setBorderRight(BorderStyle.THIN);
            Font totalFont = workbook.createFont();
            totalFont.setFontName("微软雅黑");
            totalFont.setFontHeightInPoints((short) 10);
            totalFont.setBold(true);
            totalStyle.setFont(totalFont);
            totalStyle.setAlignment(HorizontalAlignment.CENTER);
            totalStyle.setVerticalAlignment(VerticalAlignment.CENTER);
            
            // 计算工作量合计
            int totalWorkload = 0;
            
            // 填充数据
            if (workItems != null && !workItems.isEmpty()) {
                int currentRow = startRow;
                String currentCategory = null;
                int categoryStartRow = startRow;
                
                // 直接遍历已排序的工作项列表
                for (int i = 0; i < workItems.size(); i++) {
                    ProjectWorkItem item = workItems.get(i);
                    Row row = sheet.createRow(currentRow);
                    
                    String category = item.getCategory() != null ? item.getCategory() : "";
                    
                    // 检查是否是新类别的开始
                    boolean isNewCategory = !category.equals(currentCategory);
                    if (isNewCategory) {
                        // 如果前一个类别有多个工作项，需要合并单元格
                        if (currentCategory != null && currentRow > categoryStartRow) {
                            // 合并前一个类别的A列单元格
                            safelyAddMergedRegion(sheet, new CellRangeAddress(categoryStartRow, currentRow - 1, 0, 0));
                            
                            // 合并前一个类别的B列单元格
                            safelyAddMergedRegion(sheet, new CellRangeAddress(categoryStartRow, currentRow - 1, 1, 1));
                        }
                        
                        // 更新当前类别和类别开始行
                        currentCategory = category;
                        categoryStartRow = currentRow;
                    }
                    
                    // 序号 - A列，只在类别的第一行显示序号
                    Cell cellNo = row.createCell(0);
                    if (item.getDisplaySequence() != null) {
                        cellNo.setCellValue(item.getDisplaySequence());
                    } else {
                        cellNo.setCellValue("");
                    }
                    cellNo.setCellStyle(normalStyle);
                    
                    // 类别 - B列
                    Cell cellCategory = row.createCell(1);
                    cellCategory.setCellValue(category);
                    cellCategory.setCellStyle(bcBoldStyle);
                    
                    // 模块 - C列
                    Cell cellModule = row.createCell(2);
                    String module = item.getModule() != null ? item.getModule() : "";
                    cellModule.setCellValue(module);
                    cellModule.setCellStyle(bcBoldStyle);
                    
                    // 功能类别 - D列
                    Cell cellFunctionCategory = row.createCell(3);
                    String functionCategory = item.getFunctionCategory() != null ? item.getFunctionCategory() : "";
                    cellFunctionCategory.setCellValue(functionCategory);
                    cellFunctionCategory.setCellStyle(normalStyle);
                    
                    // 功能描述 - E列
                    Cell cellFunctionDescription = row.createCell(4);
                    String functionDescription = item.getFunctionDescription() != null ? item.getFunctionDescription() : "";
                    cellFunctionDescription.setCellValue(functionDescription);
                    cellFunctionDescription.setCellStyle(normalStyle);
                    
                    // 工作量/数量 - H列
                    Cell cellWorkload = row.createCell(7);
                    if (item.getWorkload() != null) {
                        cellWorkload.setCellValue(item.getWorkload());
                        totalWorkload += item.getWorkload();
                    } else {
                        cellWorkload.setCellValue(0);
                    }
                    cellWorkload.setCellStyle(normalStyle);
                    
                    // 人员姓名 - I列
                    Cell cellAssignedTo = row.createCell(8);
                    String assignedTo = item.getAssignedTo() != null ? item.getAssignedTo() : "";
                    cellAssignedTo.setCellValue(assignedTo);
                    cellAssignedTo.setCellStyle(normalStyle);
                    
                    // 备注 - J列
                    Cell cellNote = row.createCell(9);
                    String note = item.getNote() != null ? item.getNote() : "";
                    cellNote.setCellValue(note);
                    cellNote.setCellStyle(normalStyle);
                    
                    // 其余未填充的列也设置样式
                    for (int col = 0; col <= 10; col++) {
                        Cell c = row.getCell(col);
                        if (c == null) {
                            c = row.createCell(col);
                        }
                        
                        if (col == 1 || col == 2) {
                            c.setCellStyle(bcBoldStyle);
                        } else if (col == 10) { // K列 - 只设置边框
                            c.setCellStyle(kColStyle);
                        } else {
                            c.setCellStyle(normalStyle);
                        }
                    }
                    
                    currentRow++;
                    
                    // 如果是最后一个工作项，检查是否需要合并单元格
                    if (i == workItems.size() - 1 && currentRow > categoryStartRow) {
                        // 合并最后一个类别的A列单元格
                        safelyAddMergedRegion(sheet, new CellRangeAddress(categoryStartRow, currentRow - 1, 0, 0));
                        
                        // 合并最后一个类别的B列单元格
                        safelyAddMergedRegion(sheet, new CellRangeAddress(categoryStartRow, currentRow - 1, 1, 1));
                    }
                }
                
                // 添加合计行
                Row totalRow = sheet.createRow(currentRow);
                
                // 序号 - A列
                Cell totalNoCell = totalRow.createCell(0);
                totalNoCell.setCellValue(sortedCategories.size() + 1);
                totalNoCell.setCellStyle(normalStyle);
                
                // 合计 - B列和C列合并
                Cell totalLabelB = totalRow.createCell(1);
                totalLabelB.setCellValue("合计");
                totalLabelB.setCellStyle(totalStyle);
                
                Cell totalLabelC = totalRow.createCell(2);
                totalLabelC.setCellStyle(totalStyle);
                
                // 合并B-C单元格
                safelyAddMergedRegion(sheet, new CellRangeAddress(currentRow, currentRow, 1, 2));
                
                // 设置其他单元格样式
                for (int col = 3; col <= 6; col++) {
                    Cell cell = totalRow.createCell(col);
                    cell.setCellStyle(normalStyle);
                }
                
                // 工作量合计 - H列
                Cell totalWorkloadCell = totalRow.createCell(7);
                totalWorkloadCell.setCellValue(totalWorkload);
                totalWorkloadCell.setCellStyle(totalStyle);
                
                // 设置其他单元格样式
                for (int col = 8; col <= 10; col++) {
                    Cell cell = totalRow.createCell(col);
                    if (col == 10) { // K列 - 只设置边框
                        cell.setCellStyle(kColStyle);
                    } else {
                        cell.setCellStyle(normalStyle);
                    }
                }
                
                // 添加额外的行，高度为40.5，合并A-K列，右边框和底部边框加粗
                int extraRowIndex = currentRow + 1;
                Row extraRow = sheet.createRow(extraRowIndex);
                extraRow.setHeightInPoints(40.5f); // 设置行高为40.5
                
                // 创建特殊样式，右边框和底部边框加粗
                CellStyle extraRowStyle = workbook.createCellStyle();
                extraRowStyle.setBorderTop(BorderStyle.THIN);
                extraRowStyle.setBorderLeft(BorderStyle.THIN);
                extraRowStyle.setBorderRight(BorderStyle.MEDIUM); // 右边框加粗
                extraRowStyle.setBorderBottom(BorderStyle.MEDIUM); // 底部边框加粗
                
                // 为A-K列的每个单元格设置样式
                for (int col = 0; col <= 10; col++) {
                    Cell cell = extraRow.createCell(col);
                    cell.setCellStyle(extraRowStyle);
                }
                
                // 检查并删除与要添加的合并区域重叠的任何现有合并区域
                CellRangeAddress extraMergeRegion = new CellRangeAddress(extraRowIndex, extraRowIndex, 0, 10);
                removeOverlappingMergedRegions(sheet, extraMergeRegion);
                
                // 添加新的合并区域
                sheet.addMergedRegion(extraMergeRegion);
                
                // 添加公司信息行 - 右下角
                int companyRowIndex = extraRowIndex + 1;
                Row companyRow = sheet.createRow(companyRowIndex);
                companyRow.setHeightInPoints(20f); // 设置行高
                
                // 创建公司信息单元格 - 右下角
                Cell companyCell = companyRow.createCell(8);
                
                // 创建公司信息样式 - 带虚线边框
                CellStyle companyStyle = workbook.createCellStyle();
                companyStyle.setAlignment(HorizontalAlignment.CENTER);
                companyStyle.setVerticalAlignment(VerticalAlignment.CENTER);
                Font companyFont = workbook.createFont();
                companyFont.setFontName("微软雅黑");
                companyFont.setFontHeightInPoints((short) 10);
                companyFont.setBold(true); // 加粗
                companyStyle.setFont(companyFont);
                
                // 设置虚线边框
                companyStyle.setBorderTop(BorderStyle.DASHED);
                companyStyle.setBorderBottom(BorderStyle.DASHED);
                companyStyle.setBorderLeft(BorderStyle.DASHED);
                companyStyle.setBorderRight(BorderStyle.DASHED);
                
                // 移除灰色背景
                // companyStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
                // companyStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
                
                companyCell.setCellStyle(companyStyle);
                companyCell.setCellValue("喻信中智（海南）信息技术有限公司");
                
                // 为I-K列的所有单元格设置相同样式
                for (int col = 9; col <= 10; col++) {
                    Cell cell = companyRow.createCell(col);
                    cell.setCellStyle(companyStyle);
                }
                
                // 合并I-K列
                CellRangeAddress companyMergeRegion = new CellRangeAddress(companyRowIndex, companyRowIndex, 8, 10);
                safelyAddMergedRegion(sheet, companyMergeRegion);
                
                // 创建评估日期行 - 在公司名称下方
                int dateRowIndex = companyRowIndex + 1;
                Row dateRow = sheet.createRow(dateRowIndex);
                dateRow.setHeightInPoints(20f); // 设置行高
                
                // 创建评估日期单元格
                Cell evalDateCell = dateRow.createCell(8);
                
                // 创建评估日期样式
                CellStyle evalDateStyle = workbook.createCellStyle();
                evalDateStyle.setAlignment(HorizontalAlignment.CENTER);
                evalDateStyle.setVerticalAlignment(VerticalAlignment.CENTER);
                evalDateStyle.setFont(companyFont); // 使用相同的加粗字体
                evalDateStyle.setBorderTop(BorderStyle.DASHED);
                evalDateStyle.setBorderBottom(BorderStyle.DASHED);
                evalDateStyle.setBorderLeft(BorderStyle.DASHED);
                evalDateStyle.setBorderRight(BorderStyle.DASHED);
                
                // 移除灰色背景
                // evalDateStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
                // evalDateStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
                
                evalDateCell.setCellStyle(evalDateStyle);
                evalDateCell.setCellValue( applicationDate);
                
                // 为I-K列的所有单元格设置相同样式
                for (int col = 9; col <= 10; col++) {
                    Cell cell = dateRow.createCell(col);
                    cell.setCellStyle(evalDateStyle);
                }
                
                // 合并I-K列
                CellRangeAddress dateMergeRegion = new CellRangeAddress(dateRowIndex, dateRowIndex, 8, 10);
                safelyAddMergedRegion(sheet, dateMergeRegion);
            } else {
                // 如果没有数据，添加一个合计行
                Row totalRow = sheet.createRow(startRow);
                
                // 序号 - A列
                Cell totalNoCell = totalRow.createCell(0);
                totalNoCell.setCellValue(1); // 无数据时，合计行序号为1
                totalNoCell.setCellStyle(normalStyle);
                
                // 合计 - B列和C列合并
                Cell totalLabelB = totalRow.createCell(1);
                totalLabelB.setCellValue("合计");
                totalLabelB.setCellStyle(totalStyle);
                
                Cell totalLabelC = totalRow.createCell(2);
                totalLabelC.setCellStyle(totalStyle);
                
                // 合并B-C单元格
                safelyAddMergedRegion(sheet, new CellRangeAddress(startRow, startRow, 1, 2));
                
                // 设置其他单元格样式
                for (int col = 3; col <= 10; col++) {
                    Cell cell = totalRow.createCell(col);
                    if (col == 7) {
                        cell.setCellValue(0);
                        cell.setCellStyle(totalStyle);
                    } else if (col == 10) { // K列 - 只设置边框
                        cell.setCellStyle(kColStyle);
                    } else {
                        cell.setCellStyle(normalStyle);
                    }
                }
                
                // 添加额外的行
                int extraRowIndex = startRow + 1;
                Row extraRow = sheet.createRow(extraRowIndex);
                extraRow.setHeightInPoints(40.5f);
                
                CellStyle extraRowStyle = workbook.createCellStyle();
                extraRowStyle.setBorderTop(BorderStyle.THIN);
                extraRowStyle.setBorderLeft(BorderStyle.THIN);
                extraRowStyle.setBorderRight(BorderStyle.MEDIUM);
                extraRowStyle.setBorderBottom(BorderStyle.MEDIUM);
                
                for (int col = 0; col <= 10; col++) {
                    Cell cell = extraRow.createCell(col);
                    cell.setCellStyle(extraRowStyle);
                }
                
                safelyAddMergedRegion(sheet, new CellRangeAddress(extraRowIndex, extraRowIndex, 0, 10));
            }
            
            // 设置响应头
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            String encodedFilename = URLEncoder.encode(projectName + "工作项.xlsx", "UTF-8").replaceAll("\\+", "%20");
            response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + encodedFilename);
            
            // 写入响应输出流
            workbook.write(response.getOutputStream());
        }
    }

}
