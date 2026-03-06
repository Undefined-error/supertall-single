package com.ruoyi.pmp.service;

import java.util.List;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.pmp.domain.GreenCompare;

/**
 * 绿色低碳数据对比Service接口
 * 
 * @author ruoyi
 * @date 2025-08-25
 */
public interface IGreenCompareService 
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
     * 批量删除绿色低碳数据对比
     * 
     * @param ids 需要删除的绿色低碳数据对比主键集合
     * @return 结果
     */
    public int deleteGreenCompareByIds(Long[] ids);

    /**
     * 删除绿色低碳数据对比信息
     * 
     * @param id 绿色低碳数据对比主键
     * @return 结果
     */
    public int deleteGreenCompareById(Long id);

    AjaxResult getWebInfo(Long projectId);
}
