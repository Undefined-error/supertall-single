package com.ruoyi.pmp.domain.vo;

import lombok.Data;

import java.util.List;

/**
 * 整合用于echarts 显示
 */
@Data
public class CurtainWallListVo {
    private String projectName;
    private CurtainWallWebVo allEvaluate;

    private List<Double> evaluate; //评分
    private List<String>  name; //命名
}
