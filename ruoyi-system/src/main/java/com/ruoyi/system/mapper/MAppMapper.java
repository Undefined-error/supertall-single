package com.ruoyi.system.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.common.core.domain.entity.MApp;

import java.util.List;

/**
 * 【请填写功能名称】Mapper接口
 *
 * @author ruoyi
 * @date 2024-11-04
 */
public interface MAppMapper extends BaseMapper<MApp> //修改
{
    /**
     * 查询【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public MApp selectMAppById(Long id);

    /**
     * 查询【请填写功能名称】列表
     *
     * @param mApp 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<MApp> selectMAppList(MApp mApp);

    /**
     * 新增【请填写功能名称】
     *
     * @param mApp 【请填写功能名称】
     * @return 结果
     */
    public int insertMApp(MApp mApp);

    /**
     * 修改【请填写功能名称】
     *
     * @param mApp 【请填写功能名称】
     * @return 结果
     */
    public int updateMApp(MApp mApp);

    /**
     * 删除【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteMAppById(Long id);

    /**
     * 批量删除【请填写功能名称】
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMAppByIds(Long[] ids);

    MApp selectMAppByAppId(String appId);
}