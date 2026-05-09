package com.ruoyi.framework.aspectj;

import com.ruoyi.common.annotation.RequiresPermissions;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.Logical;
import com.ruoyi.common.utils.StringUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.ruoyi.framework.web.service.PermissionService;

import java.lang.reflect.Method;

/**
 * 权限注解处理
 *
 * @author ruoyi
 */
@Aspect
@Component
public class PermissionAspect {
    /**
     * 权限服务
     */
    @Autowired
    private PermissionService permissionService;

    /**
     * 权限注解切点
     */
    @Pointcut("@annotation(com.ruoyi.common.annotation.RequiresPermissions) || @annotation(com.ruoyi.common.annotation.RequiresRoles)")
    public void permissionPointCut() {}

    /**
     * 环绕通知处理
     *
     * @param point 切点
     * @return 结果
     * @throws Throwable 异常
     */
    @Around("permissionPointCut()")
    public Object around(ProceedingJoinPoint point) throws Throwable {
        // 验证权限
        if (hasPermission(point)) {
            return point.proceed();
        }
        return AjaxResult.error(403, "没有权限访问该资源");
    }

    /**
     * 验证是否有权限
     *
     * @param point 切点
     * @return 是否有权限
     */
    private boolean hasPermission(ProceedingJoinPoint point) {
        MethodSignature signature = (MethodSignature) point.getSignature();
        Method method = signature.getMethod();

        // 获取方法上的权限注解
        RequiresPermissions annotation = method.getAnnotation(RequiresPermissions.class);
        if (annotation != null) {
            String[] permissions = annotation.value();
            if (StringUtils.isEmpty(permissions)) {
                return true;
            }
            
            // 根据logical属性确定验证方式
            if (annotation.logical() == Logical.AND) {
                // AND模式：需要所有权限都存在
                for (String permission : permissions) {
                    if (!permissionService.hasPermi(permission)) {
                        return false;
                    }
                }
                return true;
            } else {
                // OR模式：只需要任一权限存在
                for (String permission : permissions) {
                    if (permissionService.hasPermi(permission)) {
                        return true;
                    }
                }
                return false;
            }
        }

        // 默认允许访问
        return true;
    }
}