package com.ruoyi.system.domain.request;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.annotation.Excel.ColumnType;
import com.ruoyi.common.core.domain.BaseEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

/**
 *
 * @author ruoyi
 */
public class BindTestCaseRequest
{
    private static final long serialVersionUID = 1L;

    private List<Long> testCaseIds;
    private Long testPlanId;
    private Boolean replaceMode;


    public List<Long> getTestCaseIds() {
        return testCaseIds;
    }

    public void setTestCaseIds(List<Long> testCaseIds) {
        this.testCaseIds = testCaseIds;
    }

    public Long getTestPlanId() {
        return testPlanId;
    }

    public void setTestPlanId(Long testPlanId) {
        this.testPlanId = testPlanId;
    }

    public Boolean getReplaceMode() {
        return replaceMode;
    }

    public void setReplaceMode(Boolean replaceMode) {
        this.replaceMode = replaceMode;
    }
}
