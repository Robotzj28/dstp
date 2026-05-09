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
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.ProjectTag;
import com.ruoyi.dev.service.IProjectTagService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;

/**
 * 项目标签Controller
 *
 * 提供项目标签的查询、系统标签、详情、新增、修改、删除、
 * 标签类型/分类筛选、热门标签、标签统计、分配标签、移除标签等接口
 */
@RestController
@RequestMapping("/api/project-tags")
public class ProjectTagController extends BaseController
{
    @Autowired
    private IProjectTagService projectTagService;

    /**
     * 查询项目标签列表
     */

    @GetMapping("/by/projectId")
    public TableDataInfo list(@RequestParam("projectId") Long projectId)
    {
        startPage();
        List<ProjectTag> list = projectTagService.selectTagsByProjectId(projectId);
        return getDataTable(list);
    }

    /**
     * 获取系统标签库
     */

    @GetMapping("/system")
    public AjaxResult getSystemTags()
    {
        List<ProjectTag> list = projectTagService.selectSystemTags();
        return success(list);
    }

    /**
     * 获取项目标签详细信息
     */

    @GetMapping("/info")
    public AjaxResult getInfo(@RequestParam("id") Long id)
    {
        return success(projectTagService.selectProjectTagById(id));
    }

    /**
     * 新增项目标签
     */

    @Log(title = "项目标签", businessType = BusinessType.INSERT)
    @PostMapping("")
    public AjaxResult add(@RequestBody ProjectTag projectTag)
    {
        return toAjax(projectTagService.insertProjectTag(projectTag));
    }

    /**
     * 修改项目标签
     */

    @Log(title = "项目标签", businessType = BusinessType.UPDATE)
    @PutMapping("")
    public AjaxResult edit(@RequestBody ProjectTag projectTag)
    {
        return toAjax(projectTagService.updateProjectTag(projectTag));
    }

    /**
     * 删除项目标签
     */

    @Log(title = "项目标签", businessType = BusinessType.DELETE)
    @DeleteMapping("")
    public AjaxResult remove(@RequestParam("id") Long id)
    {
        return toAjax(projectTagService.deleteProjectTagById(id));
    }

    /**
     * 根据标签类型查询标签
     */

    @GetMapping("/by/type")
    public AjaxResult getByType(@RequestParam("tagType") String tagType)
    {
        List<ProjectTag> list = projectTagService.selectTagsByType(tagType);
        return success(list);
    }

    /**
     * 根据标签分类查询标签
     */

    @GetMapping("/by/category")
    public AjaxResult getByCategory(@RequestParam("category") String category)
    {
        List<ProjectTag> list = projectTagService.selectTagsByCategory(category);
        return success(list);
    }



    /**
     * 获取标签统计信息
     */

    @GetMapping("/stats")
    public AjaxResult getTagStats()
    {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalTags", 0);
        stats.put("systemTags", 0);
        stats.put("customTags", 0);
        stats.put("popularTags", 0);
        return success(stats);
    }

    /**
     * 为项目分配标签
     */

    @Log(title = "分配项目标签", businessType = BusinessType.INSERT)
    @PostMapping("/assign")
    public AjaxResult assignTags(@RequestParam("projectId") Long projectId, @RequestBody Map<String, Object> params)
    {
        int assignedCount = 0;
        List<ProjectTag> assignedTags = new ArrayList<>();
        
        // 处理已存在的标签ID
        if (params.containsKey("tagIds")) {
            List<Integer> tagIdList = (List<Integer>) params.get("tagIds");
            if (tagIdList != null && !tagIdList.isEmpty()) {
                for (Integer tagId : tagIdList) {
                    ProjectTag existingTag = projectTagService.selectProjectTagById(tagId.longValue());
                    if (existingTag != null) {
                        // 创建标签关联
                        ProjectTag relation = new ProjectTag();
                        relation.setProjectId(projectId);
                        relation.setTagName(existingTag.getTagName());
                        relation.setTagColor(existingTag.getTagColor());
                        relation.setTagType(existingTag.getTagType());
                        relation.setDescription(existingTag.getDescription());
                        relation.setCategory(existingTag.getCategory());
                        projectTagService.insertProjectTag(relation);
                        assignedTags.add(relation);
                        assignedCount++;
                    }
                }
            }
        }
        
        // 处理新创建的标签
        if (params.containsKey("tags")) {
            List<Map<String, Object>> tagMaps = (List<Map<String, Object>>) params.get("tags");
            if (tagMaps != null && !tagMaps.isEmpty()) {
                for (Map<String, Object> tagMap : tagMaps) {
                    ProjectTag tag = new ProjectTag();
                    tag.setProjectId(projectId);
                    tag.setTagName((String) tagMap.get("name"));
                    tag.setTagColor((String) tagMap.get("color"));
                    tag.setTagType((String) tagMap.get("type"));
                    tag.setDescription((String) tagMap.get("description"));
                    projectTagService.insertProjectTag(tag);
                    assignedTags.add(tag);
                    assignedCount++;
                }
            }
        }
        
        Map<String, Object> result = new HashMap<>();
        result.put("assignedCount", assignedCount);
        result.put("tags", assignedTags);
        return success(result);
    }

    /**
     * 移除项目标签
     */

    @Log(title = "移除项目标签", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    public AjaxResult removeTags(@RequestParam("projectId") Long projectId, @RequestBody Map<String, Object> params)
    {
        int removedCount = 0;
        if (params.containsKey("tagIds")) {
            List<Integer> tagIdList = (List<Integer>) params.get("tagIds");
            if (tagIdList != null && !tagIdList.isEmpty()) {
                Long[] tagIds = tagIdList.stream().map(Integer::longValue).toArray(Long[]::new);
                removedCount = projectTagService.deleteProjectTagByIds(tagIds);
            }
        }
        
        return toAjax(removedCount);
    }
} 