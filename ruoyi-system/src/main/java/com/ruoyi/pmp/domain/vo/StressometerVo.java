package com.ruoyi.pmp.domain.vo;

import lombok.Data;

import java.util.List;

@Data
public class StressometerVo {

    /**
     * zx_sz 通道温度
     */
    private List<Float> zxSz1;

    private List<Float> zxSz2;

    private List<Float> zxSz3;

    private List<Float> zxSz4;

    /**
     *  zx_zz 应变
     */
    private List<Float> zxZz1;

    private List<Float> zxZz2;

    private List<Float> zxZz3;

    private List<Float> zxZz4;

    private List<String> createTime;

    private String code; //设备序列号
    private String projectName; //项目名称

    private String code2;

    private List<String> addDates;
}
