package com.ruoyi.common.core.mybatis;

import java.lang.reflect.Field;
import java.util.Date;
import java.util.Properties;

import org.apache.ibatis.executor.Executor;
import org.apache.ibatis.mapping.MappedStatement;
import org.apache.ibatis.mapping.SqlCommandType;
import org.apache.ibatis.plugin.Interceptor;
import org.apache.ibatis.plugin.Intercepts;
import org.apache.ibatis.plugin.Invocation;
import org.apache.ibatis.plugin.Plugin;
import org.apache.ibatis.plugin.Signature;
import org.springframework.stereotype.Component;

import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.DateUtils;

/**
 * MyBatis拦截器：自动填充BaseEntity的创建和更新字段
 * 
 * @author ruoyi
 */
@Component
@Intercepts({@Signature(type = Executor.class, method = "update", args = {MappedStatement.class, Object.class})})
public class BaseEntityInterceptor implements Interceptor
{
    @Override
    public Object intercept(Invocation invocation) throws Throwable
    {
        MappedStatement mappedStatement = (MappedStatement) invocation.getArgs()[0];
        SqlCommandType sqlCommandType = mappedStatement.getSqlCommandType();
        Object parameter = invocation.getArgs()[1];
        
        if (parameter != null && parameter instanceof BaseEntity)
        {
            BaseEntity baseEntity = (BaseEntity) parameter;
            
            if (SqlCommandType.INSERT.equals(sqlCommandType))
            {
                // 插入操作，设置创建信息
                if (baseEntity.getCreateBy() == null)
                {
                    try 
                    {
                        baseEntity.setCreateBy(SecurityUtils.getUsername());
                    } 
                    catch (Exception e) 
                    {
                        // 如果获取不到当前用户，设置为系统
                        baseEntity.setCreateBy("system");
                    }
                }
                
                if (baseEntity.getCreateTime() == null)
                {
                    baseEntity.setCreateTime(DateUtils.getNowDate());
                }
                
                // 同时设置createUserId字段（如果存在）
                setCreateUserId(baseEntity);
            }
            else if (SqlCommandType.UPDATE.equals(sqlCommandType))
            {
                // 更新操作，设置更新信息
                try 
                {
                    baseEntity.setUpdateBy(SecurityUtils.getUsername());
                } 
                catch (Exception e) 
                {
                    baseEntity.setUpdateBy("system");
                }
                
                baseEntity.setUpdateTime(DateUtils.getNowDate());
                
                // 同时设置updateUserId字段（如果存在）
                setUpdateUserId(baseEntity);
            }
        }
        
        return invocation.proceed();
    }
    
    /**
     * 通过反射设置createUserId字段
     */
    private void setCreateUserId(BaseEntity entity)
    {
        try
        {
            Field field = entity.getClass().getDeclaredField("createUserId");
            if (field != null)
            {
                field.setAccessible(true);
                if (field.get(entity) == null)
                {
                    try
                    {
                        Long userId = SecurityUtils.getUserId();
                        field.set(entity, userId.toString());
                    }
                    catch (Exception e)
                    {
                        field.set(entity, "0");
                    }
                }
            }
        }
        catch (Exception e)
        {
            // 字段不存在或其他异常，忽略
        }
    }
    
    /**
     * 通过反射设置updateUserId字段
     */
    private void setUpdateUserId(BaseEntity entity)
    {
        try
        {
            Field field = entity.getClass().getDeclaredField("updateUserId");
            if (field != null)
            {
                field.setAccessible(true);
                try
                {
                    Long userId = SecurityUtils.getUserId();
                    field.set(entity, userId.toString());
                }
                catch (Exception e)
                {
                    field.set(entity, "0");
                }
            }
        }
        catch (Exception e)
        {
            // 字段不存在或其他异常，忽略
        }
    }

    @Override
    public Object plugin(Object target)
    {
        return Plugin.wrap(target, this);
    }

    @Override
    public void setProperties(Properties properties)
    {
        // 可以通过properties配置一些参数
    }
} 