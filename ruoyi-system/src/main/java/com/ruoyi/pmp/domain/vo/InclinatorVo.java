package com.ruoyi.pmp.domain.vo;


import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 *倾斜仪 echarts数据
 */
@Data
public class InclinatorVo {
    private List<Float> xList;
    private List<Float> yList;
    private List<Float> zList;
    private List<Date> timeList;
    private String code;
    private String projectName;
    private String deviceName;
    private List<String> addDates;

}
