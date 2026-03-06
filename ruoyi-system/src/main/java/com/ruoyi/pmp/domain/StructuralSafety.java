package com.ruoyi.pmp.domain;

import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.Date;

/**
 * 结构安全
 * @author lll
 * @date 2025/03/21
 */
@Data
@TableName("structural_safety")
public class StructuralSafety {

    @TableId
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;

    @TableField("type")
    private Integer type;

    @TableField(value = "start_frequency",updateStrategy = FieldStrategy.ALWAYS)
    private Double startFrequency;

    @TableField(value = "now_frequency",updateStrategy = FieldStrategy.ALWAYS)
    private Double nowFrequency;

    @TableField(value = "inclination",updateStrategy = FieldStrategy.ALWAYS)
    private Double inclination;

    @TableField(value = "inclination_limit",updateStrategy = FieldStrategy.ALWAYS)
    private Double inclinationLimit;

    @TableField("safe_level")
    private String safeLevel;

    @TableField("ranks")
    private Integer ranks;

    @TableField("time")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date time;

    @TableField("create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @TableField("project_id")
    @JsonSerialize(using = ToStringSerializer.class)
    @NotBlank(message = "项目id不能为空")
    private Long projectId;

    @TableField("project_name")
    private String projectName;
}
