package com.ruoyi.pmp.domain.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 数据整合用于显示echars
 */
@Data
public class WindVibrateVo {

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private List<Date> createTime;
    private List<Double> pass1;
    private List<Double> pass2;
    private List<Double> pass3;
    private List<Double> pass4;
    private List<Double> pass5;
    private List<Double> pass6;
    private List<Double> pass7;
    private List<Double> pass8;
    private List<Double> pass9;
    private List<Double> pass10;
    private List<Double> pass11;
    private List<Double> pass12;
    private List<Double> pass13;
    private List<Double> pass14;
    private List<Double> pass15;
    private List<Double> pass16;

    private List<Double> windSpeed1;
    private List<Double> windSpeed2;



}
