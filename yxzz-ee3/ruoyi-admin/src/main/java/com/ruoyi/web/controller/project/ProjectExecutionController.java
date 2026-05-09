package com.ruoyi.web.controller.project;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RequiresPermissions;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.ContractForm;
import com.ruoyi.dev.domain.ProjectFile;
import com.ruoyi.dev.service.project.IProjectExecutionService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * 项目执行计划Controller
 * 
 * @author yxzz
 */
@RestController
@RequestMapping("/project/execution")
public class ProjectExecutionController extends BaseController {
    
    @Autowired
    private IProjectExecutionService projectExecutionService;

    /**
     * 获取项目列表
     */
    @RequiresPermissions("project:execution:list")
    @GetMapping("/list")
    public TableDataInfo list(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String status) {
        startPage();
        List<Map<String, Object>> list = projectExecutionService.listProjects(keyword, status);
        return getDataTable(list);
    }

    /**
     * 获取项目详情（含合同信息）
     */
    @RequiresPermissions("project:execution:query")
    @GetMapping("/detail/{projectId}")
    public AjaxResult getDetail(@PathVariable("projectId") Long projectId) {
        return success(projectExecutionService.getProjectDetail(projectId));
    }

    /**
     * 获取合同文件列表
     */
    @RequiresPermissions("project:execution:query")
    @GetMapping("/{projectId}/contract/files")
    public AjaxResult getContractFiles(@PathVariable("projectId") Long projectId) {
        List<ProjectFile> files = projectExecutionService.listContractFiles(projectId);
        return success(files);
    }

    /**
     * 上传合同文件
     */
    @RequiresPermissions("project:execution:edit")
    @Log(title = "合同文件", businessType = BusinessType.INSERT)
    @PostMapping("/{projectId}/contract/files")
    public AjaxResult uploadContractFile(
            @PathVariable("projectId") Long projectId,
            @RequestBody Map<String, String> params) {
        String fileName = params.get("fileName");
        String uploadTime = params.get("uploadTime");
        String userFileId = params.get("userFileId");
        projectExecutionService.uploadContractFile(projectId, fileName, uploadTime, userFileId);
        return success();
    }

    /**
     * 下载/预览合同文件
     */
    @RequiresPermissions("project:execution:query")
    @GetMapping("/{projectId}/contract/files/{fileId}")
    public void downloadContractFile(
            @PathVariable("projectId") Long projectId,
            @PathVariable("fileId") String fileId,
            HttpServletResponse response) throws IOException {
        byte[] fileContent = projectExecutionService.getContractFile(projectId, fileId);
        response.getOutputStream().write(fileContent);
    }

    /**
     * 删除合同文件
     */
    @RequiresPermissions("project:execution:edit")
    @Log(title = "合同文件", businessType = BusinessType.DELETE)
    @DeleteMapping("/{projectId}/contract/files/{userFileId}")
    public AjaxResult deleteContractFile(
            @PathVariable("projectId") Long projectId,
            @PathVariable("userFileId") String userFileId) {
        projectExecutionService.deleteContractFile(projectId, userFileId);
        return success();
    }

    /**
     * 获取需求清单文件列表
     */
    @RequiresPermissions("project:execution:query")
    @GetMapping("/{projectId}/requirements/files")
    public AjaxResult getRequirementFiles(@PathVariable("projectId") Long projectId) {
        List<ProjectFile> files = projectExecutionService.listRequirementFiles(projectId);
        return success(files);
    }

    /**
     * 下载/预览需求清单文件
     */
    @RequiresPermissions("project:execution:query")
    @GetMapping("/{projectId}/requirements/files/{fileId}")
    public void downloadRequirementFile(
            @PathVariable("projectId") Long projectId,
            @PathVariable("fileId") String fileId,
            HttpServletResponse response) throws IOException {
        byte[] fileContent = projectExecutionService.getRequirementFile(projectId, fileId);
        response.getOutputStream().write(fileContent);
    }

    /**
     * 保存/编辑合同信息
     */
    @RequiresPermissions("project:execution:edit")
    @Log(title = "合同信息", businessType = BusinessType.UPDATE)
    @PostMapping("/{projectId}/contract")
    public AjaxResult saveContract(
            @PathVariable("projectId") Long projectId,
            @RequestBody ContractForm contractForm) {
        return toAjax(projectExecutionService.saveContract(projectId, contractForm));
    }
}