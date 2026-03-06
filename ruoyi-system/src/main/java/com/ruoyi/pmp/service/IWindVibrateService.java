package com.ruoyi.pmp.service;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.pmp.domain.WindVibrate;
import com.ruoyi.pmp.domain.vo.WindVibrateVo;

import java.util.List;


/**
 * 振动 风速风向Service接口
 *
 * @author ruoyi
 * @date 2025-03-25
 */
public interface IWindVibrateService
{
    /**
     * 查询振动 风速风向
     *
     * @param id 振动 风速风向主键
     * @return 振动 风速风向
     */
    public WindVibrate selectWindVibrateById(Long id);

    /**
     * 查询振动 风速风向列表
     *
     * @param windVibrate 振动 风速风向
     * @return 振动 风速风向集合
     */
    public List<WindVibrate> selectWindVibrateList(WindVibrate windVibrate);

    /**
     * 新增振动 风速风向
     *
     * @param windVibrate 振动 风速风向
     * @return 结果
     */
    public int insertWindVibrate(WindVibrate windVibrate);

    /**
     * 修改振动 风速风向
     *
     * @param windVibrate 振动 风速风向
     * @return 结果
     */
    public int updateWindVibrate(WindVibrate windVibrate);

    /**
     * 批量删除振动 风速风向
     *
     * @param ids 需要删除的振动 风速风向主键集合
     * @return 结果
     */
    public int deleteWindVibrateByIds(Long[] ids);

    /**
     * 删除振动 风速风向信息
     *
     * @param id 振动 风速风向主键
     * @return 结果
     */
    public int deleteWindVibrateById(Long id);

    AjaxResult getWindInfoToWeb();

    AjaxResult getVibrateInfoToWeb();

    /**
     * 获取echart
     * @return
     */
    List<WindVibrateVo> getEchartData(Long projectId);
}
