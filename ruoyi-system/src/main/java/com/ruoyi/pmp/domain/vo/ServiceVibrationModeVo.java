package com.ruoyi.pmp.domain.vo;


import lombok.Data;

import java.util.List;

/**
 * 整合返回echarts渲染
 */

@Data
public class ServiceVibrationModeVo {

    /** 楼层 */
    private List<Integer> floor;

    /** 竣工 */
    private List<Double> beCompleted;

    /** 去除桅杆 */
    private List<Double> removeMast;

    /** 阶段 1，2，3 */
    private Integer stage;
}
