package com.ruoyi.pmp.domain.vo;

import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 水准仪 echarts数据整合返回给前端
 */
@Data
public class HydrostaticVo {

    private List<Float> aisle1;
    private List<Float> aisle2;
    private List<Float> aisle3;
    private List<Float> aisle4;
    private List<Float> aisle5;
    private List<Float> aisle6;
    private List<Float> aisle7;
    private List<Float> aisle8;
    private List<Float> aisle9;
    private List<Float> aisle10;

    private List<String> time; // 修改为String类型
    private String code; //设备序列号
    private String projectName; //项目名称
    private String deviceName; // 设备名称
}
