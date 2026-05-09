package com.ruoyi.framework.security.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.domain.UserApiKey;
import com.ruoyi.system.service.IUserApiKeyService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.framework.web.service.SysPermissionService;

/**
 * API Key 过滤器：读取请求头 X-API-Key，进行基础认证（不校验状态/有效期/IP白名单/scope/限流）。
 */
@Component
public class ApiKeyAuthenticationFilter extends OncePerRequestFilter {

    public static final String API_KEY_HEADER = "X-API-Key";

    @Autowired
    private IUserApiKeyService userApiKeyService;

    @Autowired
    private ISysUserService userService;

    // 加载角色/菜单权限，保证与默认登录方式一致
    @Autowired
    private SysPermissionService permissionService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, java.io.IOException {
        // 如果已通过JWT或其它方式认证，则跳过
        if (StringUtils.isNotNull(SecurityUtils.getAuthentication())) {
            chain.doFilter(request, response);
            return;
        }
        String apiKey = request.getHeader(API_KEY_HEADER);
        if (StringUtils.isNotEmpty(apiKey)) {
            UserApiKey record = userApiKeyService.authenticate(apiKey);
            if (record != null) {
                SysUser sysUser = userService.selectUserById(record.getUserId());
                if (sysUser != null) {
                    LoginUser loginUser = new LoginUser();
                    loginUser.setUser(sysUser);
                    loginUser.setUserId(sysUser.getUserId());
                    loginUser.setDeptId(sysUser.getDeptId());
                    // 加载权限集合
                    loginUser.setPermissions(permissionService.getMenuPermission(sysUser));
                    UsernamePasswordAuthenticationToken authenticationToken =
                            new UsernamePasswordAuthenticationToken(loginUser, null, loginUser.getAuthorities());
                    authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                }
            }
        }
        chain.doFilter(request, response);
    }
}