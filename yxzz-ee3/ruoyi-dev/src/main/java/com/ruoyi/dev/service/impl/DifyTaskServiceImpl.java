package com.ruoyi.dev.service.impl;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.dev.domain.vo.DifyApiVo;
import com.ruoyi.dev.domain.vo.DifyHistoryTask;
import com.ruoyi.dev.domain.vo.DifyTask;
import com.ruoyi.dev.service.DifyTaskService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.scheduling.concurrent.CustomizableThreadFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

import java.util.*;
import java.util.concurrent.*;

/**
 * 基于 Redis 的简单异步任务队列实现。
 *
 * 设计概述：
 * 1) 将任务的“ID”放入 Redis List 作为队列（先进先出）；
 * 2) 任务的详细信息（请求体、状态、结果等）单独存入 key=dify:task:{taskId}；
 * 3) 后台单线程消费者通过阻塞式弹出（BLPOP）从队列中取出任务并处理；
 * 4) 任务的最新状态与结果写回到任务详情键，设置 TTL 以便自动过期清理。
 *
 * 关键点：
 * - QUEUE_KEY 使用 Redis List：右入（rightPush）+ 左出（leftPop），保持 FIFO；
 * - consumeLoop 使用阻塞弹出等待任务；
 * - RestTemplate 用于调用 Dify 外部接口；
 * - TTL 控制任务结果保留时长，避免长期堆积；
 * - 仅做最小化并发（单消费者线程），需要更高吞吐可以扩展为多线程。
 */
@Service
public class DifyTaskServiceImpl implements DifyTaskService, InitializingBean {
    private static final Logger log = LoggerFactory.getLogger(DifyTaskServiceImpl.class);

    /**
     * Redis 队列 Key：用于保存待处理任务的 ID（List 结构）。
     * 约定：右入（生产者）/左出（消费者） => FIFO。
     */
    private static final String QUEUE_KEY = "dify:task:queue";

    /**
     * 任务详情 Key 前缀：完整 key = dify:task:{taskId}（Value 结构，存放 DifyTask 对象）。
     */
    private static final String TASK_KEY_PREFIX = "dify:task:";
    private static final String TASK_KEY_PREFIX_HISTORY = "dify:task:history:";

    /**
     * 任务详情的保留时长（秒）。过期后 Redis 会自动清理，避免历史任务无限增长。
     * 当前设置为 10 分钟，可根据业务需要调整。
     */
    private static final long TASK_TTL_SECONDS = TimeUnit.MINUTES.toSeconds(10); // 结果保留10分钟
    private static final long TASK_TTL_HISTORY_SECONDS = TimeUnit.DAYS.toSeconds(7); // 结果保留10分钟

    /**
     * 统一的 Redis 访问封装（项目已有组件）。
     */
    @Autowired
    private RedisCache redisCache;

    /**
     * 后台消费线程池：
     * - 目前配置为单线程（core=1, max=1），确保处理顺序；
     * - 可按需扩展为多线程提高吞吐能力，但要注意外部接口限流与顺序性要求。
     */
    private ExecutorService workerPool;

    /**
     * Bean 初始化完成后启动后台消费者线程。
     */
    @Override
    public void afterPropertiesSet() {
        // 单工作线程后台消费，也可改为多线程
        /*this.workerPool = new ThreadPoolExecutor(
                1, 1, 60L, TimeUnit.SECONDS,
                new LinkedBlockingQueue<>(1000),
                new CustomizableThreadFactory("dify-worker-"),
                new ThreadPoolExecutor.CallerRunsPolicy()
        );*/
        // 启动后台消费：提交一个永久运行的消费循环
        //workerPool.submit(this::consumeLoop);
    }

    /**
     * 创建任务并入队，返回 taskId。
     *
     * 流程：
     * 1) 生成唯一 taskId 并构造 DifyTask（初始状态 queued）；
     * 2) 将任务详情写入 Redis 并设置 TTL；
     * 3) 将 taskId 右入队列，供消费者取用；
     * 4) 返回 taskId 给调用方用于后续查询。
     *
     * @param request 发给 Dify 的请求封装（包含 URL、鉴权、Body 等）
     * @return 任务 ID
     */
    @Override
    public String enqueue(DifyApiVo request) {
        Long userId = SecurityUtils.getUserId();
        request.setUserId(userId);
        // 生成任务 ID
        String taskId = UUID.randomUUID().toString();

        // 初始化任务对象（状态为 queued）
        DifyTask task = new DifyTask();
        task.setTaskId(taskId);
        task.setStatus("queued");
        task.setRequest(request);
        task.setCreateTime(System.currentTimeMillis());

        // 1) 存任务详情（带 TTL，避免历史堆积）
        String taskKey = TASK_KEY_PREFIX + taskId;
        redisCache.setCacheObject(taskKey, task, 10, TimeUnit.MINUTES);
        // 2) 入队（右入，消费方使用左出保持 FIFO）
        redisCache.redisTemplate.opsForList().rightPush(QUEUE_KEY, taskId);

        //将请求信息保存历史
        String key = userId + "-" + request.getProjectId() + "-" + request.getModule();
        List<DifyHistoryTask> difyHistoryTaskList = redisCache.getCacheObject(key);
        if (StringUtils.isEmpty(difyHistoryTaskList)) {
            List<DifyHistoryTask> list = new ArrayList<>();
            DifyHistoryTask difyHistoryTask = new DifyHistoryTask();
            difyHistoryTask.setRequest(request);
            difyHistoryTask.setTaskId(taskId);
            list.add(difyHistoryTask);
        }else {
            DifyHistoryTask difyHistoryTask = new DifyHistoryTask();
            difyHistoryTask.setRequest(request);
            difyHistoryTask.setTaskId(taskId);
            difyHistoryTaskList.add(difyHistoryTask);
        }
        redisCache.setCacheObject(key, difyHistoryTaskList, 7 , TimeUnit.DAYS);
        return taskId;
    }

    /**
     * 根据 taskId 查询任务详情（状态、结果、错误等）。
     * 注意：任务详情有 TTL，超过保留时长后可能返回 null（已被清理）。
     *
     * @param taskId 任务 ID
     * @return DifyTask 详情，可能为 null
     */
    @Override
    public DifyTask getTask(String taskId) {
        return redisCache.getCacheObject(TASK_KEY_PREFIX + taskId);
    }

    @Override
    public Map<String, Object> proxyChatMessages(DifyApiVo difyApiVo) {
        Long userId = SecurityUtils.getUserId();

        Map<String, Object> resMap = new HashMap<>();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(java.util.List.of(MediaType.APPLICATION_JSON));
        headers.setAccept(java.util.Collections.singletonList(MediaType.APPLICATION_JSON));
        headers.set("Authorization", difyApiVo.getApiKey().trim());

        // 5) 直接透传 body 到 Dify
        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(difyApiVo.getBody(), headers);
        // 配置超时，避免长时间阻塞
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(10000); // 10s
        factory.setReadTimeout(120000);   // 120s，兼容 blocking 模式
        RestTemplate restTemplate = new RestTemplate(factory);

        try {
            ResponseEntity<Map> response = restTemplate.exchange(difyApiVo.getUrl(), HttpMethod.POST, entity, Map.class);
            // 写入成功结果
            resMap.put("result",response.getBody());
            resMap.put("type",difyApiVo.getType());
            resMap.put("status","success");
            String taskId = UUID.randomUUID().toString();
            String taskKey = TASK_KEY_PREFIX + taskId;

            DifyTask task = new DifyTask();
            // 写入成功结果
            task.setType(difyApiVo.getType());
            task.setStatus("success");
            task.setResult(response.getBody());
            task.setEndTime(System.currentTimeMillis());
            redisCache.setCacheObject(taskKey, task, 10 , TimeUnit.MINUTES);

            // 将 Dify 的响应包裹在 AjaxResult.success 中返回
            return AjaxResult.success(resMap);
        } catch (Exception e) {
            // 捕获 Dify 返回的错误，尽量把响应体透传回前端，方便排查
            resMap.put("result",e.getMessage());
            resMap.put("type",difyApiVo.getType());
            resMap.put("status","error");
            return AjaxResult.error("Dify 调用失败").put("details", resMap);
        }
    }

    /**
     * 获取到历史的会话信息
     * @param projectId
     * @param module
     * @return
     */
    @Override
    public DifyHistoryTask getTaskHistory(Long projectId, String module) {
        Long userId = SecurityUtils.getUserId();
        String key = userId + "-" + projectId + "-" + module;
        return redisCache.getCacheObject(key);
    }

    /**
     * 后台消费循环：阻塞式从队列取出任务并调用 Dify 接口处理。
     *
     * 重要说明：
     * - 这里使用 leftPop(key, timeout, TimeUnit.SECONDS) 相当于 Redis 的 BLPOP；
     * - 如果队列为空会在 Redis 端阻塞一段时间（本实现为 20 秒），超时后返回 null 并继续下一轮；
     * - 请确保 Spring Redis 客户端的命令超时（spring.data.redis.timeout）大于或等于这里的阻塞等待时间，
     *   否则会出现 Lettuce 的 RedisCommandTimeoutException（命令等待超时）。
     */
    private void consumeLoop() {
        // 为调用外部 HTTP 接口单独配置 RestTemplate 的连接/读取超时
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(10000);   // 连接 Dify 的超时时间（毫秒）
        factory.setReadTimeout(300000);     // 读取响应的超时时间（毫秒）
        RestTemplate restTemplate = new RestTemplate(factory);

        while (true) {
            try {
                // 阻塞式弹出：当队列为空时在 Redis 端等待至多 20 秒，超时返回 null
                // 注意：请保持 spring.data.redis.timeout >= 20 秒，避免 Lettuce 超时异常
                String taskId = (String) redisCache.redisTemplate.opsForList().leftPop(QUEUE_KEY, 20, TimeUnit.SECONDS);
                if (taskId == null) {
                    // 本轮等待超时（队列为空），继续下一轮
                    continue;
                }

                // 读取并更新任务状态为 processing
                String taskKey = TASK_KEY_PREFIX + taskId;
                DifyTask task = redisCache.getCacheObject(taskKey);
                if (task == null) {
                    // 正常情况下不应出现：可能是 TTL 过期或被清理
                    log.warn("Task not found for id={} (maybe expired)", taskId);
                    continue;
                }
                // 组装请求
                DifyApiVo req = task.getRequest();

                task.setType(req.getType());
                task.setStatus("processing");
                task.setStartTime(System.currentTimeMillis());
                redisCache.setCacheObject(taskKey, task, 10 , TimeUnit.MINUTES);


                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.setAccept(java.util.Collections.singletonList(MediaType.APPLICATION_JSON));
                headers.set("Authorization", req.getApiKey()); // 直接使用传入的 API Key，注意服务端不要拼接 Bearer 前缀时的差异

                HttpEntity<Map<String, Object>> entity = new HttpEntity<>(req.getBody(), headers);
                try {
                    // 调用 Dify 接口
                    ResponseEntity<Map> response = restTemplate.exchange(req.getUrl(), HttpMethod.POST, entity, Map.class);
                    // 写入成功结果
                    task.setType(req.getType());
                    task.setStatus("success");
                    task.setResult(response.getBody());
                    task.setEndTime(System.currentTimeMillis());
                    redisCache.setCacheObject(taskKey, task, 10, TimeUnit.MINUTES);

                    //设置历史会话ID
                    saveHistory(response, taskId, req);

                } catch (HttpStatusCodeException e) {
                    // HTTP 层面的非 2xx 返回
                    task.setType(req.getType());
                    task.setStatus("failed");
                    task.setError("HTTP " + e.getRawStatusCode() + " - " + e.getStatusText() + ": " + e.getResponseBodyAsString());
                    task.setEndTime(System.currentTimeMillis());
                    redisCache.setCacheObject(taskKey, task);
                    redisCache.expire(taskKey, TASK_TTL_SECONDS, TimeUnit.SECONDS);
                } catch (Exception ex) {
                    // 连接错误、超时或序列化异常等
                    task.setStatus("failed");
                    task.setError(ex.getMessage());
                    task.setEndTime(System.currentTimeMillis());
                    redisCache.setCacheObject(taskKey, task);
                    redisCache.expire(taskKey, TASK_TTL_SECONDS, TimeUnit.SECONDS);
                }
            } catch (Exception e) {
                // 这里捕获包括 Redis 异常在内的所有异常，避免消费者线程退出
                // 若是 Redis 命令等待超时（QueryTimeoutException/RedisCommandTimeoutException），
                // 建议检查 spring.data.redis.timeout 与 BLPOP 等待时间的关系（应 >= 左弹出等待秒数）。
                log.error("Consumer loop error", e);
                try {
                    // 短暂降频，避免异常时空转打满 CPU
                    Thread.sleep(1000);
                } catch (InterruptedException ex) {
                    // 收到中断信号时退出循环（优雅停机）
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
    }

    private void saveHistory(ResponseEntity<Map> response, String taskId ,DifyApiVo difyApiVo) {
        Object conversationId = response.getBody().get("conversation_id");
        Long userId = difyApiVo.getUserId();
        Long projectId = difyApiVo.getProjectId();
        String module = difyApiVo.getModule();
        String key = userId + "-" + projectId + "-" + module;
        List<DifyHistoryTask> difyHistoryTaskList = redisCache.getCacheObject(key);
        for (DifyHistoryTask difyHistoryTask :difyHistoryTaskList
             ) {
            if (taskId.equals(difyHistoryTask.getTaskId())) {
                difyHistoryTask.setConversationId(String.valueOf(conversationId));
            }
            
        }
        redisCache.setCacheObject(key, difyHistoryTaskList, 7 , TimeUnit.DAYS);
        
    }


}