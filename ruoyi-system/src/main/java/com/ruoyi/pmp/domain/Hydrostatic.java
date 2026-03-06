package com.ruoyi.pmp.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;

import java.util.Date;
import java.io.Serializable;

/**
 * 静力水准仪监测数据(Hydrostatic)实体类
 *
 * @author makejava
 * @since 2024-12-02 19:21:43
 */
@Data
public class Hydrostatic extends BaseEntity {
    private static final long serialVersionUID = -32292760352568400L;

    @TableId
    private Long id;

    @TableField(value = "aisle_1")
    private Float aisle1;
    @TableField(value = "aisle_2")
    private Float aisle2;
    @TableField(value = "aisle_3")
    private Float aisle3;
    @TableField(value = "aisle_4")
    private Float aisle4;
    @TableField(value = "aisle_5")
    private Float aisle5;
    @TableField(value = "aisle_6")
    private Float aisle6;
    @TableField(value = "aisle_7")
    private Float aisle7;
    @TableField(value = "aisle_8")
    private Float aisle8;
    @TableField(value = "aisle_9")
    private Float aisle9;
    @TableField(value = "aisle_10")
    private Float aisle10;


    private Date createTime;
/**
     * 区域
     */
    private String area;

    private Float floor;

    private String mansion;

    private Date receiveTime;

    private String code;

    private Integer alertLevel;

    private String alertAisle;

    @TableField(exist = false)
    private String alertValue;

    /**
     * 数据发送时间戳
     */
    @TableField(value = "send_timestamp")
    private Long sendTimestamp;

    /**
     * 数据接收到时间戳
     */
    @TableField(value = "receive_timestamp")
    private Long receiveTimestamp;

    /**
     * 数据时间戳差值
     */
    @TableField(value = "consume_timestamp")
    private Long consumeTimestamp;

    @TableField(exist = false)
    private Long projectId;

    @TableField(exist = false)
    private String projectName;

    @TableField(exist = false)
    private Integer category;

    private String code2;
}

