package com.ruoyi.pmp.service.impl;

import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.pmp.domain.GreenEnvironment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl; //添加
import com.ruoyi.pmp.mapper.GreenDeviceLoadRateMapper;
import com.ruoyi.pmp.domain.GreenDeviceLoadRate;
import com.ruoyi.pmp.service.IGreenDeviceLoadRateService;

/**
 * 绿色低碳设备负荷率Service业务层处理
 *
 * @author ruoyi
 * @date 2025-08-25
 */
@Service
public class GreenDeviceLoadRateServiceImpl extends ServiceImpl<GreenDeviceLoadRateMapper, GreenDeviceLoadRate> implements IGreenDeviceLoadRateService //修改
{
    @Autowired
    private GreenDeviceLoadRateMapper greenDeviceLoadRateMapper;

    @Override
    public AjaxResult getWebInfo(Long projectId) {
        if (projectId == null) {
            return AjaxResult.error("projectId 不能为空");
        }
        LambdaQueryWrapper<GreenDeviceLoadRate> greenEnvironmentLambdaQueryWrapper = new LambdaQueryWrapper<>();
        greenEnvironmentLambdaQueryWrapper.eq(GreenDeviceLoadRate::getProjectId, projectId);
        greenEnvironmentLambdaQueryWrapper.orderByAsc(GreenDeviceLoadRate::getTime);
        return AjaxResult.success(greenDeviceLoadRateMapper.selectList(greenEnvironmentLambdaQueryWrapper));
    }

    /**
     * 查询绿色低碳设备负荷率
     *
     * @param id 绿色低碳设备负荷率主键
     * @return 绿色低碳设备负荷率
     */
    @Override
    public GreenDeviceLoadRate selectGreenDeviceLoadRateById(Long id)
    {
        return greenDeviceLoadRateMapper.selectGreenDeviceLoadRateById(id);
    }

    /**
     * 查询绿色低碳设备负荷率列表
     *
     * @param greenDeviceLoadRate 绿色低碳设备负荷率
     * @return 绿色低碳设备负荷率
     */
    @Override
    public List<GreenDeviceLoadRate> selectGreenDeviceLoadRateList(GreenDeviceLoadRate greenDeviceLoadRate)
    {
        return greenDeviceLoadRateMapper.selectGreenDeviceLoadRateList(greenDeviceLoadRate);
    }

    /**
     * 新增绿色低碳设备负荷率
     *
     * @param greenDeviceLoadRate 绿色低碳设备负荷率
     * @return 结果
     */
    @Override
    public int insertGreenDeviceLoadRate(GreenDeviceLoadRate greenDeviceLoadRate)
    {
            return greenDeviceLoadRateMapper.insertGreenDeviceLoadRate(greenDeviceLoadRate);
    }

    /**
     * 修改绿色低碳设备负荷率
     *
     * @param greenDeviceLoadRate 绿色低碳设备负荷率
     * @return 结果
     */
    @Override
    public int updateGreenDeviceLoadRate(GreenDeviceLoadRate greenDeviceLoadRate)
    {
        return greenDeviceLoadRateMapper.updateGreenDeviceLoadRate(greenDeviceLoadRate);
    }

    /**
     * 批量删除绿色低碳设备负荷率
     *
     * @param ids 需要删除的绿色低碳设备负荷率主键
     * @return 结果
     */
    @Override
    public int deleteGreenDeviceLoadRateByIds(Long[] ids)
    {
        return greenDeviceLoadRateMapper.deleteGreenDeviceLoadRateByIds(ids);
    }

    /**
     * 删除绿色低碳设备负荷率信息
     *
     * @param id 绿色低碳设备负荷率主键
     * @return 结果
     */
    @Override
    public int deleteGreenDeviceLoadRateById(Long id)
    {
        return greenDeviceLoadRateMapper.deleteGreenDeviceLoadRateById(id);
    }
}