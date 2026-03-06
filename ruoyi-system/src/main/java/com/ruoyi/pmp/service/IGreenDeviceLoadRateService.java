package com.ruoyi.pmp.service;

import java.util.List;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.pmp.domain.GreenDeviceLoadRate;

/**
 * 绿色低碳设备负荷率Service接口
 * 
 * @author ruoyi
 * @date 2025-08-25
 */
public interface IGreenDeviceLoadRateService 
{
    /**
     * 查询绿色低碳设备负荷率
     * 
     * @param id 绿色低碳设备负荷率主键
     * @return 绿色低碳设备负荷率
     */
    public GreenDeviceLoadRate selectGreenDeviceLoadRateById(Long id);

    /**
     * 查询绿色低碳设备负荷率列表
     * 
     * @param greenDeviceLoadRate 绿色低碳设备负荷率
     * @return 绿色低碳设备负荷率集合
     */
    public List<GreenDeviceLoadRate> selectGreenDeviceLoadRateList(GreenDeviceLoadRate greenDeviceLoadRate);

    /**
     * 新增绿色低碳设备负荷率
     * 
     * @param greenDeviceLoadRate 绿色低碳设备负荷率
     * @return 结果
     */
    public int insertGreenDeviceLoadRate(GreenDeviceLoadRate greenDeviceLoadRate);

    /**
     * 修改绿色低碳设备负荷率
     * 
     * @param greenDeviceLoadRate 绿色低碳设备负荷率
     * @return 结果
     */
    public int updateGreenDeviceLoadRate(GreenDeviceLoadRate greenDeviceLoadRate);

    /**
     * 批量删除绿色低碳设备负荷率
     * 
     * @param ids 需要删除的绿色低碳设备负荷率主键集合
     * @return 结果
     */
    public int deleteGreenDeviceLoadRateByIds(Long[] ids);

    /**
     * 删除绿色低碳设备负荷率信息
     * 
     * @param id 绿色低碳设备负荷率主键
     * @return 结果
     */
    public int deleteGreenDeviceLoadRateById(Long id);

    AjaxResult getWebInfo(Long projectId);
}
