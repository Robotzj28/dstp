package com.ruoyi.dev.domain.vo;

import java.io.Serializable;

/**
 * 合同模板视图对象
 *
 * @author yxzz
 */
public class ContractTemplateVO implements Serializable {
    
    private static final long serialVersionUID = 1L;

    /** 模板ID */
    private String id;
    
    /** 模板名称 */
    private String name;
    
    /** 模板描述 */
    private String description;
    
    /** 模板文件URL */
    private String url;
    
    // getter和setter方法
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getUrl() {
        return url;
    }
    
    public void setUrl(String url) {
        this.url = url;
    }
}