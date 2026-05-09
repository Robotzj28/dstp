package com.ruoyi.dev.service;

import java.util.List;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.dev.domain.ScaffoldTemplate;
import org.springframework.web.multipart.MultipartFile;

/**
 * 脚手架模板Service接口
 * 
 * @author ruoyi
 * @date 2025-01-27
 */
public interface IScaffoldTemplateService 
{
    /**
     * 查询脚手架模板
     * 
     * @param id 脚手架模板主键
     * @return 脚手架模板
     */
    public ScaffoldTemplate selectScaffoldTemplateById(Long id);

    /**
     * 查询脚手架模板列表
     * 
     * @param scaffoldTemplate 脚手架模板
     * @return 脚手架模板集合
     */
    public List<ScaffoldTemplate> selectScaffoldTemplateList(ScaffoldTemplate scaffoldTemplate);

    /**
     * 分页查询脚手架模板列表
     * 
     * @param scaffoldTemplate 脚手架模板
     * @return 脚手架模板集合
     */
    public List<ScaffoldTemplate> selectScaffoldTemplatePageList(ScaffoldTemplate scaffoldTemplate);

    /**
     * 新增脚手架模板
     * 
     * @param scaffoldTemplate 脚手架模板
     * @return 结果
     */
    public int insertScaffoldTemplate(ScaffoldTemplate scaffoldTemplate);

    /**
     * 修改脚手架模板
     * 
     * @param scaffoldTemplate 脚手架模板
     * @return 结果
     */
    public int updateScaffoldTemplate(ScaffoldTemplate scaffoldTemplate);

    /**
     * 批量删除脚手架模板
     * 
     * @param ids 需要删除的脚手架模板主键集合
     * @return 结果
     */
    public int deleteScaffoldTemplateByIds(Long[] ids);

    /**
     * 删除脚手架模板信息
     * 
     * @param id 脚手架模板主键
     * @return 结果
     */
    public int deleteScaffoldTemplateById(Long id);

    /**
     * 上传脚手架模板文件
     * 
     * @param scaffoldTemplate 脚手架模板信息
     * @param file 上传的文件
     * @return 结果
     */
    public AjaxResult uploadTemplate(ScaffoldTemplate scaffoldTemplate, MultipartFile file);

    /**
     * 检查模板名称是否重复
     * 
     * @param name 模板名称
     * @param id 模板ID（更新时使用）
     * @return 是否重复
     */
    public boolean checkTemplateNameUnique(String name, Long id);

    /**
     * 获取模板的目录结构
     *
     * @param templateId 模板ID
     * @return 目录结构
     */
    public AjaxResult getTemplateDirectoryStructure(Long templateId);

    /**
     * 初始化Git仓库
     * 
     * @param templateId 模板ID
     * @param gitRepoUrl Git仓库地址
     * @param gitBranch Git分支名称
     * @return 操作结果
     */
    AjaxResult initializeGitRepository(Long templateId, String gitRepoUrl, String gitBranch);

    /**
     * 通过模板ID和Git仓库ID提交代码到GitLab
     * 
     * @param templateId 模板ID
     * @param repositoryId Git仓库ID
     * @param commitMessage 提交信息
     * @param branch 分支名称
     * @return 操作结果
     */
    AjaxResult pushTemplateToGitLab(Long templateId, String repositoryId, String commitMessage, String branch);

    /**
     * 通过模板ID和Git仓库ID提交代码到GitLab（使用默认参数）
     * 
     * @param templateId 模板ID
     * @param repositoryId Git仓库ID
     * @return 操作结果
     */
    AjaxResult pushTemplateToGitLab(Long templateId, String repositoryId);

    /**
     * 上传压缩包并推送到Git仓库
     * 
     * @param projectId 项目ID
     * @param repositoryId Git仓库ID
     * @param file 压缩包文件
     * @return 操作结果
     */
    AjaxResult uploadAndPushToGit(String repositoryId, MultipartFile file);

    /**
     * 修改脚手架模板文件（覆盖原文件）
     * 
     * @param templateId 模板ID
     * @param file 新的模板文件
     * @return 结果
     */
    AjaxResult updateTemplateFile(ScaffoldTemplate scaffoldTemplate, MultipartFile file);

}
