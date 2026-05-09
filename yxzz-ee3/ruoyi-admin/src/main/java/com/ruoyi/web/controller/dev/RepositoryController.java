package com.ruoyi.web.controller.dev;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.dev.domain.Repository;
import com.ruoyi.dev.service.IRepositoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * 仓库信息Controller
 * 
 * @author ruoyi
 * @date 2025-01-27
 */
@Tag(name = "仓库管理", description = "仓库信息管理API")
@RestController
@RequestMapping("/api/repositories")
public class RepositoryController extends BaseController
{
    @Autowired
    private IRepositoryService repositoryService;

    /**
     * 查询仓库信息列表
     */
    @Operation(summary = "查询仓库信息列表", description = "分页查询仓库信息列表")
    @GetMapping("/list")
    public TableDataInfo list(Repository repository)
    {
        startPage();
        List<Repository> list = repositoryService.selectRepositoryList(repository);
        return getDataTable(list);
    }

    /**
     * 根据项目ID查询仓库列表
     */
    @Operation(summary = "根据项目ID查询仓库列表", description = "根据项目ID查询仓库列表")
    @GetMapping("/project/{projectId}")
    public AjaxResult getByProjectId(@Parameter(description = "项目ID") @PathVariable("projectId") Long projectId)
    {
        List<Repository> list = repositoryService.selectRepositoryListByProjectId(projectId);
        return success(list);
    }

    /**
     * 获取仓库信息详细信息
     */
    @Operation(summary = "获取仓库信息详情", description = "根据ID获取仓库信息详细信息")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@Parameter(description = "仓库ID") @PathVariable("id") String id)
    {
        return success(repositoryService.selectRepositoryById(id));
    }

    /**
     * 新增仓库信息
     */
    @Operation(summary = "新增仓库信息", description = "创建新的仓库信息")
    @Log(title = "仓库信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Repository repository)
    {
        // 检查仓库名称是否唯一
        if ("1".equals(repositoryService.checkRepositoryNameUnique(repository)))
        {
            return error("新增仓库'" + repository.getName() + "'失败，仓库名称已存在");
        }
        
        return toAjax(repositoryService.insertRepository(repository));
    }

    /**
     * 修改仓库信息
     */
    @Operation(summary = "修改仓库信息", description = "更新仓库信息")
    @Log(title = "仓库信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Repository repository)
    {
        // 检查仓库名称是否唯一
        if ("1".equals(repositoryService.checkRepositoryNameUnique(repository)))
        {
            return error("修改仓库'" + repository.getName() + "'失败，仓库名称已存在");
        }
        return toAjax(repositoryService.updateRepository(repository));
    }

    /**
     * 删除仓库信息
     */
    @Operation(summary = "删除仓库信息", description = "根据ID删除仓库信息")
    @Log(title = "仓库信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{id}")
    public AjaxResult remove(@PathVariable String id)
    {
        return toAjax(repositoryService.deleteRepositoryById(id));
    }


}
