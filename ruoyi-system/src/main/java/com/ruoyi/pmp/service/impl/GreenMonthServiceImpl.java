package com.ruoyi.pmp.service.impl;

import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.pmp.domain.GreenEnvironment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl; //添加
import com.ruoyi.pmp.mapper.GreenMonthMapper;
import com.ruoyi.pmp.domain.GreenMonth;
import com.ruoyi.pmp.service.IGreenMonthService;

/**
 * 绿色低碳月度数据Service业务层处理
 *
 * @author ruoyi
 * @date 2025-08-25
 */
@Service
public class GreenMonthServiceImpl extends ServiceImpl<GreenMonthMapper, GreenMonth> implements IGreenMonthService //修改
{
    @Autowired
    private GreenMonthMapper greenMonthMapper;

    @Override
    public AjaxResult getWebInfo(Long projectId) {
        if (projectId == null) {
            return AjaxResult.error("projectId 不能为空");
        }
        LambdaQueryWrapper<GreenMonth> greenEnvironmentLambdaQueryWrapper = new LambdaQueryWrapper<>();
        greenEnvironmentLambdaQueryWrapper.eq(GreenMonth::getProjectId, projectId);
        greenEnvironmentLambdaQueryWrapper.orderByAsc(GreenMonth::getId);
        return AjaxResult.success(greenMonthMapper.selectList(greenEnvironmentLambdaQueryWrapper));
    }

    /**
     * 查询绿色低碳月度数据
     *
     * @param id 绿色低碳月度数据主键
     * @return 绿色低碳月度数据
     */
    @Override
    public GreenMonth selectGreenMonthById(Long id)
    {
        return greenMonthMapper.selectGreenMonthById(id);
    }

    /**
     * 查询绿色低碳月度数据列表
     *
     * @param greenMonth 绿色低碳月度数据
     * @return 绿色低碳月度数据
     */
    @Override
    public List<GreenMonth> selectGreenMonthList(GreenMonth greenMonth)
    {
        return greenMonthMapper.selectGreenMonthList(greenMonth);
    }

    /**
     * 新增绿色低碳月度数据
     *
     * @param greenMonth 绿色低碳月度数据
     * @return 结果
     */
    @Override
    public int insertGreenMonth(GreenMonth greenMonth)
    {
            return greenMonthMapper.insertGreenMonth(greenMonth);
    }

    /**
     * 修改绿色低碳月度数据
     *
     * @param greenMonth 绿色低碳月度数据
     * @return 结果
     */
    @Override
    public int updateGreenMonth(GreenMonth greenMonth)
    {
        return greenMonthMapper.updateGreenMonth(greenMonth);
    }

    /**
     * 批量删除绿色低碳月度数据
     *
     * @param ids 需要删除的绿色低碳月度数据主键
     * @return 结果
     */
    @Override
    public int deleteGreenMonthByIds(Long[] ids)
    {
        return greenMonthMapper.deleteGreenMonthByIds(ids);
    }

    /**
     * 删除绿色低碳月度数据信息
     *
     * @param id 绿色低碳月度数据主键
     * @return 结果
     */
    @Override
    public int deleteGreenMonthById(Long id)
    {
        return greenMonthMapper.deleteGreenMonthById(id);
    }
}