package com.ruoyi.pmp.service;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.pmp.domain.Environment;

/**
 * 环境实时数据表Service接口
 * 
 * @author ruoyi
 * @date 2025-04-14
 */
public interface IEnvironmentService extends IService<Environment>
{
    /**
     * 查询环境实时数据表
     *
     * @param id 环境实时数据表主键
     * @return 环境实时数据表
     */
    public Environment selectEnvironmentById(Long id);

    /**
     * 查询环境实时数据表列表
     *
     * @param environment 环境实时数据表
     * @return 环境实时数据表集合
     */
    public List<Environment> selectEnvironmentList(Environment environment);

    /**
     * 新增环境实时数据表
     *
     * @param environment 环境实时数据表
     * @return 结果
     */
    public int insertEnvironment(Environment environment);

    /**
     * 修改环境实时数据表
     *
     * @param environment 环境实时数据表
     * @return 结果
     */
    public int updateEnvironment(Environment environment);

    /**
     * 批量删除环境实时数据表
     *
     * @param ids 需要删除的环境实时数据表主键集合
     * @return 结果
     */
    public int deleteEnvironmentByIds(Long[] ids);

    /**
     * 删除环境实时数据表信息
     *
     * @param id 环境实时数据表主键
     * @return 结果
     */
    public int deleteEnvironmentById(Long id);

    AjaxResult getDataInfo(Long projectId);
}
