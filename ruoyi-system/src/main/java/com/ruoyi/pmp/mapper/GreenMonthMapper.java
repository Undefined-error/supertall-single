package com.ruoyi.pmp.mapper;

import java.util.List;
import com.baomidou.mybatisplus.core.mapper.BaseMapper; //添加
import com.ruoyi.pmp.domain.GreenMonth;

/**
 * 绿色低碳月度数据Mapper接口
 *
 * @author ruoyi
 * @date 2025-08-25
 */
public interface GreenMonthMapper extends BaseMapper<GreenMonth> //修改
{
    /**
     * 查询绿色低碳月度数据
     *
     * @param id 绿色低碳月度数据主键
     * @return 绿色低碳月度数据
     */
    public GreenMonth selectGreenMonthById(Long id);

    /**
     * 查询绿色低碳月度数据列表
     *
     * @param greenMonth 绿色低碳月度数据
     * @return 绿色低碳月度数据集合
     */
    public List<GreenMonth> selectGreenMonthList(GreenMonth greenMonth);

    /**
     * 新增绿色低碳月度数据
     *
     * @param greenMonth 绿色低碳月度数据
     * @return 结果
     */
    public int insertGreenMonth(GreenMonth greenMonth);

    /**
     * 修改绿色低碳月度数据
     *
     * @param greenMonth 绿色低碳月度数据
     * @return 结果
     */
    public int updateGreenMonth(GreenMonth greenMonth);

    /**
     * 删除绿色低碳月度数据
     *
     * @param id 绿色低碳月度数据主键
     * @return 结果
     */
    public int deleteGreenMonthById(Long id);

    /**
     * 批量删除绿色低碳月度数据
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteGreenMonthByIds(Long[] ids);
}