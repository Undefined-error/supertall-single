package com.ruoyi.pmp.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 返回echarts结构数据
 */
@Data
public class StructuralSafetyVo {

    private Long projectId;

    private String projectName;

    private List<Double> startFrequency;    //初始频率
    private List<Double>  nowFrequency;  //当前频率
    private List<Double> rate; //变化率 =初始频率-当前频率

    private List<Double> inclination; //倾斜率
    private List<Double> inclinationLimit; //极限

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private List<Date> createTime; //时间

}
