package com.ruoyi.pmp.mapper;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.core.mapper.BaseMapper; //添加
import com.ruoyi.pmp.domain.Stressometer;


/**
 * 【请填写功能名称】Mapper接口
 *
 * @author ruoyi
 * @date 2024-12-05
 */
public interface StressometerMapper extends BaseMapper<Stressometer> //修改
{
    /**
     * 查询【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public Stressometer selectStressometerById(String id);

    /**
     * 查询【请填写功能名称】列表
     *
     * @param stressometer 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<Stressometer> selectStressometerList(Stressometer stressometer);

    /**
     * 新增【请填写功能名称】
     *
     * @param stressometer 【请填写功能名称】
     * @return 结果
     */
    public int insertStressometer(Stressometer stressometer);

    /**
     * 修改【请填写功能名称】
     *
     * @param stressometer 【请填写功能名称】
     * @return 结果
     */
    public int updateStressometer(Stressometer stressometer);

    /**
     * 删除【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteStressometerById(String id);

    /**
     * 批量删除【请填写功能名称】
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteStressometerByIds(String[] ids);

    List<String> selectCodeList();

    Stressometer selectOneOld(Map<String, Object> param);

    void insertOld(Stressometer stressometer);

    List<Object> selectStressometerOldList(Stressometer stressometer);
}