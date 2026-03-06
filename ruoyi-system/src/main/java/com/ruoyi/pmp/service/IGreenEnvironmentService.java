package com.ruoyi.pmp.service;

import java.util.List;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.pmp.domain.GreenEnvironment;

/**
 * 绿色低碳环境数据Service接口
 * 
 * @author ruoyi
 * @date 2025-08-25
 */
public interface IGreenEnvironmentService 
{
    /**
     * 查询绿色低碳环境数据
     * 
     * @param id 绿色低碳环境数据主键
     * @return 绿色低碳环境数据
     */
    public GreenEnvironment selectGreenEnvironmentById(Long id);

    /**
     * 查询绿色低碳环境数据列表
     * 
     * @param greenEnvironment 绿色低碳环境数据
     * @return 绿色低碳环境数据集合
     */
    public List<GreenEnvironment> selectGreenEnvironmentList(GreenEnvironment greenEnvironment);

    /**
     * 新增绿色低碳环境数据
     * 
     * @param greenEnvironment 绿色低碳环境数据
     * @return 结果
     */
    public int insertGreenEnvironment(GreenEnvironment greenEnvironment);

    /**
     * 修改绿色低碳环境数据
     * 
     * @param greenEnvironment 绿色低碳环境数据
     * @return 结果
     */
    public int updateGreenEnvironment(GreenEnvironment greenEnvironment);

    /**
     * 批量删除绿色低碳环境数据
     * 
     * @param ids 需要删除的绿色低碳环境数据主键集合
     * @return 结果
     */
    public int deleteGreenEnvironmentByIds(Long[] ids);

    /**
     * 删除绿色低碳环境数据信息
     * 
     * @param id 绿色低碳环境数据主键
     * @return 结果
     */
    public int deleteGreenEnvironmentById(Long id);

    AjaxResult getWebInfo(Long projectId);
}
