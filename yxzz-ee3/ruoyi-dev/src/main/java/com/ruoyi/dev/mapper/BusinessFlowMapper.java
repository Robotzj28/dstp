package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.BusinessFlow;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface BusinessFlowMapper {
    BusinessFlow selectBusinessFlowById(Long id);
    List<BusinessFlow> selectBusinessFlowListWithParams(@Param("flow") BusinessFlow flow,
                                                        @Param("params") Map<String, Object> params);
    int insertBusinessFlow(BusinessFlow flow);
    int updateBusinessFlow(BusinessFlow flow);
    int deleteBusinessFlowById(Long id);
} 