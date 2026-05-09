package com.ruoyi.web.controller.system;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.system.service.ISysUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.ruoyi.system.domain.SysLogininfor;
import com.ruoyi.system.domain.UserLoginDevice;
import com.ruoyi.system.domain.UserThirdPartyAccount;
import com.ruoyi.system.domain.request.DeviceRemoveRequest;
import com.ruoyi.system.domain.request.PasswordChangeRequest;
import com.ruoyi.system.domain.request.ThirdPartyBindRequest;
import com.ruoyi.system.domain.request.ThirdPartyUnbindRequest;
import com.ruoyi.system.domain.request.TwoFactorRequest;
import com.ruoyi.system.service.ISysLogininforService;
import com.ruoyi.system.service.IUserSecurityService;

/**
 * 用户账号安全Controller
 * 
 * @author ruoyi
 * @date 2024-01-19
 */
@RestController
@RequestMapping("/api/user/security")
@Validated
public class UserSecurityController extends BaseController
{
    private static final Logger logger = LoggerFactory.getLogger(UserSecurityController.class);
    
    @Autowired
    private IUserSecurityService userSecurityService;
    
    @Autowired
    private ISysLogininforService logininforService;
    
    @Autowired
    private ISysUserService userService;

    /**
     * 获取安全概览
     * 安全评分算法
     * 基础分数：60分
     * 密码强度：+0-20分
     * 两步验证：+20分
     * 绑定完整性：+0-15分
     * 异常检测：-0-25分
     */
    @GetMapping("/overview")
    public AjaxResult getSecurityOverview()
    {
        Long userId = getUserId();
        Map<String, Object> overview = userSecurityService.getSecurityOverview(userId);
        return AjaxResult.success("查询成功", overview);
    }

    /**
     * 修改密码（新版接口，符合文档规范）
     */
    @Log(title = "修改密码", businessType = BusinessType.UPDATE)
    @PutMapping("/password")
    public AjaxResult updatePassword(@Valid @RequestBody PasswordChangeRequest request)
    {
        // 验证新密码与确认密码是否一致
        if (!request.getNewPassword().equals(request.getConfirmPassword()))
        {
            return error("两次输入的密码不一致");
        }
        
        Long userId = getUserId();
        try
        {
            // 直接调用现有的密码修改逻辑以保持一致性
            SysUser user = userService.selectUserById(userId);
            if (user == null)
            {
                return error("用户不存在");
            }
            
            // 验证当前密码
            if (!SecurityUtils.matchesPassword(request.getCurrentPassword(), user.getPassword()))
            {
                return error("当前密码错误");
            }
            
            // 验证新密码与当前密码不同
            if (SecurityUtils.matchesPassword(request.getNewPassword(), user.getPassword()))
            {
                return error("新密码不能与旧密码相同");
            }
            
            // 加密新密码并更新
            String encryptedPassword = SecurityUtils.encryptPassword(request.getNewPassword());
            user.setPassword(encryptedPassword);
            user.setPwdUpdateDate(DateUtils.getNowDate());
            
            if (userService.updateUser(user) > 0)
            {
                Map<String, Object> data = new HashMap<>();
                data.put("userId", userId);
                data.put("updateTime", DateUtils.getNowDate());
                return AjaxResult.success("密码修改成功", data);
            }
            else
            {
                return error("密码修改失败");
            }
        }
        catch (Exception e)
        {
            logger.error("密码修改异常", e);
            return error("密码修改异常，请联系管理员");
        }
    }

    /**
     * 获取两步验证状态
     */
    @GetMapping("/two-factor")
    public AjaxResult getTwoFactorStatus()
    {
        Long userId = getUserId();
        Map<String, Object> status = userSecurityService.getTwoFactorStatus(userId);
        return AjaxResult.success("查询成功", status);
    }

    /**
     * 切换两步验证
     */
    @Log(title = "切换两步验证", businessType = BusinessType.UPDATE)
    @PutMapping("/two-factor")
    public AjaxResult updateTwoFactor(@Valid @RequestBody TwoFactorRequest request)
    {
        Long userId = getUserId();
        boolean result = userSecurityService.updateTwoFactor(userId, request.getEnabled());
        
        if (result)
        {
            Map<String, Object> data = new HashMap<>();
            data.put("userId", userId);
            data.put("enabled", request.getEnabled());
            data.put("updateTime", DateUtils.getNowDate());
            return AjaxResult.success("两步验证设置成功", data);
        }
        else
        {
            return error("两步验证设置失败");
        }
    }

    /**
     * 获取登录设备列表
     */
    @GetMapping("/devices")
    public AjaxResult getLoginDevices()
    {
        Long userId = getUserId();
        List<UserLoginDevice> devices = userSecurityService.getLoginDevices(userId);
        return AjaxResult.success("查询成功", devices);
    }

    /**
     * 移除登录设备
     */
    @Log(title = "移除登录设备", businessType = BusinessType.DELETE)
    @DeleteMapping("/devices/remove")
    public AjaxResult removeDevice(@Valid @RequestBody DeviceRemoveRequest request)
    {
        Long userId = getUserId();
        boolean result = userSecurityService.removeDevice(userId, request.getDeviceId());
        
        if (result)
        {
            Map<String, Object> data = new HashMap<>();
            data.put("deviceId", request.getDeviceId());
            data.put("removeTime", DateUtils.getNowDate());
            return AjaxResult.success("设备已移除", data);
        }
        else
        {
            return error("设备移除失败");
        }
    }

    /**
     * 移除所有其他设备
     */
    @Log(title = "移除所有其他设备", businessType = BusinessType.DELETE)
    @DeleteMapping("/devices/remove-all")
    public AjaxResult removeAllOtherDevices()
    {
        Long userId = getUserId();
        int count = userSecurityService.removeAllOtherDevices(userId);
        
        Map<String, Object> data = new HashMap<>();
        data.put("removedCount", count);
        data.put("removeTime", DateUtils.getNowDate());
        return AjaxResult.success("已移除 " + count + " 个设备", data);
    }

    /**
     * 获取登录记录
     */
    @GetMapping("/login-logs")
    public TableDataInfo getLoginLogs(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            @RequestParam(value = "startTime", required = false) String startTime,
            @RequestParam(value = "endTime", required = false) String endTime,
            @RequestParam(value = "status", required = false) String status)
    {
        startPage();
        
        // 构建查询条件
        SysLogininfor logininfor = new SysLogininfor();
        logininfor.setUserName(getUsername()); // 只查询当前用户的登录记录
        logininfor.setStatus(status);
        
        // 设置时间范围
        if (startTime != null && endTime != null)
        {
            Map<String, Object> params = new HashMap<>();
            params.put("beginTime", startTime);
            params.put("endTime", endTime);
            logininfor.setParams(params);
        }
        
        List<SysLogininfor> list = logininforService.selectLogininforList(logininfor);
        return getDataTable(list);
    }

    /**
     * 获取第三方账号绑定
     */
    @GetMapping("/third-party")
    public AjaxResult getThirdPartyAccounts()
    {
        Long userId = getUserId();
        List<UserThirdPartyAccount> accounts = userSecurityService.getThirdPartyAccounts(userId);
        return AjaxResult.success("查询成功", accounts);
    }

    /**
     * 绑定第三方账号
     */
    @Log(title = "绑定第三方账号", businessType = BusinessType.INSERT)
    @PostMapping("/third-party/bind")
    public AjaxResult bindThirdPartyAccount(@Valid @RequestBody ThirdPartyBindRequest request)
    {
        Long userId = getUserId();
        boolean result = userSecurityService.bindThirdPartyAccount(userId, request.getAccountType(), request.getAuthCode());
        
        if (result)
        {
            Map<String, Object> data = new HashMap<>();
            data.put("accountType", request.getAccountType());
            data.put("bindTime", DateUtils.getNowDate());
            return AjaxResult.success("账号绑定成功", data);
        }
        else
        {
            return error("账号绑定失败");
        }
    }

    /**
     * 解绑第三方账号
     */
    @Log(title = "解绑第三方账号", businessType = BusinessType.DELETE)
    @DeleteMapping("/third-party/unbind")
    public AjaxResult unbindThirdPartyAccount(@Valid @RequestBody ThirdPartyUnbindRequest request)
    {
        Long userId = getUserId();
        boolean result = userSecurityService.unbindThirdPartyAccount(userId, request.getAccountType());
        
        if (result)
        {
            Map<String, Object> data = new HashMap<>();
            data.put("accountType", request.getAccountType());
            data.put("unbindTime", DateUtils.getNowDate());
            return AjaxResult.success("账号解绑成功", data);
        }
        else
        {
            return error("账号解绑失败");
        }
    }
}
