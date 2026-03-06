package com.ruoyi.pmp.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId; //添加
import com.baomidou.mybatisplus.annotation.TableName; //添加
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Data; //添加
import java.io.Serializable; //添加
import java.util.Date;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 环境实时数据表对象 environment
 *
 * @author ruoyi
 * @date 2025-04-14
 */
@Data //添加
@Builder
@TableName("environment") //添加
public class Environment  implements Serializable {

    @TableId
    private Long id;

    @Excel(name = "辐射强度")
    private Double sr;

    /** 氧气浓度 */
    @Excel(name = "氧气浓度")
    private Double o2;

    /** 臭氧 */
    @Excel(name = "臭氧")
    private Double o3;

    /** 二氧化氮 */
    @Excel(name = "二氧化氮")
    private Double no2;

    /** 风向 */
    @Excel(name = "风向")
    private Double wd;

    /** 风速 */
    @Excel(name = "风速")
    private Double ws;

    /** 温度 */
    @Excel(name = "温度")
    private Double tp;

    /** 湿度 */
    @Excel(name = "湿度")
    private Double hd;

    /** 阵风速 */
    @Excel(name = "阵风速")
    private Double wv;

    /** 累计雨量 */
    @Excel(name = "累计雨量")
    private Double ar;

    /** 紫外线 */
    @Excel(name = "紫外线")
    private Double ur;

    /** 光照 */
    @Excel(name = "光照")
    private Double ll;

    /** 大气压 */
    @Excel(name = "大气压")
    private Double ap;

    @TableField(value = "device_id")
    private Long deviceId;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time")
    private Date createTime;

}