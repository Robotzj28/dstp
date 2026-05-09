package com.ruoyi.web.controller.dev;

import java.util.List;
import java.util.Map;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.dev.domain.ResearchRecord;
import com.ruoyi.dev.service.IResearchRecordService;

/**
 * 调研记录Controller
 * 
 * @author ruoyi
 * @date 2025-01-16
 */
@RestController
@RequestMapping("/api/research-records")
public class ResearchRecordController extends BaseController
{
    private static final Logger logger = LoggerFactory.getLogger(ResearchRecordController.class);

    @Autowired
    private IResearchRecordService researchRecordService;

    /**
     * 查询调研记录列表
     */
    // @PreAuthorize("@ss.hasPermi('dev:researchRecord:list')")
    @GetMapping("/list")
    public TableDataInfo list(@RequestParam(required = false) Long scenarioId,
                              @RequestParam(required = false) String researchType,
                              @RequestParam(required = false) String keyword)
    {
        try {
            startPage();
            
            // 构建查询参数
            Map<String, Object> query = new java.util.HashMap<>();
            if (scenarioId != null) {
                query.put("scenarioId", scenarioId);
            }
            if (researchType != null && !researchType.trim().isEmpty()) {
                query.put("researchType", researchType.trim());
            }
            if (keyword != null && !keyword.trim().isEmpty()) {
                query.put("keyword", keyword.trim());
            }

            // 执行查询
            List<ResearchRecord> list = researchRecordService.page(query);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询调研记录列表失败", e);
            return getDataTable(new java.util.ArrayList<>());
        }
    }

    /**
     * 获取调研记录详细信息
     */
    // @PreAuthorize("@ss.hasPermi('dev:researchRecord:query')")
    @GetMapping("/detail")
    public AjaxResult detail(@RequestParam String recordId)
    {
        try {
            if (recordId == null || recordId.trim().isEmpty()) {
                return error("记录ID不能为空");
            }
            ResearchRecord researchRecord = researchRecordService.selectResearchRecordDetailById(recordId);
            if (researchRecord == null) {
                return error("调研记录不存在");
            }
            // 记录查看操作
            researchRecordService.recordView(recordId);

            return AjaxResult.success(researchRecord);
        } catch (Exception e) {
            logger.error("获取调研记录详情失败", e);
            return error(e.getMessage());
        }
    }

    /**
     * 新增调研记录
     */
    // @PreAuthorize("@ss.hasPermi('dev:researchRecord:add')")
    @Log(title = "调研记录", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult create(@RequestBody ResearchRecord researchRecord)
    {
        try {
            int result = researchRecordService.insertResearchRecord(researchRecord);
            if (result > 0) {
                return AjaxResult.success()
                        .put("id", researchRecord.getId())
                        .put("createTime", researchRecord.getCreateTime());
            } else {
                return error("创建调研记录失败");
            }
        } catch (Exception e) {
            logger.error("创建调研记录失败", e);
            return error(e.getMessage());
        }
    }

    /**
     * 修改调研记录
     */
    // @PreAuthorize("@ss.hasPermi('dev:researchRecord:edit')")
    @Log(title = "调研记录", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult update(@RequestBody ResearchRecord researchRecord)
    {
        try {
            int result = researchRecordService.updateResearchRecord(researchRecord);
            if (result > 0) {
                return AjaxResult.success()
                        .put("updateTime", researchRecord.getUpdateTime());
            } else {
                return error("更新调研记录失败");
            }
        } catch (Exception e) {
            logger.error("更新调研记录失败", e);
            return error(e.getMessage());
        }
    }

    /**
     * 删除调研记录
     */
    // @PreAuthorize("@ss.hasPermi('dev:researchRecord:remove')")
    @Log(title = "调研记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/remove")
    public AjaxResult remove(@RequestParam String recordId)
    {
        try {
            if (recordId == null || recordId.trim().isEmpty()) {
                return error("记录ID不能为空");
            }

            int result = researchRecordService.deleteResearchRecordById(recordId);
            if (result > 0) {
                return AjaxResult.success("删除成功");
            } else {
                return error("删除调研记录失败");
            }
        } catch (Exception e) {
            logger.error("删除调研记录失败", e);
            return error(e.getMessage());
        }
    }

    /**
     * 批量删除调研记录
     */
    // @PreAuthorize("@ss.hasPermi('dev:researchRecord:remove')")
    @Log(title = "调研记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{recordIds}")
    public AjaxResult batchRemove(@PathVariable String[] recordIds)
    {
        try {
            if (recordIds == null || recordIds.length == 0) {
                return error("记录ID不能为空");
            }

            int result = researchRecordService.deleteResearchRecordByIds(recordIds);
            if (result > 0) {
                return AjaxResult.success("成功删除" + result + "条记录");
            } else {
                return error("批量删除调研记录失败");
            }
        } catch (Exception e) {
            logger.error("批量删除调研记录失败", e);
            return error(e.getMessage());
        }
    }

    /**
     * 记录下载操作
     */
    // @PreAuthorize("@ss.hasPermi('dev:researchRecord:query')")
    @PostMapping("/download")
    public AjaxResult download(@RequestBody Map<String, String> params)
    {
        try {
            String recordId = params.get("recordId");
            if (recordId == null || recordId.trim().isEmpty()) {
                return error("记录ID不能为空");
            }

            // 检查权限
            if (!researchRecordService.checkPermission(recordId, "view")) {
                return error("无权限下载该文件");
            }

            // 记录下载操作
            researchRecordService.recordDownload(recordId);

            return AjaxResult.success("下载记录已更新");
        } catch (Exception e) {
            logger.error("记录下载操作失败", e);
            return error(e.getMessage());
        }
    }

    /**
     * 获取场景调研记录统计
     */
    // @PreAuthorize("@ss.hasPermi('dev:researchRecord:list')")
    @GetMapping("/statistics/scenario")
    public AjaxResult getScenarioStatistics(@RequestParam(value = "scenarioId", required = true) Long scenarioId)
    {
        try {
            if (scenarioId == null) {
                return error("场景ID不能为空");
            }

            int count = researchRecordService.countByScenarioId(scenarioId);
            return AjaxResult.success().put("count", count);
        } catch (NumberFormatException e) {
            logger.error("场景ID格式错误", e);
            return error("场景ID必须是有效的数字");
        } catch (Exception e) {
            logger.error("获取场景调研记录统计失败", e);
            return error(e.getMessage());
        }
    }

    /**
     * 获取项目调研记录统计
     */
    // @PreAuthorize("@ss.hasPermi('dev:researchRecord:list')")
    @GetMapping("/statistics/project")
    public AjaxResult getProjectStatistics(@RequestParam String projectId)
    {
        try {
            if (projectId == null || projectId.trim().isEmpty()) {
                return error("项目ID不能为空");
            }

            int count = researchRecordService.countByProjectId(projectId);
            return AjaxResult.success().put("count", count);
        } catch (Exception e) {
            logger.error("获取项目调研记录统计失败", e);
            return error(e.getMessage());
        }
    }

    /**
     * 导出调研记录列表
     */
    // @PreAuthorize("@ss.hasPermi('dev:researchRecord:export')")
    @Log(title = "调研记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ResearchRecord researchRecord)
    {
        try {
            List<ResearchRecord> list = researchRecordService.selectResearchRecordList(researchRecord);
            ExcelUtil<ResearchRecord> util = new ExcelUtil<ResearchRecord>(ResearchRecord.class);
            util.exportExcel(response, list, "调研记录数据");
        } catch (Exception e) {
            logger.error("导出调研记录列表失败", e);
        }
    }

    /**
     * 获取调研记录导入模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        try {
            ExcelUtil<ResearchRecord> util = new ExcelUtil<ResearchRecord>(ResearchRecord.class);
            util.importTemplateExcel(response, "调研记录数据");
        } catch (Exception e) {
            logger.error("获取调研记录导入模板失败", e);
        }
    }

    /**
     * 验证文件URL有效性
     */
    @PostMapping("/validate-url")
    public AjaxResult validateUrl(@RequestBody Map<String, String> params)
    {
        try {
            String fileUrl = params.get("fileUrl");
            if (fileUrl == null || fileUrl.trim().isEmpty()) {
                return error("文件URL不能为空");
            }

            boolean isValid = researchRecordService.validateFileUrl(fileUrl);
            return AjaxResult.success().put("valid", isValid);
        } catch (Exception e) {
            logger.error("验证文件URL失败", e);
            return error(e.getMessage());
        }
    }

    /**
     * 格式化文件大小
     */
    @GetMapping("/format-size")
    public AjaxResult formatSize(@RequestParam Long sizeInBytes)
    {
        try {
            String formattedSize = researchRecordService.formatFileSize(sizeInBytes);
            return AjaxResult.success().put("formattedSize", formattedSize);
        } catch (Exception e) {
            logger.error("格式化文件大小失败", e);
            return error(e.getMessage());
        }
    }
}
