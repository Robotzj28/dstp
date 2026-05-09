package com.ruoyi.dev.domain.dto;

import com.ruoyi.dev.domain.Requirement;
import com.ruoyi.dev.domain.TestCase;

import java.util.List;

/**
 * 批量创建需求请求参数
 * 
 * @author ruoyi
 */
public class BatchCreateCaseRequest {

    /** 项目ID */
    private Long projectId;

    /** 需求列表 */
    private List<TestCase> testCaseList;


    public List<TestCase> getTestCaseList() {
        return testCaseList;
    }

    public void setTestCaseList(List<TestCase> testCaseList) {
        this.testCaseList = testCaseList;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }
}
