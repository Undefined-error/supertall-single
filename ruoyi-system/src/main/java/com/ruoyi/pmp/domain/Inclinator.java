package com.ruoyi.pmp.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.Date;
import java.io.Serializable;

/**
 * (Inclinator)实体类
 *
 * @author makejava
 * @since 2024-12-02 10:10:40
 */

/**
 * 倾斜仪
 */
@Getter
@Setter
@ToString
@NoArgsConstructor
public class Inclinator  extends BaseEntity {

    private static final long serialVersionUID = -77941427749737728L;

    private Long id;

    private Float x;

    private Float y;

    private Float z;
/**
     * 拟合
     */
    private Float matching;
/**
     * 温度
     */
    private Float temperature;

    private Date createTime;

    private String code;

    private Date receiveTime;

    private String address;

    private Float floor;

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

    private String code2;
}

