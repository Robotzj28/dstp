package com.ruoyi.web.controller.dev;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.domain.vo.DifyApiVo;
import com.ruoyi.dev.domain.vo.DifyHistoryTask;
import com.ruoyi.dev.domain.vo.DifyTask;
import com.ruoyi.dev.service.DifyTaskService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Dify 通用代理接口
 * 用途：将调用 Dify 的 /v1/chat-messages 接口封装为通用接口，
 */
@RestController
@RequestMapping("/api/dify")
public class DifyApiController extends BaseController {

    private static final Logger logger = LoggerFactory.getLogger(DifyApiController.class);

    @Autowired
    private DifyTaskService difyTaskService;

    /**
     * 统一转发到 Dify /v1/chat-messages
     */
    @PostMapping("/chat-messages")
    public AjaxResult proxyChatMessages(@RequestBody DifyApiVo difyApiVo) {
        Assert.notNull(difyApiVo, "请求参数不能为空");
        String apiKey = difyApiVo.getApiKey();
        String url = difyApiVo.getUrl();
        Map<String, Object> body = difyApiVo.getBody();

        Assert.notNull(apiKey, "请求apiKey不能为空");
        Assert.notNull(url, "请求url不能为空");
        Assert.notNull(body, "请求body不能为空");

        Map<String, Object> res = difyTaskService.proxyChatMessages(difyApiVo);
        // 将 Dify 的响应包裹在 AjaxResult.success 中返回
        return AjaxResult.success(res);

    }


    /**
     * 异步：创建任务并入队，返回 taskId
     */
    @PostMapping("/create-tasks")
    public AjaxResult createTask(@RequestBody DifyApiVo difyApiVo) {
        Assert.notNull(difyApiVo, "请求参数不能为空");
        Assert.notNull(difyApiVo.getApiKey(), "请求apiKey不能为空");
        Assert.notNull(difyApiVo.getUrl(), "请求url不能为空");
        Assert.notNull(difyApiVo.getBody(), "请求body不能为空");
        Assert.notNull(difyApiVo.getProjectId(), "请求项目ID不能为空");
        Assert.notNull(difyApiVo.getModule(), "请求模块不能为空");
        String taskId = difyTaskService.enqueue(difyApiVo);
        Map<String, Object> resp = new HashMap<>();
        resp.put("type", difyApiVo.getType());
        resp.put("taskId", taskId);
        resp.put("status", "queued");
        return AjaxResult.success(resp);
    }

    /**
     * 异步：根据 taskId 查询任务状态与结果
     */
    @GetMapping("/tasks/{taskId}")
    public AjaxResult getTask(@PathVariable String taskId) {
        // ...
        DifyTask task = difyTaskService.getTask(taskId);
        if (task == null) {
            return AjaxResult.error("任务不存在或已过期");
        }
        Map<String, Object> map = new HashMap<>();
        map.put("taskId", task.getTaskId());
        map.put("status", task.getStatus());
        map.put("result", task.getResult());
        map.put("error", task.getError());
        map.put("createTime", task.getCreateTime());
        map.put("startTime", task.getStartTime());
        map.put("endTime", task.getEndTime());
        return AjaxResult.success(map);
    }

    /**
     * 异步：根据 taskId 查询任务状态与结果
     */
    @PostMapping("/tasks-history")
    public AjaxResult getTaskHistory(Long projectId,String module) {
        DifyHistoryTask task = difyTaskService.getTaskHistory(projectId, module);
        return AjaxResult.success(task);
    }

}