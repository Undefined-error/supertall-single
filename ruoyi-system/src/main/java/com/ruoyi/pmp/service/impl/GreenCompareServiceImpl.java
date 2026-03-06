package com.ruoyi.pmp.service.impl;

import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.pmp.domain.GreenDeviceLoadRate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl; //添加
import com.ruoyi.pmp.mapper.GreenCompareMapper;
import com.ruoyi.pmp.domain.GreenCompare;
import com.ruoyi.pmp.service.IGreenCompareService;

/**
 * 绿色低碳数据对比Service业务层处理
 *
 * @author ruoyi
 * @date 2025-08-25
 */
@Service
public class GreenCompareServiceImpl extends ServiceImpl<GreenCompareMapper, GreenCompare> implements IGreenCompareService //修改
{
    @Autowired
    private GreenCompareMapper greenCompareMapper;


    @Override
    public AjaxResult getWebInfo(Long projectId) {
        if (projectId == null) {
            return AjaxResult.error("projectId 不能为空");
        }
        LambdaQueryWrapper<GreenCompare> greenEnvironmentLambdaQueryWrapper = new LambdaQueryWrapper<>();
        greenEnvironmentLambdaQueryWrapper.eq(GreenCompare::getProjectId, projectId);
        return AjaxResult.success(greenCompareMapper.selectOne(greenEnvironmentLambdaQueryWrapper));
    }

    /**
     * 查询绿色低碳数据对比
     *
     * @param id 绿色低碳数据对比主键
     * @return 绿色低碳数据对比
     */
    @Override
    public GreenCompare selectGreenCompareById(Long id)
    {
        return greenCompareMapper.selectGreenCompareById(id);
    }

    /**
     * 查询绿色低碳数据对比列表
     *
     * @param greenCompare 绿色低碳数据对比
     * @return 绿色低碳数据对比
     */
    @Override
    public List<GreenCompare> selectGreenCompareList(GreenCompare greenCompare)
    {
        return greenCompareMapper.selectGreenCompareList(greenCompare);
    }

    /**
     * 新增绿色低碳数据对比
     *
     * @param greenCompare 绿色低碳数据对比
     * @return 结果
     */
    @Override
    public int insertGreenCompare(GreenCompare greenCompare)
    {
            return greenCompareMapper.insertGreenCompare(greenCompare);
    }

    /**
     * 修改绿色低碳数据对比
     *
     * @param greenCompare 绿色低碳数据对比
     * @return 结果
     */
    @Override
    public int updateGreenCompare(GreenCompare greenCompare)
    {
        return greenCompareMapper.updateGreenCompare(greenCompare);
    }

    /**
     * 批量删除绿色低碳数据对比
     *
     * @param ids 需要删除的绿色低碳数据对比主键
     * @return 结果
     */
    @Override
    public int deleteGreenCompareByIds(Long[] ids)
    {
        return greenCompareMapper.deleteGreenCompareByIds(ids);
    }

    /**
     * 删除绿色低碳数据对比信息
     *
     * @param id 绿色低碳数据对比主键
     * @return 结果
     */
    @Override
    public int deleteGreenCompareById(Long id)
    {
        return greenCompareMapper.deleteGreenCompareById(id);
    }
}