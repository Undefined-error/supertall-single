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
 * 绿色低碳数据对比对象 green_compare
 *
 * @author ruoyi
 * @date 2025-08-25
 */
@Data //添加
@TableName("green_compare") //添加
public class GreenCompare extends BaseEntity implements Serializable {
private static final long serialVersionUID = 1L;


            @TableId
            private Long id;

    /** 优化前冷冻水量 */
            @Excel(name = "优化前冷冻水量")
            @TableField("before_freeze")
            private Integer beforeFreeze;

    /** 优化后冷冻水量 */
            @Excel(name = "优化后冷冻水量")
            @TableField("after_freeze")
            private Integer afterFreeze;

    /** 优化前冷冻水温 */
            @Excel(name = "优化前冷冻水温")
            @TableField("before_water_temperature")
            private Integer beforeWaterTemperature;

    /** 优化后冷冻水温 */
            @Excel(name = "优化后冷冻水温")
            @TableField("after_water_temperature")
            private Integer afterWaterTemperature;

    /** 优化前总送风量 */
            @Excel(name = "优化前总送风量")
            @TableField("before_wind")
            private Integer beforeWind;

    /** 优化后总送风量 */
            @Excel(name = "优化后总送风量")
            @TableField("after_wind")
            private Integer afterWind;

    /** 优化前新风比例(%) */
            @Excel(name = "优化前新风比例(%)")
            @TableField("before_new_wind")
            private Double beforeNewWind;

    /** 优化后新风比例(%) */
            @Excel(name = "优化后新风比例(%)")
            @TableField("after_new_wind")
            private Double afterNewWind;

    /** 优化前能耗达成率(%) */
            @Excel(name = "优化前能耗达成率(%)")
            @TableField("before_power")
            private Double beforePower;

    /** 优化后能耗达成率(%) */
            @Excel(name = "优化后能耗达成率(%)")
            @TableField("after_power")
            private Double afterPower;

    /** 优化前碳效等级 */
            @Excel(name = "优化前碳效等级")
            @TableField("before_carbon")
            private Integer beforeCarbon;

    /** 优化后碳效等级 */
            @Excel(name = "优化后碳效等级")
            @TableField("after_carbon")
            private Integer afterCarbon;

    /** 表冷器调节阀开启(%) */
            @Excel(name = "表冷器调节阀开启(%)")
            @TableField("control_valve")
            private Double controlValve;


            @Excel(name = "表冷器调节阀开启(%)")
            @TableField("before_control_value")
            private Double beforeControlValue;


    /** 加热器 false关闭  true开启 */
            @Excel(name = "加热器 false关闭  true开启")
            private Boolean heater;

            @TableField("project_id")
            private Long projectId;


            @TableField("project_name")
            private String projectName;

}