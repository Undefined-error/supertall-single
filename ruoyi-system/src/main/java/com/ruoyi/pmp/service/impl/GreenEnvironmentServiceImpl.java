package com.ruoyi.pmp.service.impl;

import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.core.domain.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl; //添加
import com.ruoyi.pmp.mapper.GreenEnvironmentMapper;
import com.ruoyi.pmp.domain.GreenEnvironment;
import com.ruoyi.pmp.service.IGreenEnvironmentService;

/**
 * 绿色低碳环境数据Service业务层处理
 *
 * @author ruoyi
 * @date 2025-08-25
 */
@Service
public class GreenEnvironmentServiceImpl extends ServiceImpl<GreenEnvironmentMapper, GreenEnvironment> implements IGreenEnvironmentService //修改
{
    @Autowired
    private GreenEnvironmentMapper greenEnvironmentMapper;


    @Override
    public AjaxResult getWebInfo(Long projectId) {
        if (projectId == null) {
            return AjaxResult.error("projectId 不能为空");
        }
        LambdaQueryWrapper<GreenEnvironment> greenEnvironmentLambdaQueryWrapper = new LambdaQueryWrapper<>();
        greenEnvironmentLambdaQueryWrapper.eq(GreenEnvironment::getProjectId, projectId);
        greenEnvironmentLambdaQueryWrapper.orderByAsc(GreenEnvironment::getTime);
        return AjaxResult.success(greenEnvironmentMapper.selectList(greenEnvironmentLambdaQueryWrapper));
    }

    /**
     * 查询绿色低碳环境数据
     *
     * @param id 绿色低碳环境数据主键
     * @return 绿色低碳环境数据
     */
    @Override
    public GreenEnvironment selectGreenEnvironmentById(Long id)
    {
        return greenEnvironmentMapper.selectGreenEnvironmentById(id);
    }

    /**
     * 查询绿色低碳环境数据列表
     *
     * @param greenEnvironment 绿色低碳环境数据
     * @return 绿色低碳环境数据
     */
    @Override
    public List<GreenEnvironment> selectGreenEnvironmentList(GreenEnvironment greenEnvironment)
    {
        return greenEnvironmentMapper.selectGreenEnvironmentList(greenEnvironment);
    }

    /**
     * 新增绿色低碳环境数据
     *
     * @param greenEnvironment 绿色低碳环境数据
     * @return 结果
     */
    @Override
    public int insertGreenEnvironment(GreenEnvironment greenEnvironment)
    {
            return greenEnvironmentMapper.insertGreenEnvironment(greenEnvironment);
    }

    /**
     * 修改绿色低碳环境数据
     *
     * @param greenEnvironment 绿色低碳环境数据
     * @return 结果
     */
    @Override
    public int updateGreenEnvironment(GreenEnvironment greenEnvironment)
    {
        return greenEnvironmentMapper.updateGreenEnvironment(greenEnvironment);
    }

    /**
     * 批量删除绿色低碳环境数据
     *
     * @param ids 需要删除的绿色低碳环境数据主键
     * @return 结果
     */
    @Override
    public int deleteGreenEnvironmentByIds(Long[] ids)
    {
        return greenEnvironmentMapper.deleteGreenEnvironmentByIds(ids);
    }

    /**
     * 删除绿色低碳环境数据信息
     *
     * @param id 绿色低碳环境数据主键
     * @return 结果
     */
    @Override
    public int deleteGreenEnvironmentById(Long id)
    {
        return greenEnvironmentMapper.deleteGreenEnvironmentById(id);
    }
}