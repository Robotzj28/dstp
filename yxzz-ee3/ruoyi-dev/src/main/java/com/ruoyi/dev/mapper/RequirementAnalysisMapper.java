package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.RequirementAnalysis;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface RequirementAnalysisMapper {
    RequirementAnalysis selectRequirementAnalysisById(Long id);
    List<RequirementAnalysis> selectRequirementAnalysisListWithParams(@Param("analysis") RequirementAnalysis analysis,
                                                                      @Param("params") Map<String, Object> params);
    int countRequirementAnalysisListWithParams(@Param("analysis") RequirementAnalysis analysis,
                                               @Param("params") Map<String, Object> params);
    int insertRequirementAnalysis(RequirementAnalysis analysis);
    int updateRequirementAnalysis(RequirementAnalysis analysis);
    int deleteRequirementAnalysisById(Long id);
} 