package com.ruoyi.pmp.service;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.pmp.domain.Serviceability;
import com.ruoyi.pmp.domain.vo.ServiceabilityVo;

import java.util.List;


/**
 * 长期服役性Service接口
 *
 * @author ruoyi
 * @date 2025-03-22
 */
public interface IServiceabilityService
{
    /**
     * 查询长期服役性
     *
     * @param id 长期服役性主键
     * @return 长期服役性
     */
    public Serviceability selectServiceabilityById(Long id);

    /**
     * 查询长期服役性列表
     *
     * @param serviceability 长期服役性
     * @return 长期服役性集合
     */
    public List<Serviceability> selectServiceabilityList(Serviceability serviceability);

    /**
     * 新增长期服役性
     *
     * @param serviceability 长期服役性
     * @return 结果
     */
    public int insertServiceability(Serviceability serviceability);

    /**
     * 修改长期服役性
     *
     * @param serviceability 长期服役性
     * @return 结果
     */
    public int updateServiceability(Serviceability serviceability);

    /**
     * 批量删除长期服役性
     *
     * @param ids 需要删除的长期服役性主键集合
     * @return 结果
     */
    public int deleteServiceabilityByIds(Long[] ids);

    /**
     * 删除长期服役性信息
     *
     * @param id 长期服役性主键
     * @return 结果
     */
    public int deleteServiceabilityById(String id);

    AjaxResult getInfoToWeb(Integer type);


    List<ServiceabilityVo> getServiceabilityEcharts();
}
