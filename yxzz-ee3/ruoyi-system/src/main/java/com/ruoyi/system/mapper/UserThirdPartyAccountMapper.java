package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.UserThirdPartyAccount;

/**
 * 用户第三方账号绑定Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-19
 */
public interface UserThirdPartyAccountMapper 
{
    /**
     * 查询用户第三方账号绑定
     * 
     * @param id 用户第三方账号绑定主键
     * @return 用户第三方账号绑定
     */
    public UserThirdPartyAccount selectUserThirdPartyAccountById(Long id);

    /**
     * 查询用户第三方账号绑定列表
     * 
     * @param userId 用户ID
     * @return 用户第三方账号绑定集合
     */
    public List<UserThirdPartyAccount> selectByUserId(Long userId);

    /**
     * 根据用户ID和账号类型查询
     * 
     * @param userId 用户ID
     * @param accountType 账号类型
     * @return 用户第三方账号绑定
     */
    public UserThirdPartyAccount selectByUserIdAndType(Long userId, String accountType);

    /**
     * 根据第三方账号ID查询
     * 
     * @param accountType 账号类型
     * @param thirdPartyId 第三方账号ID
     * @return 用户第三方账号绑定
     */
    public UserThirdPartyAccount selectByThirdPartyId(String accountType, String thirdPartyId);

    /**
     * 新增用户第三方账号绑定
     * 
     * @param userThirdPartyAccount 用户第三方账号绑定
     * @return 结果
     */
    public int insertUserThirdPartyAccount(UserThirdPartyAccount userThirdPartyAccount);

    /**
     * 修改用户第三方账号绑定
     * 
     * @param userThirdPartyAccount 用户第三方账号绑定
     * @return 结果
     */
    public int updateUserThirdPartyAccount(UserThirdPartyAccount userThirdPartyAccount);

    /**
     * 删除用户第三方账号绑定
     * 
     * @param id 用户第三方账号绑定主键
     * @return 结果
     */
    public int deleteUserThirdPartyAccountById(Long id);

    /**
     * 批量删除用户第三方账号绑定
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUserThirdPartyAccountByIds(Long[] ids);
}
