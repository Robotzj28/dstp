package com.ruoyi.web.controller.dev;

import java.util.List;
import java.util.Date;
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
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.domain.ProjectShare;
import com.ruoyi.dev.domain.dto.BatchShareRequest;
import com.ruoyi.dev.service.IProjectShareService;
import com.ruoyi.dev.service.IProjectOperationLogService;

/**
 * 项目分享Controller
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/dev/projectShare")
public class ProjectShareController extends BaseController
{
    @Autowired
    private IProjectShareService projectShareService;


    /**
     * 查询项目分享列表
     */
    @GetMapping("/list")
    public TableDataInfo list(ProjectShare projectShare)
    {
        startPage();
        List<ProjectShare> list = projectShareService.selectProjectShareList(projectShare);
        return getDataTable(list);
    }

    /**
     * 导出项目分享列表
     */

    @Log(title = "项目分享", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ProjectShare projectShare)
    {
        List<ProjectShare> list = projectShareService.selectProjectShareList(projectShare);
        ExcelUtil<ProjectShare> util = new ExcelUtil<ProjectShare>(ProjectShare.class);
        util.exportExcel(response, list, "项目分享数据");
    }

    /**
     * 获取项目分享详细信息
     */

    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(projectShareService.selectProjectShareById(id));
    }

    /**
     * 根据分享令牌获取项目分享信息
     */
    @GetMapping(value = "/token/{shareToken}")
    public AjaxResult getInfoByToken(@PathVariable("shareToken") String shareToken)
    {
        ProjectShare projectShare = projectShareService.selectProjectShareByShareToken(shareToken);
        if (projectShare == null) {
            return error("分享不存在或已失效");
        }
        return success(projectShare);
    }

    /**
     * 新增项目分享
     */

    @Log(title = "项目分享", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProjectShare projectShare)
    {
        // 设置分享者信息
        projectShare.setSharerUserId(SecurityUtils.getUserId());
        projectShare.setSharerUserName(SecurityUtils.getNickName());
        projectShare.setCreateBy(SecurityUtils.getNickName());
        projectShare.setCreateUserId(String.valueOf(SecurityUtils.getUserId()));
        
        // 生成分享URL（这里可以根据实际需求修改）
        String baseUrl = "http://localhost:8080/share/";
        String shareToken = projectShare.getShareToken();
        if (shareToken == null || shareToken.isEmpty()) {
            shareToken = projectShareService.generateShareToken();
            projectShare.setShareToken(shareToken);
        }
        projectShare.setShareUrl(baseUrl + shareToken);
        
        return toAjax(projectShareService.insertProjectShare(projectShare));
    }

    /**
     * 修改项目分享
     */

    @Log(title = "项目分享", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ProjectShare projectShare)
    {
        projectShare.setUpdateBy(SecurityUtils.getNickName());
        projectShare.setUpdateUserId(String.valueOf(SecurityUtils.getUserId()));
        return toAjax(projectShareService.updateProjectShare(projectShare));
    }

    /**
     * 接受项目分享
     */

    @Log(title = "项目分享", businessType = BusinessType.UPDATE)
    @PutMapping("/accept/{id}")
    public AjaxResult accept(@PathVariable("id") Long id)
    {
        return toAjax(projectShareService.acceptProjectShare(id));
    }

    /**
     * 删除项目分享
     */

    @GetMapping("/delete")
    public AjaxResult remove(Long id)
    {
        return toAjax(projectShareService.deleteProjectShareById(id));
    }

    /**
     * 根据项目ID查询分享列表
     */

    @GetMapping("/project/{projectId}")
    public AjaxResult getByProjectId(@PathVariable("projectId") Long projectId)
    {
        List<ProjectShare> list = projectShareService.selectProjectShareListByProjectId(projectId);
        return success(list);
    }

    /**
     * 根据分享者用户ID查询分享列表
     */

    @GetMapping("/sharer/{sharerUserId}")
    public AjaxResult getBySharerUserId(@PathVariable("sharerUserId") Long sharerUserId)
    {
        List<ProjectShare> list = projectShareService.selectProjectShareListBySharerUserId(sharerUserId);
        return success(list);
    }

    /**
     * 根据接收人用户ID查询分享列表
     */

    @GetMapping("/recipient/{recipientUserId}")
    public AjaxResult getByRecipientUserId(@PathVariable("recipientUserId") Long recipientUserId)
    {
        List<ProjectShare> list = projectShareService.selectProjectShareListByRecipientUserId(recipientUserId);
        return success(list);
    }

    /**
     * 获取我分享的项目列表
     */

    @GetMapping("/my/shared")
    public AjaxResult getMySharedProjects()
    {
        Long currentUserId = SecurityUtils.getUserId();
        List<ProjectShare> list = projectShareService.selectProjectShareListBySharerUserId(currentUserId);
        return success(list);
    }

    /**
     * 获取分享给我的项目列表
     */

    @GetMapping("/my/received")
    public AjaxResult getMyReceivedProjects()
    {
        Long currentUserId = SecurityUtils.getUserId();
        List<ProjectShare> list = projectShareService.selectProjectShareListByRecipientUserId(currentUserId);
        return success(list);
    }

    /**
     * 统计项目分享数量
     */

    @GetMapping("/stats/project/{projectId}")
    public AjaxResult getProjectShareStats(@PathVariable("projectId") Long projectId)
    {
        int shareCount = projectShareService.countProjectSharesByProjectId(projectId);
        return success(shareCount);
    }

    /**
     * 统计用户分享数量
     */

    @GetMapping("/stats/sharer/{sharerUserId}")
    public AjaxResult getSharerStats(@PathVariable("sharerUserId") Long sharerUserId)
    {
        int shareCount = projectShareService.countProjectSharesBySharerUserId(sharerUserId);
        return success(shareCount);
    }

    /**
     * 统计用户接受的分享数量
     */

    @GetMapping("/stats/recipient/{recipientUserId}")
    public AjaxResult getRecipientStats(@PathVariable("recipientUserId") Long recipientUserId)
    {
        int acceptedCount = projectShareService.countAcceptedSharesByRecipientUserId(recipientUserId);
        return success(acceptedCount);
    }

    /**
     * 批量分享项目给多个用户
     */

    @Log(title = "批量项目分享", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult batchShare(@RequestBody BatchShareRequest request)
    {
        // 参数校验
        if (request.getProjectId() == null) {
            return error("项目ID不能为空");
        }
        if (request.getUsers() == null || request.getUsers().isEmpty()) {
            return error("分享用户列表不能为空");
        }
        if (request.getPermission() == null || request.getPermission().trim().isEmpty()) {
            return error("权限类型不能为空");
        }
        
        // 权限类型验证
        if (!"view".equals(request.getPermission()) && !"edit".equals(request.getPermission())) {
            return error("权限类型只能是view或edit");
        }
        
        try {
            int successCount = projectShareService.batchShareToUsers(request);
            return success("成功分享给 " + successCount + " 个用户，共 " + request.getUsers().size() + " 个用户");
        } catch (Exception e) {
            logger.error("批量分享项目失败：", e);
            return error("批量分享失败：" + e.getMessage());
        }
    }
} 