package com.ruoyi.dev.service.impl;

import com.ruoyi.dev.service.IProjectFunctionService;
import com.ruoyi.dev.service.IProjectPlatformService;
import com.ruoyi.dev.service.IProjectModuleService;
import com.ruoyi.dev.service.IProjectMenuService;
import com.ruoyi.dev.domain.ProjectFunction;
import com.ruoyi.dev.domain.ProjectPlatform;
import com.ruoyi.dev.domain.ProjectModule;
import com.ruoyi.dev.domain.ProjectMenu;
import com.ruoyi.dev.mapper.ProjectFunctionMapper;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.ExecutorType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.Date;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.exception.ServiceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 项目功能清单服务实现类
 * 
 * <p>功能说明：</p>
 * <ul>
 *     <li>支持功能清单的CRUD操作</li>
 *     <li>支持自动创建端、模块、菜单关联关系</li>
 *     <li>支持高性能批量操作（使用ExecutorType.BATCH）</li>
 *     <li>支持功能统计分析</li>
 * </ul>
 * 
 * @author ruoyi
 */
@Service
public class ProjectFunctionServiceImpl implements IProjectFunctionService {
    /** 批量操作的最大限制数量 */
    private static final int BATCH_LIMIT = 200;

    /** 日志记录器 */
    private static final Logger log = LoggerFactory.getLogger(ProjectFunctionServiceImpl.class);

    /** 功能清单数据访问层 */
    @Autowired
    private ProjectFunctionMapper functionMapper;
    
    /** 项目端服务 */
    @Autowired
    private IProjectPlatformService platformService;
    
    /** 项目模块服务 */
    @Autowired
    private IProjectModuleService moduleService;
    
    /** 项目菜单服务 */
    @Autowired
    private IProjectMenuService menuService;

    /** MyBatis SqlSession工厂，用于批量操作 */
    @Autowired
    private SqlSessionFactory sqlSessionFactory;

    /**
     * 查询功能清单列表
     * 
     * @param projectFunction 查询条件
     * @return 功能清单列表
     */
    @Override
    public List<ProjectFunction> list(ProjectFunction projectFunction) {
        // 确保查询条件不为空
        ProjectFunction filter = projectFunction != null ? projectFunction : new ProjectFunction();
        Map<String, Object> params = new HashMap<>();
        
        // 设置默认排序：按排序号升序
        String sortBy = "sort_order";
        String sortOrder = "asc";
        
        // 验证排序字段的合法性
            if (!Arrays.asList("sort_order", "create_time", "update_time", "function_name").contains(sortBy)) {
                sortBy = "sort_order";
            }
            params.put("orderBy", sortBy + " " + sortOrder);
        
        return functionMapper.selectProjectFunctionListWithParams(filter, params);
    }

    /**
     * 创建功能清单项
     * 
     * <p>特性：</p>
     * <ul>
     *     <li>自动创建端、模块、菜单关联关系</li>
     *     <li>自动设置排序号和序号</li>
     *     <li>自动设置默认值</li>
     * </ul>
     * 
     * @param function 功能清单实体
     * @return 创建成功的功能ID
     */
    @Override
    public Long create(ProjectFunction function) {
        // 验证必填字段
        requireNode(function);
        
        // 如果提供了端名称、模块名称、菜单名称，则自动创建或查找对应的记录
        if (!StringUtils.isEmpty(function.getPlatformName()) && !StringUtils.isEmpty(function.getModuleName()) && !StringUtils.isEmpty(function.getMenuName())) {
            // 1. 检查或创建端
            ProjectPlatform platform = platformService.findOrCreateByName(function.getProjectId(), function.getPlatformName().trim());
            if (platform != null) {
                function.setPlatformId(platform.getId());
                function.setPlatformName(platform.getPlatformName());
            }
            
            // 2. 检查或创建模块
            ProjectModule module = moduleService.findOrCreateByName(function.getProjectId(), function.getModuleName().trim());
                if (module != null) {
                    function.setModuleId(module.getId());
                    function.setModuleName(module.getModuleName());
            }
            
            // 3. 检查或创建菜单
            if (function.getModuleId() != null) {
                ProjectMenu menu = menuService.findOrCreateByName(function.getProjectId(), function.getMenuName().trim());
                if (menu != null) {
                    function.setMenuId(menu.getId());
                    function.setMenuName(menu.getMenuName());
                    
                    // 设置排序号 - 在菜单下的功能中排最后
                    if (function.getSortOrder() == null) {
                        Integer maxSortOrder = functionMapper.selectMaxSortOrderByMenuId(menu.getId());
                        function.setSortOrder(maxSortOrder != null ? maxSortOrder + 1 : 1);
                    }
                    
                    // 设置序号 - 在项目中的全局序号
                    Integer maxSequence = functionMapper.selectMaxSequenceByProjectId(function.getProjectId());
                    function.setSequence(maxSequence != null ? maxSequence + 1 : 1);
                }
            }
        }
        
        // 设置默认排序号
        if (function.getSortOrder() == null) {
            // 默认排在项目最后
            Integer maxSortOrder = functionMapper.selectMaxSortOrderByProjectId(function.getProjectId());
            function.setSortOrder(maxSortOrder != null ? maxSortOrder + 1 : 1);
        }
        
        // 设置默认序号
        if (function.getSequence() == null) {
            Integer maxSequence = functionMapper.selectMaxSequenceByProjectId(function.getProjectId());
            function.setSequence(maxSequence != null ? maxSequence + 1 : 1);
        }
        
        // 设置默认值
        if (StringUtils.isEmpty(function.getPriority())) {
            function.setPriority("medium");
        }
        if (StringUtils.isEmpty(function.getStatus())) {
            function.setStatus("pending");
        }
        
        // 设置BaseEntity字段
        function.setCreateBy(SecurityUtils.getNickName());
        function.setCreateUserId(String.valueOf(SecurityUtils.getUserId()));
        function.setCreateTime(DateUtils.getNowDate());
        function.setDelFlag("0");
        functionMapper.insertProjectFunction(function);
        return function.getId();
    }

    /**
     * 获取功能清单详情
     * 
     * @param functionId 功能ID
     * @return 功能清单详情
     */
    @Override
    public ProjectFunction detail(Long functionId) {
        if (functionId == null) {
            throw new IllegalArgumentException("functionId is required");
        }
        return functionMapper.selectProjectFunctionById(functionId);
    }

    /**
     * 更新功能清单项
     * 
     * <p>注意：修改时不重新设置排序号和序号，保持原有值</p>
     * 
     * @param function 功能清单实体
     * @return 影响的行数
     */
    @Override
    public int update(ProjectFunction function) {
        if (function == null || function.getId() == null) {
            throw new IllegalArgumentException("id is required");
        }
        
        // 如果提供了端名称、模块名称、菜单名称，则自动创建或查找对应的记录 - 按照新增接口逻辑
        if (!StringUtils.isEmpty(function.getPlatformName()) && !StringUtils.isEmpty(function.getModuleName()) && !StringUtils.isEmpty(function.getMenuName())) {
            // 1. 检查或创建端
            ProjectPlatform platform = platformService.findOrCreateByName(function.getProjectId(), function.getPlatformName().trim());
            if (platform != null) {
                function.setPlatformId(platform.getId());
                function.setPlatformName(platform.getPlatformName());
            }
            
            // 2. 检查或创建模块
                ProjectModule module = moduleService.findOrCreateByName(function.getProjectId(), function.getModuleName().trim());
                if (module != null) {
                    function.setModuleId(module.getId());
                    function.setModuleName(module.getModuleName());
                }

            // 3. 检查或创建菜单
                ProjectMenu menu = menuService.findOrCreateByName(function.getProjectId(),  function.getMenuName().trim());
                if (menu != null) {
                    function.setMenuId(menu.getId());
                    function.setMenuName(menu.getMenuName());
                    
                    // 注意：修改时不重新设置排序号和序号，保持原有值
                }
        }
        
        // 设置BaseEntity字段
        function.setUpdateBy(SecurityUtils.getNickName());
        function.setUpdateUserId(String.valueOf(SecurityUtils.getUserId()));
        function.setUpdateTime(DateUtils.getNowDate());
        return functionMapper.updateProjectFunction(function);
    }

    /**
     * 删除功能清单项
     * 
     * @param functionId 功能ID
     * @return 影响的行数
     */
    @Override
    public int remove(Long functionId) {
        if (functionId == null) {
            throw new IllegalArgumentException("functionId is required");
        }
        return functionMapper.deleteProjectFunctionById(functionId);
    }


    /**
     * 批量创建功能清单项
     * 
     * <p>性能优化：</p>
     * <ul>
     *     <li>使用ExecutorType.BATCH进行批量插入</li>
     *     <li>每1000条执行一次flushStatements</li>
     *     <li>支持事务回滚</li>
     * </ul>
     * 
     * <p>业务特性：</p>
     * <ul>
     *     <li>自动创建端、模块、菜单关联关系</li>
     *     <li>自动设置排序号和序号</li>
     *     <li>详细的错误定位（包含位置信息）</li>
     * </ul>
     * 
     * @param functions 功能清单列表
     * @return 成功插入的记录数
     * @throws IllegalArgumentException 当参数无效时
     * @throws ServiceException 当批量插入失败时
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int batchCreate(List<ProjectFunction> functions) {
        // 参数验证
        if (functions == null || functions.isEmpty()) return 0;
        if (functions.size() > BATCH_LIMIT) {
            throw new IllegalArgumentException("batch size must be <= " + BATCH_LIMIT);
        }
        
        // 获取当前用户信息和时间戳
        String username = SecurityUtils.getNickName();
        Date now = DateUtils.getNowDate();
        
        // 预处理每个功能项，根据名称查找或创建对应的端、模块、菜单
        for (int i = 0; i < functions.size(); i++) {
            ProjectFunction function = functions.get(i);
            if (function.getProjectId() == null) {
                throw new IllegalArgumentException("项目ID不能为空，位置: " + i);
            }
            
            // 处理端（platform）
            if (function.getPlatformName() != null && !function.getPlatformName().trim().isEmpty()) {
                try {
                    ProjectPlatform platform = platformService.findOrCreateByName(
                        function.getProjectId(), 
                        function.getPlatformName().trim()
                    );
                    if (platform != null) {
                        function.setPlatformId(platform.getId());
                        function.setPlatformName(platform.getPlatformName());
                    }
                } catch (Exception e) {
                    throw new RuntimeException("处理端信息失败，位置: " + i + ", " + e.getMessage(), e);
                }
            }
            
            // 处理模块（module）
            if (function.getModuleName() != null && !function.getModuleName().trim().isEmpty()) {
                try {
                    ProjectModule module = moduleService.findOrCreateByName(
                        function.getProjectId(), 
                        function.getModuleName().trim()
                    );
                    if (module != null) {
                        function.setModuleId(module.getId());
                        function.setModuleName(module.getModuleName());
                    }
                } catch (Exception e) {
                    throw new RuntimeException("处理模块信息失败，位置: " + i + ", " + e.getMessage(), e);
                }
            }
            
            // 处理菜单（menu）
            if (function.getMenuName() != null && !function.getMenuName().trim().isEmpty()) {
                try {
                    ProjectMenu menu = menuService.findOrCreateByName(
                        function.getProjectId(), 
                        function.getMenuName().trim()
                    );
                    if (menu != null) {
                        function.setMenuId(menu.getId());
                        function.setMenuName(menu.getMenuName());
                    }
                } catch (Exception e) {
                    throw new RuntimeException("处理菜单信息失败: " + e.getMessage(), e);
                }
            }
            
            // 验证必填字段
            requireNode(function);
            
            // 设置排序号和序号
            if (function.getSortOrder() == null) {
                Integer maxSortOrder = functionMapper.selectMaxSortOrderByProjectId(function.getProjectId());
                function.setSortOrder(maxSortOrder != null ? maxSortOrder + 1 : 1);
            }
            if (function.getSequence() == null) {
                Integer maxSequence = functionMapper.selectMaxSequenceByProjectId(function.getProjectId());
                function.setSequence(maxSequence != null ? maxSequence + 1 : 1);
            }
            
            // 设置创建信息
            function.setCreateBy(username);
            function.setCreateTime(now);
            function.setDelFlag("0");
        }
        
        try {
            // 使用 ExecutorType.BATCH 的 SqlSession 进行批量插入
            int insertCount = batchInsertWithExecutorType(functions);
            log.info("批量创建功能项成功，共插入 {} 条记录", insertCount);
            return insertCount;
        } catch (Exception e) {
            log.error("批量创建功能项失败: {}", e.getMessage(), e);
            throw new ServiceException("批量创建功能项失败: " + e.getMessage());
        }
    }
    
    /**
     * 使用 ExecutorType.BATCH 的 SqlSession 批量插入功能项，提高性能
     * 
     * <p>技术实现：</p>
     * <ul>
     *     <li>使用ExecutorType.BATCH模式</li>
     *     <li>每1000条记录执行一次flushStatements</li>
     *     <li>自动资源管理（try-with-resources）</li>
     *     <li>事务提交和异常处理</li>
     * </ul>
     *
     * @param functions 功能项列表
     * @return 插入的记录数
     * @throws RuntimeException 当批量插入失败时
     */
    private int batchInsertWithExecutorType(List<ProjectFunction> functions) {
        // 打开一个批处理类型的会话
        try (SqlSession sqlSession = sqlSessionFactory.openSession(ExecutorType.BATCH)) {
            ProjectFunctionMapper mapper = sqlSession.getMapper(ProjectFunctionMapper.class);
            
            for (int i = 0; i < functions.size(); i++) {
                ProjectFunction function = functions.get(i);
                mapper.insertProjectFunction(function); // 调用单条插入方法
                
                // 每积累1000条，刷新（执行）一次批处理
                if (i % 1000 == 0 && i > 0) {
                    sqlSession.flushStatements();
                }
            }
            // 执行剩余的批处理并提交事务
            sqlSession.flushStatements();
            sqlSession.commit();
            
            return functions.size();
        } catch (Exception e) {
            log.error("批量插入功能项失败: {}", e.getMessage(), e);
            throw e;
        }
    }

    /**
     * AI生成功能清单（暂未实现）
     * 
     * @param request 生成请求参数
     * @return 生成结果
     */
    @Override
    public Map<String, Object> aiGenerate(Map<String, Object> request) {
        Map<String, Object> map = new HashMap<>();
        map.put("functions", Collections.emptyList());
        return map;
    }

    // ========== Map参数接口方法实现 ==========

    /**
     * 获取功能清单树形结构
     * 
     * @param projectFunction 查询条件
     * @return 树形结构数据
     */
    @Override
    public Map<String, Object> tree(ProjectFunction projectFunction) {
        Map<String, Object> result = new HashMap<>();
        try {
            // 确保查询条件不为空
            ProjectFunction queryCondition = projectFunction != null ? projectFunction : new ProjectFunction();
            List<ProjectFunction> functions = list(queryCondition);
            
            result.put("success", true);
            result.put("data", functions);
            result.put("message", "获取树形结构成功");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "获取树形结构失败: " + e.getMessage());
            result.put("data", Collections.emptyList());
        }
        return result;
    }

    /**
     * 批量删除功能清单项
     * 
     * @param request 请求参数，包含ids数组
     * @return 删除结果
     */
    @Override
    public Map<String, Object> batchDelete(Map<String, Object> request) {
        Map<String, Object> result = new HashMap<>();
        try {
            @SuppressWarnings("unchecked")
            List<Long> ids = (List<Long>) request.get("ids");
            if (ids == null || ids.isEmpty()) {
                throw new IllegalArgumentException("ids is required");
            }
            
            // 逐个删除功能项
            int deletedCount = 0;
            for (Long id : ids) {
                deletedCount += remove(id);
            }
            
            result.put("success", deletedCount > 0);
            result.put("deletedCount", deletedCount);
            result.put("message", "批量删除完成，成功删除 " + deletedCount + " 项");
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "批量删除失败: " + e.getMessage());
        }
        
        return result;
    }

    /**
     * 批量更新功能清单状态
     * 
     * @param request 请求参数，包含ids数组和status字符串
     * @return 更新结果
     */
    @Override
    public Map<String, Object> batchUpdateStatus(Map<String, Object> request) {
        Map<String, Object> result = new HashMap<>();
        try {
            @SuppressWarnings("unchecked")
            List<Long> ids = (List<Long>) request.get("ids");
            String status = (String) request.get("status");
            
            // 参数验证
            if (ids == null || ids.isEmpty()) {
                throw new IllegalArgumentException("ids is required");
            }
            if (StringUtils.isEmpty(status)) {
                throw new IllegalArgumentException("status is required");
            }
            
            // 逐个更新状态
            int updatedCount = 0;
            for (Long id : ids) {
                ProjectFunction function = detail(id);
                if (function != null) {
                    function.setStatus(status.trim());
                    updatedCount += update(function);
                }
            }
            
            result.put("success", updatedCount > 0);
            result.put("updatedCount", updatedCount);
            result.put("message", "批量更新状态完成，成功更新 " + updatedCount + " 项");
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "批量更新状态失败: " + e.getMessage());
        }
        
        return result;
    }

    /**
     * 导出功能清单（暂未实现）
     * 
     * @param request 导出请求参数
     * @return 导出结果
     */
    @Override
    public Map<String, Object> export(Map<String, Object> request) {
        Map<String, Object> result = new HashMap<>();
        result.put("success", false);
        result.put("message", "导出功能暂未实现");
        return result;
    }

    /**
     * 导入功能清单（暂未实现）
     * 
     * @param request 导入请求参数
     * @return 导入结果
     */
    @Override
    public Map<String, Object> importData(Map<String, Object> request) {
        Map<String, Object> result = new HashMap<>();
        result.put("success", false);
        result.put("message", "导入功能暂未实现");
        return result;
    }

    /**
     * 获取功能清单统计数据
     * 
     * <p>统计维度：</p>
     * <ul>
     *     <li>总数量</li>
     *     <li>按状态分组统计</li>
     *     <li>按优先级分组统计</li>
     * </ul>
     * 
     * @param projectId 项目ID
     * @return 统计结果
     */
    @Override
    public Map<String, Object> statistics(Long projectId) {
        Map<String, Object> result = new HashMap<>();
        try {
            if (projectId == null) {
                throw new IllegalArgumentException("projectId is required");
            }
            
            // 查询项目下所有功能清单
            ProjectFunction queryCondition = new ProjectFunction();
            queryCondition.setProjectId(projectId);
            List<ProjectFunction> functions = functionMapper.selectProjectFunctionList(queryCondition);
            

            int highPriorityCount = 0;
            int completedCount = 0;
            java.util.Set<Long> moduleSet = new java.util.HashSet<>();
            
            // 遍历统计
            for (ProjectFunction function : functions) {
                if (function == null) continue;
                // 统计状态分布
                String status = function.getStatus();
                if (!StringUtils.isEmpty(status)) {
                    if ("completed".equalsIgnoreCase(status.trim())) {
                        completedCount++;
                    }
                }
                
                // 统计优先级分布
                String priority = function.getPriority();
                if (!StringUtils.isEmpty(priority)) {
                    if ("high".equalsIgnoreCase(priority.trim())) {
                        highPriorityCount++;
                    }
                }
                
                // 统计不同模块数量
                Long moduleId = function.getModuleId();
                if (moduleId != null) {
                    moduleSet.add(moduleId);
                }
            }
            
            result.put("success", true);
            result.put("totalCount", functions.size());
            // 新增四项指标中的三项（总数已存在）
            result.put("highPriorityCount", highPriorityCount);
            result.put("completedCount", completedCount);
            result.put("moduleCount", moduleSet.size());
            result.put("message", "统计成功");
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "统计失败: " + e.getMessage());
        }
        
        return result;
    }

    // ========== 私有工具方法 ==========

    /**
     * 验证功能清单必填字段
     * 
     * @param function 功能清单实体
     * @throws IllegalArgumentException 当必填字段缺失时
     */
    private static void requireNode(ProjectFunction function) {
        if (function == null) {
            throw new IllegalArgumentException("function body is required");
        }
        if (function.getProjectId() == null) {
            throw new IllegalArgumentException("projectId is required");
        }
        if (StringUtils.isEmpty(function.getFunctionName())) {
            throw new IllegalArgumentException("functionName is required");
        }
    }


}
