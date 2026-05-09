package com.ruoyi.dev.service.impl;

import com.ruoyi.dev.service.IRequirementService;
import com.ruoyi.dev.service.IRequirementAttachmentService;
import com.ruoyi.dev.service.IAnalysisRequirementRelationService;
import com.ruoyi.dev.domain.Requirement;
import com.ruoyi.dev.domain.RequirementAttachment;
import com.ruoyi.dev.mapper.RequirementMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.DateUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.text.Convert;
import static com.ruoyi.dev.service.impl.BaseServiceUtils.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.ruoyi.common.exception.ServiceException;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.ExecutorType;

/**
 * 需求Service业务层处理
 *
 * 提供需求的分页查询、创建、详情、更新、删除、AI 生成、导入与导出等能力。
 */
@Service
public class RequirementServiceImpl implements IRequirementService {

    private static final Logger log = LoggerFactory.getLogger(RequirementServiceImpl.class);

    @Autowired
    private RequirementMapper requirementMapper;
    
    @Autowired
    private SqlSessionFactory sqlSessionFactory;
    
    @Autowired
    private IRequirementAttachmentService requirementAttachmentService;

    @Autowired
    @Lazy
    private IAnalysisRequirementRelationService analysisRequirementRelationService;

    /**
     * 分页查询需求
     *
     * @param query 查询参数：projectId、status、priority、keyword等
     * @return 需求列表（分页由Controller层startPage()处理）
     */
    @Override
    public List<Requirement> page(Map<String, Object> query) {
        Long projectId = Convert.toLong(query == null ? null : query.get("projectId"));
        if (projectId == null) throw new IllegalArgumentException("projectId is required");

        Requirement filter = new Requirement();
        filter.setProjectId(projectId);
        Map<String, Object> params = buildStandardParams(query, projectId);
        params.put("source", Convert.toStr(query != null ? query.get("source") : null));
        params.put("status", Convert.toStr(query != null ? query.get("status") : null));
        params.put("priority", Convert.toStr(query != null ? query.get("priority") : null));
        params.put("result", Convert.toStr(query != null ? query.get("result") : null));
        params.put("keyword", Convert.toStr(query != null ? query.get("keyword") : null));

        return requirementMapper.selectRequirementListWithParams(filter, params);
    }

    /**
     * 创建需求
     *
     * @param requirement 需求实体，需包含 projectId、title，可包含attachments
     * @return 生成的主键ID
     */
    @Override
    @Transactional
    public Long create(Requirement requirement) {
        if (requirement == null || requirement.getProjectId() == null) {
            throw new IllegalArgumentException("projectId is required");
        }
        if (StringUtils.isEmpty(requirement.getTitle())) {
            throw new IllegalArgumentException("title is required");
        }
        
        // 设置BaseEntity字段
        requirement.setCreateBy(SecurityUtils.getNickName());
        requirement.setCreateTime(DateUtils.getNowDate());
        requirement.setDelFlag("0");
        
        // 插入需求基本信息
        requirementMapper.insertRequirement(requirement);
        Long requirementId = requirement.getId();
        
        // 批量保存附件信息
        if (requirement.getAttachments() != null && !requirement.getAttachments().isEmpty()) {
            int attachmentCount = requirementAttachmentService.batchSaveAttachments(requirementId, requirement.getAttachments());
            // 更新附件数量
            requirement.setAttachmentCount(attachmentCount);
            requirement.setUpdateBy(SecurityUtils.getNickName());
            requirement.setUpdateTime(DateUtils.getNowDate());
            requirementMapper.updateRequirement(requirement);
        }
        
        return requirementId;
    }

    /**
     * 获取需求详情
     *
     * @param requirementId 需求ID
     * @return 需求详情
     */
    @Override
    public Requirement detail(Long requirementId) {
        if (requirementId == null) throw new IllegalArgumentException("requirementId is required");
        Requirement requirement = requirementMapper.selectRequirementById(requirementId);
        
        // 查询附件信息
        if (requirement != null) {
            List<RequirementAttachment> attachments = requirementAttachmentService.selectRequirementAttachmentList(requirementId);
            requirement.setAttachments(attachments);
        }
        
        return requirement;
    }

    /**
     * 更新需求
     *
     * @param requirement 需求实体，需包含 id，可包含attachments用于批量维护附件
     * @return 影响行数
     */
    @Override
    @Transactional
    public int update(Requirement requirement) {
        if (requirement == null || requirement.getId() == null) {
            throw new IllegalArgumentException("id is required");
        }
        
        // 设置BaseEntity字段
        requirement.setUpdateBy(SecurityUtils.getNickName());
        requirement.setUpdateTime(DateUtils.getNowDate());
        
        // 如果包含附件信息，先处理附件
        if (requirement.getAttachments() != null) {
            Long requirementId = requirement.getId();
            
            // 删除现有附件
            requirementAttachmentService.deleteAttachmentsByRequirementId(requirementId);
            
            // 批量保存新的附件信息
            if (!requirement.getAttachments().isEmpty()) {
                int attachmentCount = requirementAttachmentService.batchSaveAttachments(requirementId, requirement.getAttachments());
                requirement.setAttachmentCount(attachmentCount);
            } else {
                requirement.setAttachmentCount(0);
            }
        }
        
        int result = requirementMapper.updateRequirement(requirement);
        
        // 如果标题发生变化，需要更新关联表中的需求名称
        if (requirement.getTitle() != null && result > 0) {
            analysisRequirementRelationService.updateRequirementNameByRequirementId(
                requirement.getId(), requirement.getTitle());
        }
        
        return result;
    }

    /**
     * 删除需求
     *
     * @param requirementId 需求ID
     * @return 影响行数
     */
    @Override
    @Transactional
    public int remove(Long requirementId) {
        if (requirementId == null) throw new IllegalArgumentException("requirementId is required");
        
        // 删除关联的附件
        requirementAttachmentService.deleteAttachmentsByRequirementId(requirementId);
        
        // 删除关联关系
        analysisRequirementRelationService.deleteByRequirementId(requirementId);
        
        // 删除需求
        return requirementMapper.deleteRequirementById(requirementId);
    }

    /**
     * AI 生成需求草案
     *
     * @param request 生成请求（提示词、上下文等）
     * @return 生成结果
     */
    @Override
    public Map<String, Object> aiGenerate(Map<String, Object> request) {
        Map<String, Object> res = new HashMap<>();
        res.put("draft", "AI generated draft content");
        return res;
    }

    /**
     * 导入需求数据
     *
     * @param projectId 项目ID
     * @param fileMeta 文件元数据/文件句柄
     * @return 导入条数
     */
    @Override
    public int importData(Long projectId, Object fileMeta) {
        if (projectId == null) throw new IllegalArgumentException("projectId is required");
        return 0;
    }

    /**
     * 导出需求数据
     *
     * @param query 导出条件
     * @return 导出结果
     */
    @Override
    public Object exportData(Map<String, Object> query) {
        Long projectId = Convert.toLong(query == null ? null : query.get("projectId"));
        if (projectId == null) throw new IllegalArgumentException("projectId is required");
        return Collections.emptyList();
    }

    /**
     * 批量创建需求
     *
     * @param projectId 项目ID
     * @param requirements 需求实体列表
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchCreate(Long projectId, List<Requirement> requirements) {
        if (projectId == null) {
            throw new IllegalArgumentException("项目ID不能为空");
        }
        
        if (requirements == null || requirements.isEmpty()) {
            throw new IllegalArgumentException("需求列表不能为空");
        }
        
        String username = SecurityUtils.getNickName();
        Date now = DateUtils.getNowDate();
        
        // 预处理所有需求数据
        for (int i = 0; i < requirements.size(); i++) {
            Requirement requirement = requirements.get(i);
            
            // 设置项目ID
            requirement.setProjectId(projectId);
            
            // 设置默认值
            if (requirement.getStatus() == null) {
                requirement.setStatus("draft");
            }
            if (requirement.getPriority() == null) {
                requirement.setPriority("medium");
            }
            
            // 验证必填字段
            if (StringUtils.isEmpty(requirement.getTitle())) {
                throw new IllegalArgumentException("title is required for requirement at index " + i);
            }
            
            // 设置创建信息
            requirement.setCreateBy(username);
            requirement.setCreateTime(now);
            requirement.setDelFlag("0");
        }
        
        try {
            // 使用 ExecutorType.BATCH 的 SqlSession 进行批量插入
            int insertCount = batchInsertWithExecutorType(requirements);
            log.info("批量创建需求成功，共插入 {} 条记录", insertCount);
        } catch (Exception e) {
            log.error("批量创建需求失败: {}", e.getMessage(), e);
            throw new ServiceException("批量创建需求失败: " + e.getMessage());
        }
    }

    /**
     * 使用 ExecutorType.BATCH 的 SqlSession 批量插入需求，提高性能
     *
     * @param requirements 需求列表
     * @return 插入的记录数
     */
    private int batchInsertWithExecutorType(List<Requirement> requirements) {
        // 打开一个批处理类型的会话
        SqlSession sqlSession = sqlSessionFactory.openSession(ExecutorType.BATCH);
        try {
            RequirementMapper mapper = sqlSession.getMapper(RequirementMapper.class);
            for (Requirement requirement:requirements
                 ) {
                mapper.insertRequirement(requirement); // 依然是调用单条插入的方法
            }
            sqlSession.commit();
            return requirements.size();
        } catch (Exception e) {
            log.error("批量插入需求失败: {}", e.getMessage(), e);
            throw e;
        }
    }


} 