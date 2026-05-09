package com.ruoyi.common.config;

import com.ruoyi.common.service.impl.GitLabApiService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @Author: keynes
 * @CreateTime: 2024-03-27  14:17
 * @Description: TODO
 **/
@Configuration
@ConditionalOnClass({GitLabApiService.class})
@EnableConfigurationProperties({GitLabApiConfig.class})
public class GitLabAutoConfiguration {


    @Bean
    @ConditionalOnMissingBean
    public GitLabApiService gitLabApiService(GitLabApiConfig config){
        return new GitLabApiService(config);
    }


}
