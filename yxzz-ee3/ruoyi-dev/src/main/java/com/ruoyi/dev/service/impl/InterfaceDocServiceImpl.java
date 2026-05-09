package com.ruoyi.dev.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.domain.InterfaceDoc;
import com.ruoyi.dev.domain.dto.InterfaceDocQueryRequest;
import com.ruoyi.dev.domain.dto.InterfaceDocDetailRequest;
import com.ruoyi.dev.mapper.InterfaceDocMapper;
import com.ruoyi.dev.service.IInterfaceDocService;


/**
 * 接口文档管理Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class InterfaceDocServiceImpl implements IInterfaceDocService 
{
    @Autowired
    private InterfaceDocMapper interfaceDocMapper;

    /**
     * 查询接口文档
     * 
     * @param id 接口文档主键
     * @return 接口文档
     */
    @Override
    public InterfaceDoc selectInterfaceDocById(Long id)
    {
        return interfaceDocMapper.selectInterfaceDocById(id);
    }

    /**
     * 根据组合ID和类型查询接口文档详情
     * 
     * @param interfaceDoc 查询条件（组合ID和类型）
     * @return 接口文档详情
     */
    @Override
    public InterfaceDoc selectInterfaceDocByCompositeId(InterfaceDoc interfaceDoc)
    {
        if (interfaceDoc == null || !StringUtils.hasText(interfaceDoc.getType()))
        {
            return null;
        }
        return interfaceDocMapper.selectInterfaceDocByCompositeId(interfaceDoc);
    }

    /**
     * 查询接口文档列表
     * 
     * @param interfaceDoc 接口文档查询条件
     * @return 接口文档集合
     */
    @Override
    public List<InterfaceDoc> selectInterfaceDocList(InterfaceDoc interfaceDoc)
    {
        return interfaceDocMapper.selectInterfaceDocList(interfaceDoc);
    }

    /**
     * 分页查询接口文档列表（使用请求对象）
     * 
     * @param request 查询请求参数
     * @return 接口文档列表
     */
    @Override
    public List<InterfaceDoc> selectInterfaceDocListWithRequest(InterfaceDocQueryRequest request)
    {
        // 将请求对象转换为实体对象进行查询
        InterfaceDoc interfaceDoc = new InterfaceDoc();
        interfaceDoc.setProjectId(request.getProjectId());
        interfaceDoc.setEndpointId(request.getEndpointId());
        interfaceDoc.setModuleId(request.getModuleId());
        interfaceDoc.setMenuId(request.getMenuId());
        interfaceDoc.setFunctionId(request.getFunctionId());
        interfaceDoc.setType(request.getType());
        interfaceDoc.setFileName(request.getFileName());
        
        return interfaceDocMapper.selectInterfaceDocList(interfaceDoc);
    }

    /**
     * 根据层级关系获取接口文档详情（使用请求对象）
     * 
     * @param request 详情查询请求参数
     * @return 接口文档详情
     */
    @Override
    public InterfaceDoc getInterfaceDocDetail(InterfaceDocDetailRequest request)
    {
        // 将请求对象转换为实体对象进行查询
        InterfaceDoc interfaceDoc = new InterfaceDoc();
        interfaceDoc.setProjectId(request.getProjectId());
        interfaceDoc.setEndpointId(request.getEndpointId());
        interfaceDoc.setModuleId(request.getModuleId());
        interfaceDoc.setMenuId(request.getMenuId());
        interfaceDoc.setFunctionId(request.getFunctionId());
        interfaceDoc.setType(request.getType());
        
        return interfaceDocMapper.selectInterfaceDocByCompositeId(interfaceDoc);
    }



    /**
     * 新增接口文档
     * 
     * @param interfaceDoc 接口文档
     * @return 结果
     */
    @Override
    public int insertInterfaceDoc(InterfaceDoc interfaceDoc)
    {
        // 验证必填字段
        if (!StringUtils.hasText(interfaceDoc.getFileName()) || 
            !StringUtils.hasText(interfaceDoc.getType()))
        {
            return 0;
        }
        

        
        // 检查文件名唯一性
        if (!checkFileNameUnique(interfaceDoc))
        {
            return 0;
        }
        

        
        // 设置创建信息
        interfaceDoc.setCreateBy(SecurityUtils.getNickName());
        interfaceDoc.setCreateTime(DateUtils.getNowDate());
        interfaceDoc.setDelFlag("0");
        
        return interfaceDocMapper.insertInterfaceDoc(interfaceDoc);
    }

    /**
     * 修改接口文档
     * 
     * @param interfaceDoc 接口文档
     * @return 结果
     */
    @Override
    public int updateInterfaceDoc(InterfaceDoc interfaceDoc)
    {
        // 验证文件名唯一性（如果修改了文件名）
        if (StringUtils.hasText(interfaceDoc.getFileName()) && 
            !checkFileNameUnique(interfaceDoc))
        {
            return 0;
        }
        

        
        // 设置更新信息
        interfaceDoc.setUpdateBy(SecurityUtils.getNickName());
        interfaceDoc.setUpdateTime(DateUtils.getNowDate());
        
        return interfaceDocMapper.updateInterfaceDoc(interfaceDoc);
    }

    /**
     * 根据组合ID和类型修改接口文档
     * 
     * @param interfaceDoc 接口文档
     * @return 结果
     */
    @Override
    public int updateInterfaceDocByCompositeId(InterfaceDoc interfaceDoc)
    {
        if (interfaceDoc == null || !StringUtils.hasText(interfaceDoc.getType()))
        {
            return 0;
        }
        

        
        // 验证文件名唯一性（如果修改了文件名）
        if (StringUtils.hasText(interfaceDoc.getFileName()) && 
            !checkFileNameUnique(interfaceDoc))
        {
            return 0;
        }
        

        
        // 设置更新信息
        interfaceDoc.setUpdateBy(SecurityUtils.getNickName());
        interfaceDoc.setUpdateTime(DateUtils.getNowDate());
        
        return interfaceDocMapper.updateInterfaceDocByCompositeId(interfaceDoc);
    }

    /**
     * 批量删除接口文档
     * 
     * @param ids 需要删除的接口文档主键
     * @return 结果
     */
    @Override
    public int deleteInterfaceDocByIds(Long[] ids)
    {
        return interfaceDocMapper.deleteInterfaceDocByIds(ids);
    }

    /**
     * 删除接口文档信息
     * 
     * @param id 接口文档主键
     * @return 结果
     */
    @Override
    public int deleteInterfaceDocById(Long id)
    {
        return interfaceDocMapper.deleteInterfaceDocById(id);
    }

    /**
     * 根据组合ID和类型删除接口文档
     * 
     * @param interfaceDoc 接口文档
     * @return 结果
     */
    @Override
    public int deleteInterfaceDocByCompositeId(InterfaceDoc interfaceDoc)
    {
        if (interfaceDoc == null || !StringUtils.hasText(interfaceDoc.getType()))
        {
            return 0;
        }
        

        
        return interfaceDocMapper.deleteInterfaceDocByCompositeId(interfaceDoc);
    }

    /**
     * 检查文件名在同层级下是否唯一
     * 
     * @param interfaceDoc 接口文档
     * @return true 唯一，false 重复
     */
    @Override
    public boolean checkFileNameUnique(InterfaceDoc interfaceDoc)
    {
        if (interfaceDoc == null || !StringUtils.hasText(interfaceDoc.getFileName()) || 
            !StringUtils.hasText(interfaceDoc.getType()))
        {
            return false;
        }
        
        int count = interfaceDocMapper.checkFileNameUnique(interfaceDoc);
        return count == 0;
    }
}
