package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.Requirement;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

public interface RequirementMapper {
    Requirement selectRequirementById(Long id);
    List<Requirement> selectRequirementListWithParams(@Param("requirement") Requirement requirement,
                                                      @Param("params") Map<String, Object> params);
    int insertRequirement(Requirement requirement);
    int updateRequirement(Requirement requirement);
    int deleteRequirementById(Long id);
    int deleteRequirementByIds(Long[] ids);
    int countRequirementListWithParams(@Param("requirement") Requirement requirement,
                                       @Param("params") Map<String, Object> params);
} 