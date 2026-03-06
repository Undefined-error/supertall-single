package com.ruoyi.pmp.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.pmp.domain.ServiceVibrationMode;
import com.ruoyi.pmp.domain.vo.ServiceVibrationModeVo;

import java.util.List;

/**
 * 长期服役振型Service接口
 *
 * @author ruoyi
 * @date 2025-03-22
 */
public interface IServiceVibrationModeService extends IService<ServiceVibrationMode>
{
    /**
     * 查询长期服役振型
     *
     * @param id 长期服役振型主键
     * @return 长期服役振型
     */
    public ServiceVibrationMode selectServiceVibrationModeById(Long id);

    /**
     * 查询长期服役振型列表
     *
     * @param serviceVibrationMode 长期服役振型
     * @return 长期服役振型集合
     */
    public List<ServiceVibrationMode> selectServiceVibrationModeList(ServiceVibrationMode serviceVibrationMode);

    /**
     * 新增长期服役振型
     *
     * @param serviceVibrationMode 长期服役振型
     * @return 结果
     */
    public int insertServiceVibrationMode(ServiceVibrationMode serviceVibrationMode);

    /**
     * 修改长期服役振型
     *
     * @param serviceVibrationMode 长期服役振型
     * @return 结果
     */
    public int updateServiceVibrationMode(ServiceVibrationMode serviceVibrationMode);

    /**
     * 批量删除长期服役振型
     *
     * @param ids 需要删除的长期服役振型主键集合
     * @return 结果
     */
    public int deleteServiceVibrationModeByIds(Long[] ids);

    /**
     * 删除长期服役振型信息
     *
     * @param id 长期服役振型主键
     * @return 结果
     */
    public int deleteServiceVibrationModeById(Long id);

    AjaxResult getInfoToWeb(Integer stage);

    /**
     *
     * @return
     */
    public List<ServiceVibrationModeVo> getServiceVibrationModeEcharts();
}
