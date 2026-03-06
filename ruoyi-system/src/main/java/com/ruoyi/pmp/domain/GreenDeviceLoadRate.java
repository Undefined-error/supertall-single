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
 * 绿色低碳设备负荷率对象 green_device_load_rate
 *
 * @author ruoyi
 * @date 2025-08-25
 */
@Data //添加
@TableName("green_device_load_rate") //添加
public class GreenDeviceLoadRate extends BaseEntity implements Serializable {
private static final long serialVersionUID = 1L;

    /** 时间 */
            @Excel(name = "时间")
            private String time;

    /** 冷水机组 */
            @Excel(name = "冷水机组")
    private Double chiller;

    /** 冷却水泵 */
            @Excel(name = "冷却水泵")
            @TableField("cooling_water_pump")
            private Double coolingWaterPump;

    /** 冷却塔 */
            @Excel(name = "冷却塔")
            @TableField("cooling_tower")
            private Double coolingTower;

    /** 冷冻水泵 */
            @Excel(name = "冷冻水泵")
            @TableField("chilled_water_pump")
            private Double chilledWaterPump;

    /** 空调机组 */
            @Excel(name = "空调机组")
            @TableField("air_conditioning_unit")
            private Double airConditioningUnit;

    /** 新风机组 */
            @Excel(name = "新风机组")
            @TableField("fresh_air_unit")
            private Double freshAirUnit;

    /** 排风机组 */
            @Excel(name = "排风机组")
            @TableField("exhaust_unit")
            private Double exhaustUnit;

    /** 说明 */
            @Excel(name = "说明")
            private String instructions;



            @TableId
            private Long id;


            @TableField("project_id")
            private Long projectId;


            @TableField("project_name")
            private String projectName;
}