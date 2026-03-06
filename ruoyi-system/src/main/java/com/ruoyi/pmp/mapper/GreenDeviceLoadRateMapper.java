package com.ruoyi.pmp.mapper;

import java.util.List;
import com.baomidou.mybatisplus.core.mapper.BaseMapper; //添加
import com.ruoyi.pmp.domain.GreenDeviceLoadRate;

/**
 * 绿色低碳设备负荷率Mapper接口
 *
 * @author ruoyi
 * @date 2025-08-25
 */
public interface GreenDeviceLoadRateMapper extends BaseMapper<GreenDeviceLoadRate> //修改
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
     * 删除绿色低碳设备负荷率
     *
     * @param id 绿色低碳设备负荷率主键
     * @return 结果
     */
    public int deleteGreenDeviceLoadRateById(Long id);

    /**
     * 批量删除绿色低碳设备负荷率
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteGreenDeviceLoadRateByIds(Long[] ids);
}