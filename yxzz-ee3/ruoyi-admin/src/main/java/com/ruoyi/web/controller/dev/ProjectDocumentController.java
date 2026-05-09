package com.ruoyi.web.controller.dev;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.ProjectDocument;
import com.ruoyi.dev.service.IProjectDocumentService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 项目文档Controller
 * 
 * @author ruoyi
 * @date 2024-01-15
 */
@RestController
@RequestMapping("/api/projects")
public class ProjectDocumentController extends BaseController
{
    @Autowired
    private IProjectDocumentService projectDocumentService;

    /**
     * 查询项目文档列表
     */

    @GetMapping("/documents/by/projectId")
    public TableDataInfo list(@RequestParam("projectId") Long projectId)
    {
        startPage();
        ProjectDocument projectDocument = new ProjectDocument();
        projectDocument.setProjectId(projectId);
        List<ProjectDocument> list = projectDocumentService.selectProjectDocumentList(projectDocument);
        return getDataTable(list);
    }

    /**
     * 获取项目文档详细信息
     */

    @GetMapping("/documents/info")
    public AjaxResult getInfo(@RequestParam("docId") Long docId)
    {
        return success(projectDocumentService.selectProjectDocumentById(docId));
    }

    /**
     * 保存项目文档信息（接收ProjectDocument对象）
     */

    @Log(title = "保存文档信息", businessType = BusinessType.INSERT)
    @PostMapping("/documents")
    public AjaxResult saveDocument(@RequestBody ProjectDocument projectDocument)
    {
        return projectDocumentService.saveDocumentInfo(projectDocument);
    }

    /**
     * 更新项目文档信息
     */

    @Log(title = "更新文档", businessType = BusinessType.UPDATE)
    @PutMapping("/documents")
    public AjaxResult edit(@RequestBody ProjectDocument projectDocument)
    {
        return toAjax(projectDocumentService.updateProjectDocument(projectDocument));
    }

    /**
     * 删除项目文档
     */

    @Log(title = "删除文档", businessType = BusinessType.DELETE)
    @DeleteMapping("/documents")
    public AjaxResult remove(@RequestParam("docId") Long docId)
    {
        return toAjax(projectDocumentService.deleteProjectDocumentById(docId));
    }

    /**
     * 获取文档版本历史
     */

    @GetMapping("/documents/versions")
    public TableDataInfo getVersions(@RequestParam("docId") Long docId)
    {
        startPage();
        List<?> list = projectDocumentService.getDocumentVersions(docId);
        return getDataTable(list);
    }

    /**
     * 文档版本回滚
     */

    @Log(title = "文档回滚", businessType = BusinessType.UPDATE)
    @PostMapping("/documents/rollback")
    public AjaxResult rollback(@RequestParam("docId") Long docId, @RequestBody String version)
    {
        return projectDocumentService.rollbackDocument(docId, version);
    }

    /**
     * 根据分类查询文档
     */

    @GetMapping("/documents/by/category")
    public TableDataInfo getByCategory(@RequestParam("projectId") Long projectId, @RequestParam("category") String category)
    {
        startPage();
        List<ProjectDocument> list = projectDocumentService.selectDocumentsByCategory(projectId, category);
        return getDataTable(list);
    }

    /**
     * 根据文件名搜索文档
     */

    @GetMapping("/documents/search")
    public TableDataInfo search(@RequestParam("projectId") Long projectId, @RequestParam("fileName") String fileName)
    {
        startPage();
        List<ProjectDocument> list = projectDocumentService.searchDocumentsByFileName(projectId, fileName);
        return getDataTable(list);
    }

    /**
     * 获取热门文档
     */

    @GetMapping("/documents/popular")
    public AjaxResult getPopular(@RequestParam("projectId") Long projectId)
    {
        List<ProjectDocument> list = projectDocumentService.getPopularDocuments(projectId, 10);
        return success(list);
    }

    /**
     * 获取最新文档
     */

    @GetMapping("/documents/latest")
    public AjaxResult getLatest(@RequestParam("projectId") Long projectId)
    {
        List<ProjectDocument> list = projectDocumentService.getLatestDocuments(projectId, 10);
        return success(list);
    }

    /**
     * 统计文档信息
     */

    @GetMapping("/documents/stats")
    public AjaxResult getStats(@RequestParam("projectId") Long projectId)
    {
        return projectDocumentService.getDocumentStatistics(projectId);
    }
} 