package com.ruoyi.pmp.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId; //添加
import com.baomidou.mybatisplus.annotation.TableName; //添加
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Data; //添加
import java.io.Serializable; //添加
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 无人机航点对象 waypoints
 *
 * @author ruoyi
 * @date 2025-03-25
 */
@Data //添加
@TableName("waypoints") //添加
public class Waypoints  implements Serializable {
private static final long serialVersionUID = 1L;



    private String label;



    private Double latitude;

    private Double longitude;


    private Double altitude;


    @TableId
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;

    @TableField("project_id")
    private Long projectId;

    @TableField("project_name")
    private String projectName;
}
