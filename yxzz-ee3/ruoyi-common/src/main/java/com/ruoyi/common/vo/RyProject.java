package com.ruoyi.common.vo;

import java.io.Serializable;

/**
 * @Author: keynes
 * @CreateTime: 2024-03-27  14:49
 * @Description: TODO
 **/
public class RyProject implements Serializable {

    private Long id; //项目ID

    private String name;

    private String description;

    private Boolean isPublic;

    private Long creatorId;

    private String path;

    private String httpUrlToRepo;



    public RyProject(){}


    public RyProject(String name,String description,Boolean isPublic,Long id,Long creatorId,String path){
        this.name = name;
        this.description = description;
        this.isPublic = isPublic;
        this.id = id;
        this.creatorId = creatorId;
        this.path = path;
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

    public Boolean getPublic() {
        return isPublic;
    }

    public void setPublic(Boolean aPublic) {
        isPublic = aPublic;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCreatorId() {
        return creatorId;
    }

    public void setCreatorId(Long creatorId) {
        this.creatorId = creatorId;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getHttpUrlToRepo() {
        return httpUrlToRepo;
    }

    public void setHttpUrlToRepo(String httpUrlToRepo) {
        this.httpUrlToRepo = httpUrlToRepo;
    }
}
