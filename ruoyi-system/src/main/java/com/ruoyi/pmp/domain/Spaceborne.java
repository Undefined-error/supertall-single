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
 * 星载数据对象 spaceborne
 *
 * @author ruoyi
 * @date 2025-03-24
 */
@Data //添加
@TableName("spaceborne") //添加
public class Spaceborne  implements Serializable //修改
        {
private static final long serialVersionUID = 1L;

    /** $column.columnComment */
            @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
            private String height;

    /** $column.columnComment */
            @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
            private String vel;


            /** $column.columnComment */
            @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
            private String time;

            /** $column.columnComment */
            @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
            private String value;
 //添加
            @TableId
            private Long id;

            private String name;

            @TableField("project_id")
            private Long projectId;

            @TableField("project_name")
            private String projectName;

        }