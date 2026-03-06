package com.ruoyi.pmp.mapper;

import java.util.List;
import com.baomidou.mybatisplus.core.mapper.BaseMapper; //添加
import com.ruoyi.pmp.domain.GreenCompare;

/**
 * 绿色低碳数据对比Mapper接口
 *
 * @author ruoyi
 * @date 2025-08-25
 */
public interface GreenCompareMapper extends BaseMapper<GreenCompare> //修改
{
    /**
     * 查询绿色低碳数据对比
     *
     * @param id 绿色低碳数据对比主键
     * @return 绿色低碳数据对比
     */
    public GreenCompare selectGreenCompareById(Long id);

    /**
     * 查询绿色低碳数据对比列表
     *
     * @param greenCompare 绿色低碳数据对比
     * @return 绿色低碳数据对比集合
     */
    public List<GreenCompare> selectGreenCompareList(GreenCompare greenCompare);

    /**
     * 新增绿色低碳数据对比
     *
     * @param greenCompare 绿色低碳数据对比
     * @return 结果
     */
    public int insertGreenCompare(GreenCompare greenCompare);

    /**
     * 修改绿色低碳数据对比
     *
     * @param greenCompare 绿色低碳数据对比
     * @return 结果
     */
    public int updateGreenCompare(GreenCompare greenCompare);

    /**
     * 删除绿色低碳数据对比
     *
     * @param id 绿色低碳数据对比主键
     * @return 结果
     */
    public int deleteGreenCompareById(Long id);

    /**
     * 批量删除绿色低碳数据对比
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteGreenCompareByIds(Long[] ids);
}