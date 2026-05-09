package com.ruoyi.dev.service.impl;

import com.ruoyi.dev.service.IRequirementAnalysisSolutionService;
import com.ruoyi.dev.domain.RequirementAnalysisSolution;
import com.ruoyi.dev.mapper.RequirementAnalysisSolutionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.exception.ServiceException;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.ExecutorType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Date;
import java.util.ArrayList;
import static com.ruoyi.dev.service.impl.BaseServiceUtils.*;

/**
 * 需求分析解决方案Service业务层处理
 *
 * 提供解决方案的查询、创建、详情、更新、删除等能力。
 */
@Service
public class RequirementAnalysisSolutionServiceImpl implements IRequirementAnalysisSolutionService {

    private static final Logger log = LoggerFactory.getLogger(RequirementAnalysisSolutionServiceImpl.class);

    @Autowired
    private RequirementAnalysisSolutionMapper solutionMapper;
    
    @Autowired
    private SqlSessionFactory sqlSessionFactory;

    /**
     * 查询解决方案列表
     *
     * @param query 查询参数，需包含 analysisId，可选 type、status、keyword等
     * @return 解决方案列表
     */
    @Override
    public List<RequirementAnalysisSolution> list(Map<String, Object> query) {
        Long analysisId = toLong(query == null ? null : query.get("analysisId"));
        requireNonNull(analysisId, "analysisId");

        RequirementAnalysisSolution filter = new RequirementAnalysisSolution();
        filter.setAnalysisId(analysisId);
        filter.setDelFlag("0");
        
        Map<String, Object> params = new HashMap<>();
        params.put("keyword", strOrNull(query.get("keyword")));
        
        return solutionMapper.selectSolutionListWithParams(filter, params);
    }

    /**
     * 创建解决方案
     *
     * @param solution 解决方案实体，需包含 analysisId、title、type、summary、content
     * @return 生成的主键ID
     */
    @Override
    public Long create(RequirementAnalysisSolution solution) {
        requireNonNull(solution, "solution");
        requireNonNull(solution.getAnalysisId(), "analysisId");
        requireNonBlank(solution.getTitle(), "title");
        requireNonBlank(solution.getType(), "type");
        requireNonBlank(solution.getSummary(), "summary");
        requireNonBlank(solution.getContent(), "content");
        
        // 设置默认值
        solution.setDelFlag("0");
        if (solution.getStatus() == null) {
            solution.setStatus("draft");
        }
        if (solution.getDifficulty() == null) {
            solution.setDifficulty(3);
        }
        if (solution.getBenefit() == null) {
            solution.setBenefit(3);
        }
        
        solutionMapper.insertSolution(solution);
        return solution.getId();
    }

    /**
     * 获取解决方案详情
     *
     * @param solutionId 解决方案ID
     * @return 解决方案详情
     */
    @Override
    public RequirementAnalysisSolution detail(Long solutionId) {
        requireNonNull(solutionId, "solutionId");
        return solutionMapper.selectSolutionById(solutionId);
    }

    /**
     * 更新解决方案
     *
     * @param solution 解决方案实体，需包含 id
     * @return 影响行数
     */
    @Override
    public int update(RequirementAnalysisSolution solution) {
        requireNonNull(solution, "solution");
        requireNonNull(solution.getId(), "id");
        
        return solutionMapper.updateSolution(solution);
    }

    /**
     * 删除解决方案
     *
     * @param solutionId 解决方案ID
     * @return 影响行数
     */
    @Override
    public int remove(Long solutionId) {
        requireNonNull(solutionId, "solutionId");
        return solutionMapper.deleteSolutionById(solutionId);
    }

    /**
     * 批量创建解决方案
     *
     * @param analysisId 分析ID
     * @param solutions 解决方案列表
     * @return 创建的解决方案ID列表
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<Long> batchCreate(Long analysisId, List<RequirementAnalysisSolution> solutions) {
        if (analysisId == null) {
            throw new IllegalArgumentException("分析ID不能为空");
        }
        
        if (solutions == null || solutions.isEmpty()) {
            throw new IllegalArgumentException("解决方案列表不能为空");
        }
        
        String username = SecurityUtils.getNickName();
        Date now = DateUtils.getNowDate();
        
        // 预处理所有解决方案数据
        for (int i = 0; i < solutions.size(); i++) {
            RequirementAnalysisSolution solution = solutions.get(i);
            
            // 设置分析ID
            solution.setAnalysisId(analysisId);
            
            // 设置默认值
            if (solution.getStatus() == null) {
                solution.setStatus("draft");
            }
            if (solution.getDifficulty() == null) {
                solution.setDifficulty(3);
            }
            if (solution.getBenefit() == null) {
                solution.setBenefit(3);
            }
            
            // 设置创建信息
            solution.setCreateBy(username);
            solution.setCreateTime(now);
            solution.setDelFlag("0");
        }
        
        try {
            // 使用 ExecutorType.BATCH 的 SqlSession 进行批量插入
            List<Long> solutionIds = batchInsertWithExecutorType(solutions);
            log.info("批量创建解决方案成功，共插入 {} 条记录", solutionIds.size());
            return solutionIds;
        } catch (Exception e) {
            log.error("批量创建解决方案失败: {}", e.getMessage(), e);
            throw new ServiceException("批量创建解决方案失败: " + e.getMessage());
        }
    }

    /**
     * 使用 ExecutorType.BATCH 的 SqlSession 批量插入解决方案，提高性能
     *
     * @param solutions 解决方案列表
     * @return 创建的解决方案ID列表
     */
    private List<Long> batchInsertWithExecutorType(List<RequirementAnalysisSolution> solutions) {
        // 打开一个批处理类型的会话
        try (SqlSession sqlSession = sqlSessionFactory.openSession(ExecutorType.BATCH)) {
            RequirementAnalysisSolutionMapper mapper = sqlSession.getMapper(RequirementAnalysisSolutionMapper.class);
            List<Long> solutionIds = new ArrayList<>();
            
            for (int i = 0; i < solutions.size(); i++) {
                RequirementAnalysisSolution solution = solutions.get(i);
                mapper.insertSolution(solution); // 调用单条插入方法
                solutionIds.add(solution.getId()); // 收集生成的ID
                
                // 每积累1000条，刷新（执行）一次批处理
                if (i % 1000 == 0 && i > 0) {
                    sqlSession.flushStatements();
                }
            }
            // 执行剩余的批处理并提交事务
            sqlSession.flushStatements();
            sqlSession.commit();
            
            return solutionIds;
        } catch (Exception e) {
            log.error("批量插入解决方案失败: {}", e.getMessage(), e);
            throw e;
        }
    }
}
