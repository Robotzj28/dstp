package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.vo.DifyApiVo;
import com.ruoyi.dev.domain.vo.DifyHistoryTask;
import com.ruoyi.dev.domain.vo.DifyTask;

import java.util.Map;

public interface DifyTaskService {
    /** 创建任务并入队，返回taskId */
    String enqueue(DifyApiVo request);

    /** 查询任务 */
    DifyTask getTask(String taskId);

    Map<String, Object> proxyChatMessages(DifyApiVo difyApiVo);

    DifyHistoryTask getTaskHistory(Long projectId, String module);
}