package com.ruoyi.pmp.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.pmp.domain.Hydrostatic;
import com.ruoyi.pmp.domain.vo.HydrostaticVo;

import java.util.List;
import java.util.Map;

public interface IHydrostaticService extends IService<Hydrostatic> {
    List<Map<String, Object>> gethydrostaticEcharts(Long id,String code);

    /**
     * 查询静力水准仪数据列表（分页）
     * @param hydrostatic
     * @return
     */
    List<Hydrostatic> selectHydrostaticList(Hydrostatic hydrostatic);

    List<Object> getThreeTypeList(Hydrostatic hydrostatic);
}
