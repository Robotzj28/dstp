package com.ruoyi.web.controller.dev;

import java.util.List;

import jakarta.servlet.http.HttpServletResponse;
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
import org.springframework.web.multipart.MultipartFile;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.ScaffoldTemplate;
import com.ruoyi.dev.service.IScaffoldTemplateService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 脚手架模板Controller
 * 
 * @author ruoyi
 * @date 2025-01-27
 */
@RestController
@RequestMapping("/api/scaffold-templates")
public class ScaffoldTemplateController extends BaseController
{
    @Autowired
    private IScaffoldTemplateService scaffoldTemplateService;

    /**
     * 查询脚手架模板列表
     */
    @GetMapping("/list")
    public TableDataInfo list(ScaffoldTemplate scaffoldTemplate)
    {
        startPage();
        List<ScaffoldTemplate> list = scaffoldTemplateService.selectScaffoldTemplateList(scaffoldTemplate);
        return getDataTable(list);
    }

    /**
     * 分页查询脚手架模板列表
     */
    @GetMapping("/page")
    public TableDataInfo page(ScaffoldTemplate scaffoldTemplate)
    {
        startPage();
        List<ScaffoldTemplate> list = scaffoldTemplateService.selectScaffoldTemplatePageList(scaffoldTemplate);
        return getDataTable(list);
    }

    /**
     * 导出脚手架模板列表
     */
    @Log(title = "脚手架模板", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ScaffoldTemplate scaffoldTemplate)
    {
        List<ScaffoldTemplate> list = scaffoldTemplateService.selectScaffoldTemplateList(scaffoldTemplate);
        ExcelUtil<ScaffoldTemplate> util = new ExcelUtil<ScaffoldTemplate>(ScaffoldTemplate.class);
        util.exportExcel(response, list, "脚手架模板数据");
    }

    /**
     * 获取脚手架模板详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(scaffoldTemplateService.selectScaffoldTemplateById(id));
    }

    /**
     * 新增脚手架模板
     */
    @Log(title = "脚手架模板", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ScaffoldTemplate scaffoldTemplate)
    {
        return toAjax(scaffoldTemplateService.insertScaffoldTemplate(scaffoldTemplate));
    }

    /**
     * 修改脚手架模板
     */
    @Log(title = "脚手架模板", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ScaffoldTemplate scaffoldTemplate)
    {
        return toAjax(scaffoldTemplateService.updateScaffoldTemplate(scaffoldTemplate));
    }

    /**
     * 删除脚手架模板
     */
    @Log(title = "脚手架模板", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(scaffoldTemplateService.deleteScaffoldTemplateByIds(ids));
    }

    /**
     * 上传脚手架模板文件
     */
    @Log(title = "脚手架模板", businessType = BusinessType.INSERT)
    @PostMapping("/upload")
    public AjaxResult uploadTemplate(ScaffoldTemplate scaffoldTemplate,
            MultipartFile file)
    {
        return scaffoldTemplateService.uploadTemplate(scaffoldTemplate, file);
    }

    /**
     * 上传脚手架模板文件
     */
    @Log(title = "脚手架模板", businessType = BusinessType.INSERT)
    @PostMapping("/upload-update")
    public AjaxResult uploadUpdateTemplate(ScaffoldTemplate scaffoldTemplate,
            MultipartFile file)
    {
        return scaffoldTemplateService.updateTemplateFile(scaffoldTemplate, file);
    }

    /**
     * 检查模板名称是否重复
     */
    @GetMapping("/checkNameUnique")
    public AjaxResult checkNameUnique(@RequestParam("name") String name, 
                                     @RequestParam(value = "id", required = false) Long id)
    {
        boolean isUnique = scaffoldTemplateService.checkTemplateNameUnique(name, id);
        return success(isUnique);
    }

    /**
     * 获取模板的目录结构
     */
    @GetMapping("/directoryStructure/{templateId}")
    public AjaxResult getDirectoryStructure(@PathVariable Long templateId)
    {
        return scaffoldTemplateService.getTemplateDirectoryStructure(templateId);
    }

    /** ------------------------- Git初始化 --------------------------**/

    /**
     * 推送模板代码到GitLab（使用默认参数）
     */
    @PostMapping("/pushToGitLabSimple")
    public AjaxResult pushTemplateToGitLabSimple(@RequestParam Long templateId,
                                               @RequestParam String repositoryId)
    {
        return scaffoldTemplateService.pushTemplateToGitLab(templateId, repositoryId);
    }

    /**
     * 上传压缩包并推送到Git仓库
     */
    @Log(title = "脚手架模板", businessType = BusinessType.INSERT)
    @PostMapping("/uploadAndPushToGit")
    public AjaxResult uploadAndPushToGit(
            @RequestParam("repositoryId") String repositoryId,
            @RequestParam("file") MultipartFile file)
    {
        return scaffoldTemplateService.uploadAndPushToGit(repositoryId, file);
    }

}
