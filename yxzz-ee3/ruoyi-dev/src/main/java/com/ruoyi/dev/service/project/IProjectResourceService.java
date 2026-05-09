package com.ruoyi.dev.service.project;

import com.ruoyi.dev.domain.vo.ProjectResourceVO;

/**
 * 项目资源Service接口
 *
 * @author yxzz
 */
public interface IProjectResourceService {

    /**
     * 获取项目人力资源配置清单
     *
     * @param applicationId 立项申请ID
     * @return 人力资源配置信息
     */
    ProjectResourceVO getResourceListByApplicationId(Long applicationId);
} 