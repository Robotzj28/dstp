package com.ruoyi.dev.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.dev.mapper.ProjectGitRepositoryMapper;
import com.ruoyi.dev.domain.ProjectGitRepository;
import com.ruoyi.dev.service.IProjectGitRepositoryService;

/**
 * Git仓库管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-01-16
 */
@Service
public class ProjectGitRepositoryServiceImpl implements IProjectGitRepositoryService 
{
    @Autowired
    private ProjectGitRepositoryMapper projectGitRepositoryMapper;

    // Git地址格式验证正则表达式
    private static final Pattern GIT_URL_PATTERN = Pattern.compile(
        "^(https?://)|(git@)|((git\\+)?ssh://)" +
        "([\\w\\.-]+)([:/])" +
        "([\\w\\.-]+/)*" +
        "([\\w\\.-]+)" +
        "(\\.git)?/?$"
    );

    /**
     * 查询Git仓库管理
     * 
     * @param id Git仓库管理主键
     * @return Git仓库管理
     */
    @Override
    public ProjectGitRepository selectProjectGitRepositoryById(Long id)
    {
        return projectGitRepositoryMapper.selectProjectGitRepositoryById(id);
    }

    /**
     * 查询Git仓库管理列表
     * 
     * @param projectGitRepository Git仓库管理
     * @return Git仓库管理
     */
    @Override
    public List<ProjectGitRepository> selectProjectGitRepositoryList(ProjectGitRepository projectGitRepository)
    {
        return projectGitRepositoryMapper.selectProjectGitRepositoryList(projectGitRepository);
    }

    /**
     * 查询Git仓库管理列表（带参数查询）
     * 
     * @param query 查询参数
     * @return Git仓库管理集合
     */
    @Override
    public List<ProjectGitRepository> list(Map<String, Object> query)
    {
        ProjectGitRepository filter = new ProjectGitRepository();
        if (query != null) {
            Object projectId = query.get("projectId");
            if (projectId instanceof Number) {
                filter.setProjectId(((Number) projectId).longValue());
            }
            Object gitUrl = query.get("gitUrl");
            if (gitUrl != null) {
                filter.setGitUrl(String.valueOf(gitUrl));
            }
            Object packageName = query.get("packageName");
            if (packageName != null) {
                filter.setPackageName(String.valueOf(packageName));
            }
            Object language = query.get("language");
            if (language != null) {
                filter.setLanguage(String.valueOf(language));
            }
            Object version = query.get("version");
            if (version != null) {
                filter.setVersion(String.valueOf(version));
            }
        }
        
        Map<String, Object> params = new HashMap<>();
        if (query != null) {
            params.put("keyword", query.get("keyword"));
            String sortBy = String.valueOf(query.getOrDefault("sortBy", "create_time"));
            String sortOrder = String.valueOf(query.getOrDefault("sortOrder", "desc"));
            if (!"asc".equalsIgnoreCase(sortOrder) && !"desc".equalsIgnoreCase(sortOrder)) {
                sortOrder = "desc";
            }
            params.put("orderBy", sortBy + " " + sortOrder);
        }
        
        return projectGitRepositoryMapper.selectProjectGitRepositoryListWithParams(filter, params);
    }

    /**
     * 新增Git仓库管理
     * 
     * @param projectGitRepository Git仓库管理
     * @return 结果
     */
    @Override
    public int insertProjectGitRepository(ProjectGitRepository projectGitRepository)
    {
        projectGitRepository.setCreateTime(DateUtils.getNowDate());
        projectGitRepository.setCreateBy(SecurityUtils.getNickName());
        projectGitRepository.setDelFlag("0");
        return projectGitRepositoryMapper.insertProjectGitRepository(projectGitRepository);
    }

    /**
     * 修改Git仓库管理
     * 
     * @param projectGitRepository Git仓库管理
     * @return 结果
     */
    @Override
    public int updateProjectGitRepository(ProjectGitRepository projectGitRepository)
    {
        projectGitRepository.setUpdateTime(DateUtils.getNowDate());
        projectGitRepository.setUpdateBy(SecurityUtils.getNickName());
        return projectGitRepositoryMapper.updateProjectGitRepository(projectGitRepository);
    }

    /**
     * 批量删除Git仓库管理
     * 
     * @param ids 需要删除的Git仓库管理主键
     * @return 结果
     */
    @Override
    public int deleteProjectGitRepositoryByIds(Long[] ids)
    {
        return projectGitRepositoryMapper.deleteProjectGitRepositoryByIds(ids);
    }

    /**
     * 删除Git仓库管理信息
     * 
     * @param id Git仓库管理主键
     * @return 结果
     */
    @Override
    public int deleteProjectGitRepositoryById(Long id)
    {
        return projectGitRepositoryMapper.deleteProjectGitRepositoryById(id);
    }

    /**
     * 创建Git仓库记录（API接口）
     * 
     * @param request 创建请求参数
     * @return 创建结果
     */
    @Override
    public Map<String, Object> create(Map<String, Object> request)
    {
        Map<String, Object> result = new HashMap<>();
        try {
            if (request == null || request.isEmpty()) {
                throw new IllegalArgumentException("request is required");
            }
            
            // 提取参数
            Long projectId = toLong(request.get("projectId"));
            if (projectId == null) {
                throw new IllegalArgumentException("projectId is required");
            }
            
            String gitUrl = (String) request.get("gitUrl");
            if (isBlank(gitUrl)) {
                throw new IllegalArgumentException("gitUrl is required");
            }
            gitUrl = gitUrl.trim();
            
            // 验证Git地址格式
          /*  Map<String, Object> validateResult = validateGitUrl(gitUrl);
            if (!Boolean.TRUE.equals(validateResult.get("valid"))) {
                throw new IllegalArgumentException(String.valueOf(validateResult.get("message")));
            }*/
            
            // 检查Git地址是否重复
            if (checkGitUrlExists(projectId, gitUrl, null)) {
                throw new IllegalArgumentException("Git地址已存在");
            }
            
            // 创建Git仓库对象
            ProjectGitRepository repository = new ProjectGitRepository();
            repository.setProjectId(projectId);
            repository.setGitUrl(gitUrl);
            
            String packageName = (String) request.get("packageName");
            if (!isBlank(packageName)) {
                repository.setPackageName(packageName.trim());
            }
            
            String language = (String) request.get("language");
            if (!isBlank(language)) {
                repository.setLanguage(language.trim());
            }
            
            String version = (String) request.get("version");
            if (!isBlank(version)) {
                repository.setVersion(version.trim());
            }
            
            String remark = (String) request.get("remark");
            if (!isBlank(remark)) {
                repository.setRemark(remark.trim());
            }
            
            // 保存记录
            int affected = insertProjectGitRepository(repository);
            if (affected > 0) {
                result.put("code", 200);
                result.put("msg", "Git仓库记录创建成功");
                result.put("data", repository);
            } else {
                result.put("code", 500);
                result.put("msg", "Git仓库记录创建失败");
                result.put("data", null);
            }
            
        } catch (Exception e) {
            result.put("code", 400);
            result.put("msg", e.getMessage());
            result.put("data", null);
        }
        
        return result;
    }

    /**
     * 更新Git仓库信息（API接口）
     * 
     * @param request 更新请求参数
     * @return 更新结果
     */
    @Override
    public Map<String, Object> update(Map<String, Object> request)
    {
        Map<String, Object> result = new HashMap<>();
        try {
            if (request == null || request.isEmpty()) {
                throw new IllegalArgumentException("request is required");
            }
            
            Long id = toLong(request.get("id"));
            if (id == null) {
                throw new IllegalArgumentException("id is required");
            }
            
            Long projectId = toLong(request.get("projectId"));
            if (projectId == null) {
                throw new IllegalArgumentException("projectId is required");
            }
            
            // 查询现有记录
            ProjectGitRepository repository = selectProjectGitRepositoryById(id);
            if (repository == null) {
                throw new IllegalArgumentException("Git仓库记录不存在");
            }

            // 更新字段
            String gitUrl = (String) request.get("gitUrl");
            if (!isBlank(gitUrl)) {
                gitUrl = gitUrl.trim();
                // 验证Git地址格式
               /* Map<String, Object> validateResult = validateGitUrl(gitUrl);
                if (!Boolean.TRUE.equals(validateResult.get("valid"))) {
                    throw new IllegalArgumentException(String.valueOf(validateResult.get("message")));
                }*/
                
                // 检查Git地址是否重复（排除自己）
                if (checkGitUrlExists(projectId, gitUrl, id)) {
                    throw new IllegalArgumentException("Git地址已存在");
                }
                
                repository.setGitUrl(gitUrl);
            }
            
            String packageName = (String) request.get("packageName");
            if (packageName != null) {
                repository.setPackageName(isBlank(packageName) ? null : packageName.trim());
            }
            
            String language = (String) request.get("language");
            if (language != null) {
                repository.setLanguage(isBlank(language) ? null : language.trim());
            }
            
            String version = (String) request.get("version");
            if (version != null) {
                repository.setVersion(isBlank(version) ? null : version.trim());
            }
            
            String remark = (String) request.get("remark");
            if (remark != null) {
                repository.setRemark(isBlank(remark) ? null : remark.trim());
            }
            
            // 更新记录
            int affected = updateProjectGitRepository(repository);
            if (affected > 0) {
                result.put("code", 200);
                result.put("msg", "Git仓库信息更新成功");
                result.put("data", repository);
            } else {
                result.put("code", 500);
                result.put("msg", "Git仓库信息更新失败");
                result.put("data", null);
            }
            
        } catch (Exception e) {
            result.put("code", 400);
            result.put("msg", e.getMessage());
            result.put("data", null);
        }
        
        return result;
    }

    /**
     * 获取Git仓库详情（API接口）
     * 
     * @param id Git仓库ID
     * @param projectId 项目ID
     * @return 仓库详情
     */
    @Override
    public Map<String, Object> detail(Long id, Long projectId)
    {
        Map<String, Object> result = new HashMap<>();
        try {
            if (id == null) {
                throw new IllegalArgumentException("id is required");
            }
            
            if (projectId == null) {
                throw new IllegalArgumentException("projectId is required");
            }
            
            ProjectGitRepository repository = selectProjectGitRepositoryById(id);
            if (repository == null) {
                throw new IllegalArgumentException("Git仓库记录不存在");
            }
            result.put("code", 200);
            result.put("msg", "操作成功");
            result.put("data", repository);
            
        } catch (Exception e) {
            result.put("code", 400);
            result.put("msg", e.getMessage());
            result.put("data", null);
        }
        
        return result;
    }

    /**
     * 删除Git仓库记录（API接口）
     * 
     * @param id Git仓库ID
     * @param projectId 项目ID
     * @return 删除结果
     */
    @Override
    public Map<String, Object> remove(Long id, Long projectId)
    {
        Map<String, Object> result = new HashMap<>();
        try {
            if (id == null) {
                throw new IllegalArgumentException("id is required");
            }
            
            if (projectId == null) {
                throw new IllegalArgumentException("projectId is required");
            }
            
            ProjectGitRepository repository = selectProjectGitRepositoryById(id);
            if (repository == null) {
                throw new IllegalArgumentException("Git仓库记录不存在");
            }

            int affected = deleteProjectGitRepositoryById(id);
            if (affected > 0) {
                result.put("code", 200);
                result.put("msg", "Git仓库记录删除成功");
                Map<String, Object> data = new HashMap<>();
                data.put("id", id);
                data.put("gitUrl", repository.getGitUrl());
                data.put("packageName", repository.getPackageName());
                data.put("deleteTime", DateUtils.getNowDate());
                result.put("data", data);
            } else {
                result.put("code", 500);
                result.put("msg", "Git仓库记录删除失败");
                result.put("data", null);
            }
            
        } catch (Exception e) {
            result.put("code", 400);
            result.put("msg", e.getMessage());
            result.put("data", null);
        }
        
        return result;
    }

    /**
     * 检查Git地址是否重复
     * 
     * @param projectId 项目ID
     * @param gitUrl Git地址
     * @param excludeId 排除的记录ID（用于更新时排除自己）
     * @return 是否重复
     */
    @Override
    public boolean checkGitUrlExists(Long projectId, String gitUrl, Long excludeId)
    {
        int count = projectGitRepositoryMapper.checkGitUrlExists(projectId, gitUrl, excludeId);
        return count > 0;
    }

    /**
     * 获取项目Git仓库统计信息
     * 
     * @param projectId 项目ID
     * @return 统计信息
     */
    @Override
    public Map<String, Object> getStatistics(Long projectId)
    {
        Map<String, Object> result = new HashMap<>();
        try {
            if (projectId == null) {
                throw new IllegalArgumentException("projectId is required");
            }
            
            // 总数统计
            int totalCount = projectGitRepositoryMapper.countByProjectId(projectId);
            
            // 按语言统计
            List<Map<String, Object>> languageStats = projectGitRepositoryMapper.countByLanguage(projectId);
            
            result.put("code", 200);
            result.put("msg", "统计成功");
            Map<String, Object> data = new HashMap<>();
            data.put("totalCount", totalCount);
            data.put("languageStats", languageStats);
            result.put("data", data);
            
        } catch (Exception e) {
            result.put("code", 400);
            result.put("msg", e.getMessage());
            result.put("data", null);
        }
        
        return result;
    }

    /**
     * 验证Git地址格式
     * 
     * @param gitUrl Git地址
     * @return 验证结果
     */
    @Override
    public Map<String, Object> validateGitUrl(String gitUrl)
    {
        Map<String, Object> result = new HashMap<>();
        
        if (isBlank(gitUrl)) {
            result.put("valid", false);
            result.put("message", "Git地址不能为空");
            return result;
        }
        
        String trimmedUrl = gitUrl.trim();
        
        // 基础格式验证
        if (!GIT_URL_PATTERN.matcher(trimmedUrl).matches()) {
            result.put("valid", false);
            result.put("message", "Git地址格式不正确");
            result.put("suggestion", "请输入有效的Git仓库地址，支持HTTP/HTTPS/SSH格式");
            return result;
        }
        
        result.put("valid", true);
        result.put("message", "Git地址格式正确");
        return result;
    }

    // 工具方法
    private static boolean isBlank(String s) { 
        return s == null || s.trim().isEmpty(); 
    }
    
    private static Long toLong(Object v) { 
        return v == null ? null : (v instanceof Number ? ((Number) v).longValue() : parseLong(String.valueOf(v))); 
    }
    
    private static Long parseLong(String s) { 
        try { 
            return Long.parseLong(s); 
        } catch (Exception e) { 
            return null; 
        } 
    }
}
