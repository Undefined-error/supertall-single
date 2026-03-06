package com.ruoyi.pmp.domain;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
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
 * 多阶多模对象 multimode
 *
 * @author ruoyi
 * @date 2025-07-08
 */
@Data //添加
@TableName("multimode")
public class Multimode extends BaseEntity implements Serializable {
private static final long serialVersionUID = 1L;

            @TableId
            @JsonSerialize(using = ToStringSerializer.class)
            private Long id;

            /** 原始数据 */
            @Excel(name = "原始数据")
            private Double old;

         /** 修正后数据 */
            @Excel(name = "修正后数据")
            private Double after;

            /** 原始数据是否有效1是  0否 */
            @Excel(name = "原始数据是否有效",readConverterExp = "0=否,1=是")
            private Integer effective;

            /** 数据生成时间 */
            @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
            @Excel(name = "数据生成时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
            private Date time;

            /** 数据有效上限 */
            @Excel(name = "数据有效上限")
            @TableField("max_value")
            private Double maxValue;

            /** 数据有效下限 */
            @Excel(name = "数据有效下限")
            @TableField("min_value")
            private Double minValue;

            /** 导入批次uid */
            private String uid;

            @Excel(name = "数据类型 " , readConverterExp = "1=倾角仪,2=静力水准仪,3=应力计" )
            private Integer category;


            private Integer del;

}