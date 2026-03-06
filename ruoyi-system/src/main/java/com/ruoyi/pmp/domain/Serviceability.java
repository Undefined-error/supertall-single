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
 * 长期服役性对象 serviceability
 *
 * @author ruoyi
 * @date 2025-03-22
 */
@Data //添加
@TableName("serviceability")
public class Serviceability  implements Serializable
        {
private static final long serialVersionUID = 1L;


            @TableId
            @JsonSerialize(using = ToStringSerializer.class)
            private Long id;

             /** 楼层 */
            @Excel(name = "楼层")
            @TableField("floor")
            private Integer floor;

            /** 修正前x-dir */
            @Excel(name = "修正前x-dir")
            @TableField("ago_xdir")
            private Double agoXdir;

             /** 修正后x-dir */
            @Excel(name = "修正后x-dir")
            @TableField("after_xdir")
            private Double afterXdir;

            /** 1 楼层剪力  2楼层刚度 3 最大楼层位移 4倾覆力矩 5最大层间位移交 */
            @Excel(name = "1 楼层剪力  2楼层刚度 3 最大楼层位移 4倾覆力矩 5最大层间位移交")
            @TableField("type")
            private Integer type;

            /** 修正前ydir */
            @Excel(name = "修正前ydir")
            @TableField("ago_ydir")
            private Double agoYdir;

            /** 修正后ydir */
            @Excel(name = "修正后ydir")
            @TableField("after_ydir")
            private Double afterYdir;

            /** $column.columnComment */
            @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
            @TableField("project_id")
            @JsonSerialize(using = ToStringSerializer.class)
            private Long projectId;

            /** $column.columnComment */
            @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
            @TableField("project_name")
            private String projectName;

            /** x变化率 */
            @Excel(name = "x变化率")
            @TableField("x_rate")
            private Double xRate;
}