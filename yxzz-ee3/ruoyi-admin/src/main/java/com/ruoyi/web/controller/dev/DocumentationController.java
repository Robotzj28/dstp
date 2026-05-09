package com.ruoyi.web.controller.dev;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.service.IDocumentationService;
import com.ruoyi.framework.oss.IOssService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;
import com.ruoyi.common.utils.StringUtils;

/**
 * 操作说明文档 控制器
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/dev/documentation")
public class DocumentationController extends BaseController {

    @Autowired
    private IDocumentationService documentationService;
    
    @Autowired
    private IOssService ossService;

    /**
     * 获取文档类型列表
     *
     * @return 文档类型列表
     */
    @GetMapping("/types")
    public AjaxResult getDocumentationTypes() {
        return AjaxResult.success(documentationService.getDocumentationTypes());
    }

    /**
     * 查询操作说明文档列表
     *
     * @param documentationType 文档类型编码
     * @return 操作说明文档列表
     */
    @PreAuthorize("@ss.hasPermi('dev:documentation:list')")
    @GetMapping("/list")
    public TableDataInfo list(@RequestParam(required = false) String documentationType) {
        startPage();
        List<Map<String, Object>> list = documentationService.selectDocumentationList(documentationType);
        return getDataTable(list);
    }

    /**
     * 上传操作说明文档
     *
     * @param file        Markdown文件
     * @param description 文档描述（可选）
     * @return 结果
     */
    @PreAuthorize("@ss.hasPermi('dev:documentation:upload')")
    @Log(title = "操作说明文档", businessType = BusinessType.INSERT)
    @PostMapping("/upload")
    public AjaxResult upload(@RequestParam("file") MultipartFile file,
                             @RequestParam(value = "description", required = false) String description,
                             @RequestParam(value = "type", required = false) String type) {
        try {
            AjaxResult result = documentationService.uploadDocumentation(file, description, type);
            return result;
        } catch (Exception e) {
            logger.error("上传操作说明文档失败:", e);
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 获取操作说明文档详细信息
     *
     * @param docId 文档ID
     * @return 操作说明文档详细信息
     */
    @PreAuthorize("@ss.hasPermi('dev:documentation:query')")
    @GetMapping(value = "/{docId}")
    public AjaxResult getInfo(@PathVariable("docId") Long docId) {
        return AjaxResult.success(documentationService.getDocumentationById(docId));
    }

    /**
     * 查询上传状态
     * 注意：上传完成后，系统会自动校验并更新文档URL，无需手动更新
     *
     * @param uploadId 上传任务ID
     * @return 上传状态信息
     */
    @GetMapping("/upload/status")
    public AjaxResult getUploadStatus(@RequestParam("uploadId") String uploadId) {
        try {
            Map<String, Object> status = ossService.getUploadStatus(uploadId);
            if (status == null) {
                return AjaxResult.error("上传任务不存在或已过期");
            }
            
            // 文件上传成功后，系统会自动校验并更新文档URL
            // 状态中会包含urlAutoUpdated字段表示是否已自动更新
            
            return AjaxResult.success(status);
        } catch (Exception e) {
            logger.error("查询上传状态失败:", e);
            return AjaxResult.error("查询上传状态失败: " + e.getMessage());
        }
    }
    
    /**
     * 删除操作说明文档
     *
     * @param docId 文档ID
     * @return 结果
     */
    @PreAuthorize("@ss.hasPermi('dev:documentation:remove')")
    @Log(title = "操作说明文档", businessType = BusinessType.DELETE)
    @DeleteMapping("/{docId}")
    public AjaxResult remove(@PathVariable("docId") Long docId) {
        try {
            int result = documentationService.deleteDocumentationById(docId);
            return toAjax(result > 0);
        } catch (Exception e) {
            logger.error("删除操作说明文档失败:", e);
            return AjaxResult.error(e.getMessage());
        }
    }
}
