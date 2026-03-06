package com.ruoyi.pmp.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId; //添加
import com.baomidou.mybatisplus.annotation.TableName; //添加
import com.fasterxml.jackson.annotation.JsonFormat;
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
 * 振动 风速风向对象 wind_vibrate
 *
 * @author ruoyi
 * @date 2025-03-25
 */
@Data //添加
@TableName("wind_vibrate") //添加
public class WindVibrate  implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableField("pass_1")
    private Double pass1;

    @TableField("pass_2")
    private Double pass2;

    @TableField("pass_3")
    private Double pass3;

    @TableField("pass_4")
    private Double pass4;

    @TableField("pass_5")
    private Double pass5;

    @TableField("pass_6")
    private Double pass6;

    @TableField("pass_7")
    private Double pass7;

    @TableField("pass_8")
    private Double pass8;

    @TableField("pass_9")
    private Double pass9;

    @TableField("pass_10")
    private Double pass10;

    @TableField("pass_11")
    private Double pass11;

    @TableField("pass_12")
    private Double pass12;

    @TableField("pass_13")
    private Double pass13;

    @TableField("pass_14")
    private Double pass14;

    @TableField("pass_15")
    private Double pass15;

    @TableField("pass_16")
    private Double pass16;

    @TableField("wind_1")
    private Double wind1;

    @TableField("wind_2")
    private Double wind2;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField("create_time")
    private Date createTime;

    @TableId
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;

    @TableField("project_id")
    private Long projectId;
    
    @TableField("project_name")
    private String projectName;
}
