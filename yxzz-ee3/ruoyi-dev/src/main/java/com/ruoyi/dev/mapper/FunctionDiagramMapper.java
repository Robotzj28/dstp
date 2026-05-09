package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.FunctionDiagram;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface FunctionDiagramMapper {
    FunctionDiagram selectFunctionDiagramById(Long id);
    List<FunctionDiagram> selectFunctionDiagramListWithParams(@Param("diagram") FunctionDiagram diagram,
                                                              @Param("params") Map<String, Object> params);
    int insertFunctionDiagram(FunctionDiagram diagram);
    int updateFunctionDiagram(FunctionDiagram diagram);
    int deleteFunctionDiagramById(Long id);
} 