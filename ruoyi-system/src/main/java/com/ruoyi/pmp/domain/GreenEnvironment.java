package com.ruoyi.pmp.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId; //添加
import com.baomidou.mybatisplus.annotation.TableName; //添加
import lombok.Data; //添加
import java.io.Serializable; //添加
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 绿色低碳环境数据对象 green_environment
 *
 * @author ruoyi
 * @date 2025-08-25
 */
@Data //添加
@TableName("green_environment") //添加
public class GreenEnvironment extends BaseEntity implements Serializable {
private static final long serialVersionUID = 1L;

    /** 时间 */
            @Excel(name = "时间")
            private String time;

    /** 室外相对湿度 (%) */
            @Excel(name = "室外相对湿度 (%)")
            @TableField("out_humidity")
            private Double outHumidity;

    /** 室外干球温度 (℃) */
            @Excel(name = "室外干球温度 (℃)")
            @TableField("out_temperature")
            private Integer outTemperature;

    /** 室外CO₂浓度 (ppm) */
            @Excel(name = "室外CO₂浓度 (ppm)")
            @TableField("out_co2")
            private Integer outCo2;

    /** 室内相对湿度 (%) */
            @Excel(name = "室内相对湿度 (%)")
            @TableField("in_humidity")
            private String inHumidity;

    /** 室内干球温度 (℃) */
            @Excel(name = "室内干球温度 (℃)")
            @TableField("in_temperature")
            private String inTemperature;

    /** 室内CO₂浓度 (ppm) */
            @Excel(name = "室内CO₂浓度 (ppm)")
            @TableField("in_co2")
            private String inCo2;

    /** 室外焓值 (kJ/kg) */
            @Excel(name = "室外焓值 (kJ/kg)")
            @TableField("out_enthalpy")
            private Double outEnthalpy;

    /** 室内焓值 (kJ/kg) */
            @Excel(name = "室内焓值 (kJ/kg)")
            @TableField("in_enthalpy")
            private Double inEnthalpy;

    /** 模拟情景说明 */
            @Excel(name = "模拟情景说明")
            private String instructions;


            @TableId
            private Long id;

            @TableField("project_id")
            private Long projectId;

            @TableField("project_name")
            private String projectName;

}