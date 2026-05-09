package com.ruoyi.web.controller.dev;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.dev.domain.Project;
import com.ruoyi.dev.domain.ProjectShare;
import com.ruoyi.dev.domain.ProjectTag;
import com.ruoyi.dev.service.IProjectService;
import com.ruoyi.dev.service.IProjectOperationLogService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 项目管理Controller
 *
 * @author ruoyi
 * @date 2024-01-15
 */
@RestController
@RequestMapping("/api/projects")
public class ProjectController extends BaseController {
    @Autowired
    private IProjectService projectService;

    /**
     * 查询我创建的项目列表
     */
    @GetMapping("/my-created")
    public TableDataInfo myCreatedList(@RequestParam(value = "name", required = false) String name,
                                       @RequestParam(value = "status", required = false) String status) {
        startPage();
        Long userId = getUserId();
        List<Project> list = projectService.selectMyCreatedProjects(userId, name, status);
        return getDataTable(list);
    }

    /**
     * 查询我关注的项目列表
     */
    @GetMapping("/my-followed")
    public TableDataInfo myFollowedList(@RequestParam(value = "name", required = false) String name,
                                        @RequestParam(value = "status", required = false) String status) {
        startPage();
        Long userId = getUserId();
        List<Project> list = projectService.selectMyFollowedProjects(userId, name, status);
        return getDataTable(list);
    }

    /**
     * 查询分享给我的项目列表
     */
    @GetMapping("/shared-to-me")
    public TableDataInfo sharedToMeList(@RequestParam(value = "name", required = false) String name,
                                        @RequestParam(value = "status", required = false) String status) {
        startPage();
        Long userId = getUserId();
        List<Project> list = projectService.selectSharedToMeProjects(userId, name, status);
        return getDataTable(list);
    }

    /**
     * 导出项目列表
     */
    @Log(title = "项目", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Project project) {
        List<Project> list = projectService.selectProjectList(project);
        ExcelUtil<Project> util = new ExcelUtil<Project>(Project.class);
        util.exportExcel(response, list, "项目数据");
    }

    /**
     * 获取项目详细信息
     */
    @GetMapping("/info")
    public AjaxResult getInfo(@RequestParam("id") Long id) {
        Long userId = getUserId();
        Map<String, Object> projectDetail = projectService.selectProjectDetailById(id, userId);
        return success(projectDetail);
    }

    /**
     * 新增项目
     */
    @Log(title = "项目", businessType = BusinessType.INSERT)
    @PostMapping("")
    public AjaxResult add(@RequestBody Project project) {
        return toAjax(projectService.insertProject(project));
    }

    /**
     * 修改项目
     */
    @Log(title = "项目", businessType = BusinessType.UPDATE)
    @PutMapping("")
    public AjaxResult edit(@RequestBody Project project) {
        return toAjax(projectService.updateProject(project));
    }

    /**
     * 删除项目
     */
    @Log(title = "项目", businessType = BusinessType.DELETE)
    @DeleteMapping("")
    public AjaxResult remove(Long id) {
        return toAjax(projectService.deleteProjectById(id));
    }

    /**
     * 关注项目
     */
    @Log(title = "关注项目", businessType = BusinessType.UPDATE)
    @PostMapping("/follow")
    public AjaxResult follow(@RequestParam("projectId") Long projectId) {
        Long userId = getUserId();
        return toAjax(projectService.followProject(projectId, userId));
    }

    /**
     * 取消关注项目
     */
    @Log(title = "取消关注", businessType = BusinessType.DELETE)
    @DeleteMapping("/unfollow")
    public AjaxResult unfollow(@RequestParam("projectId") Long projectId) {
        Long userId = getUserId();
        return toAjax(projectService.unfollowProject(projectId, userId));
    }

    /**
     * 获取项目统计信息
     */
    @GetMapping("/stats")
    public AjaxResult getStats(@RequestParam("projectId") Long projectId) {
        Map<String, Object> stats = projectService.getProjectStatistics(projectId);
        return success(stats);
    }

    /**
     * 为项目分配标签
     */
    @Log(title = "分配标签", businessType = BusinessType.UPDATE)
    @PostMapping("/assign-tags")
    public AjaxResult assignTags(@RequestParam("projectId") Long projectId, @RequestBody Map<String, Object> params) {
        Long[] tagIds = (Long[]) params.get("tagIds");
        ProjectTag[] tags = (ProjectTag[]) params.get("tags");

        Map<String, Object> result = projectService.assignTags(projectId, tagIds, tags);
        return success(result);
    }

    /**
     * 移除项目标签
     */
    @Log(title = "移除标签", businessType = BusinessType.DELETE)
    @PostMapping("/remove-tags")
    public AjaxResult removeTags(@RequestParam("projectId") Long projectId, @RequestBody Map<String, Object> params) {
        Long[] tagIds = (Long[]) params.get("tagIds");
        return toAjax(projectService.removeTags(projectId, tagIds));
    }

    /**
     * 按标签搜索项目
     */
    @GetMapping("/search-by-tags")
    public TableDataInfo searchByTags(@RequestParam(value = "tagIds", required = false) String tagIds,
                                      @RequestParam(value = "keyword", required = false) String keyword) {
        startPage();
        // 将逗号分隔的tagIds字符串转换为Long数组
        Long[] tagIdArray = null;
        if (tagIds != null && !tagIds.isEmpty()) {
            String[] idStrings = tagIds.split(",");
            tagIdArray = new Long[idStrings.length];
            for (int i = 0; i < idStrings.length; i++) {
                tagIdArray[i] = Long.parseLong(idStrings[i].trim());
            }
        }
        List<Project> list = projectService.searchProjectsByTags(tagIdArray, keyword);
        return getDataTable(list);
    }

    /**
     * 根据关键词搜索项目
     */
    @GetMapping("/search")
    public TableDataInfo search(@RequestParam("keyword") String keyword) {
        startPage();
        List<Project> list = projectService.searchProjectsByKeyword(keyword);
        return getDataTable(list);
    }

    /**
     * 高级搜索项目
     */
    @PostMapping("/advanced-search")
    public TableDataInfo advancedSearch(@RequestBody Map<String, Object> searchParams) {
        startPage();
        Project project = new Project();
        List<Project> list = projectService.selectProjectListWithParams(project, searchParams);
        return getDataTable(list);
    }

    /**
     * 根据状态查询项目
     */
    @GetMapping("/by/status")
    public TableDataInfo getByStatus(@RequestParam("status") String status) {
        startPage();
        List<Project> list = projectService.selectProjectListByStatus(status);
        return getDataTable(list);
    }

    /**
     * 根据应用类型查询项目
     */
    @GetMapping("/by/app-type")
    public TableDataInfo getByAppType(@RequestParam("appType") String appType) {
        startPage();
        List<Project> list = projectService.selectProjectListByAppType(appType);
        return getDataTable(list);
    }

    /**
     * 更新项目访问次数
     */
    @PostMapping("/view")
    public AjaxResult updateViewCount(@RequestParam("projectId") Long projectId) {
        return toAjax(projectService.updateViewCount(projectId));
    }



    /* --------     分享       ------------*/

    /**
     * 取消分享
     */
    @Log(title = "取消分享", businessType = BusinessType.DELETE)
    @DeleteMapping("/cancelShare")
    public AjaxResult cancelShare(@RequestParam("projectId") Long projectId, @RequestParam("shareId") Long shareId) {
        return toAjax(projectService.cancelShare(projectId, shareId));
    }

    /**
     * 获取项目分享列表
     */
    @PostMapping("/share")
    public AjaxResult share(@RequestBody ProjectShare projectShare) {
        projectService.shareProjectByPhone(projectShare);
        return success();
    }

    /**
     * 获取项目分享列表
     */
    @PostMapping("/shares")
    public AjaxResult shares(@RequestBody List<ProjectShare> projectShares) {
        projectService.sharesProjectByPhone(projectShares);
        return success();
    }

    /**
     * 接受项目分享
     */
    @PostMapping("/accept-share")
    public AjaxResult acceptShare(@RequestBody ProjectShare projectShare) {

        Map<String, Object> result = projectService.acceptProjectShare(projectShare);

        if ((Boolean) result.get("success")) {
            return success(result);
        } else {
            return error((String) result.get("message"));
        }
    }

    /**
     * 分享功能-所有人
     */
    @PostMapping("/share-all")
    public AjaxResult shareAll(@RequestBody ProjectShare projectShare) {
       projectService.shareAll(projectShare);
       return AjaxResult.success();
    }
} 