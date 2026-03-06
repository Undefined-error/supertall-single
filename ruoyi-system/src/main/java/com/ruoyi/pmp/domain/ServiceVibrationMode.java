package com.ruoyi.pmp.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId; //添加
import com.baomidou.mybatisplus.annotation.TableName; //添加
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Data; //添加
import java.io.Serializable; //添加
import java.util.Date;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 长期服役振型对象 service_vibration_mode
 *
 * @author ruoyi
 * @date 2025-03-22
 */
@Data //添加
@TableName("service_vibration_mode")
public class ServiceVibrationMode  implements Serializable {
private static final long serialVersionUID = 1L;

    /** $column.columnComment */
 //添加
            @TableId
            @JsonSerialize(using = ToStringSerializer.class)
            private Long id;

     /** 楼层 */
            @Excel(name = "楼层")
            @TableField("floor")
            private Integer floor;

    /** 竣工 */
            @Excel(name = "竣工")
            @TableField("be_completed")
            private Double beCompleted;

    /** 长期服役 */
            @Excel(name = "长期服役")
            @TableField("long_term_service")
            private Double longTermService;

    /** 去除桅杆 */
            @Excel(name = "去除桅杆")
            @TableField("remove_mast")
            private Double removeMast;

    /** 阶段 1，2，3 */
            @Excel(name = "阶段 1，2，3")
            @TableField("stage")
            private Integer stage;

    /** $column.columnComment */
            @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
            @TableField("project_id")
            @JsonSerialize(using = ToStringSerializer.class)
            private Long projectId;

    /** $column.columnComment */
            @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
            @TableField("project_name")
            private String projectName;

            @TableField("create_time")
            private Date createTime;

}