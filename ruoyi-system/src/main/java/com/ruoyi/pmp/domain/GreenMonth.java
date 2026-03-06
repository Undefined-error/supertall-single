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
 * 绿色低碳月度数据对象 green_month
 *
 * @author ruoyi
 * @date 2025-08-25
 */
@Data //添加
@TableName("green_month")
public class GreenMonth extends BaseEntity implements Serializable  {
private static final long serialVersionUID = 1L;

            /** 月份 */
            @Excel(name = "月份")
            private String month;

            /** 空调总制冷量(万kWh) */
            @Excel(name = "空调总制冷量(万kWh)")
            @TableField("total_cooling")
            private String totalCooling;

            /** 设备散热量(万kWh) */
            @Excel(name = "设备散热量(万kWh)")
            @TableField("heat_dissipation")
            private Double heatDissipation;

            /** 空调总耗电量(万kWh) */
            @Excel(name = "空调总耗电量(万kWh)")
            @TableField("total_power")
            private Double totalPower;

            /** 占比 */
            @Excel(name = "占比")
            private String proportion;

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