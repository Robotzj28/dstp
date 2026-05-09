package com.ruoyi.web.controller.dev;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.ProjectCode;
import com.ruoyi.dev.service.IProjectCodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 项目代码Controller
 * 提供新增、修改、删除、列表、分页、详情6个接口
 */
@RestController
@RequestMapping("/api/project-codes")
public class ProjectCodeController extends BaseController {

    @Autowired
    private IProjectCodeService projectCodeService;

    /** 列表（不分页） */
    @GetMapping("/list")
    public AjaxResult list(ProjectCode filter) {
        return AjaxResult.success(projectCodeService.list(filter));
    }

    /** 分页 */
    @GetMapping("/page")
    public TableDataInfo page(ProjectCode filter) {
        startPage();
        List<ProjectCode> list = projectCodeService.page(filter);
        return getDataTable(list);
    }

    /** 详情 */
    @GetMapping("/detail")
    public AjaxResult detail(@RequestParam("codeId") Long codeId) {
        return AjaxResult.success(projectCodeService.detail(codeId));
    }

    /** 新增 */
    @Log(title = "项目代码", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult create(@RequestBody ProjectCode body) {
        Map<String, Object> data = new HashMap<>();
        data.put("id", projectCodeService.create(body));
        return AjaxResult.success(data);
    }

    /** 文件上传（支持ZIP自动解压） */
    @Log(title = "项目代码上传", businessType = BusinessType.INSERT)
    @PostMapping("/upload")
    public AjaxResult upload(@RequestParam("projectId") Long projectId,
                             @RequestParam(value = "functionId", required = false) Long functionId,
                             @RequestParam(value = "category", required = false) String category,
                             @RequestParam("file") MultipartFile file) {
        Map<String, Object> data = new HashMap<>();
        data.put("id", projectCodeService.upload(projectId, functionId, category, file));
        return AjaxResult.success(data);
    }

    /** 项目代码多文件上传 */
    @Log(title = "项目代码多文件上传", businessType = BusinessType.INSERT)
    @PostMapping("/upload-files")
    public AjaxResult uploadFiles(@RequestParam("projectId") Long projectId,
                                      @RequestParam(value = "functionId", required = false) Long functionId,
                                      @RequestParam(value = "category", required = false) String category,
                                      @RequestParam("files") MultipartFile[] files) {
        List<Long> ids = projectCodeService.uploadFiles(projectId, functionId, category, files);
        Map<String, Object> data = new HashMap<>();
        data.put("ids", ids);
        data.put("count", ids.size());
        return AjaxResult.success(data);
    }

    /** 下载文件 */
    @GetMapping("/download")
    public void download(@RequestParam("codeId") Long codeId,
                         HttpServletRequest request,
                         HttpServletResponse response) {
        projectCodeService.download(codeId, request, response);
    }

    /** 修改 */
    @Log(title = "项目代码", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult update(@RequestBody ProjectCode body) {
        return toAjax(projectCodeService.update(body));
    }

    /** 删除 */
    @Log(title = "项目代码", businessType = BusinessType.DELETE)
    @DeleteMapping("/remove")
    public AjaxResult remove(@RequestParam("codeId") Long codeId) {
        return toAjax(projectCodeService.remove(codeId));
    }

    /**
     * 根据项目ID批量删除项目代码，并删除本地文件
     */
    @Log(title = "项目代码-按项目批量删除", businessType = BusinessType.DELETE)
    @DeleteMapping("/remove-by-project")
    public AjaxResult removeByProject(@RequestParam("projectId") Long projectId) {
        int rows = projectCodeService.removeByProjectId(projectId);
        Map<String, Object> data = new HashMap<>();
        data.put("projectId", projectId);
        data.put("deletedCount", rows);
        return AjaxResult.success(data);
    }
}