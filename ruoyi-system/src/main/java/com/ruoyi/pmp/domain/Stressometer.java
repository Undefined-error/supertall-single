package com.ruoyi.pmp.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.Map;

/**
 * 【请填写功能名称】对象 stressometer
 *
 * @author ruoyi
 * @date 2024-12-05
 */
@Data //添加
@TableName("stressometer")
public class Stressometer  extends BaseEntity implements Serializable {
private static final long serialVersionUID = 1L;


    @TableId
    private Long id;

    @TableField(value = "pass_1")
    private Float pass1;

    @TableField(value = "pass_2")
    private Float pass2;

    @TableField(value = "pass_3")
    private Float pass3;


    private String code;

    /** 告警等级 1正常 2黄色 3橙色 4红色 */

    private Integer alertLevel;

    /** 具体告警通道逗号分割 */

    private String alertAisle;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date receiveTime;


    private Float zxZz1;

    private Float zxZz2;

    private Float zxZz3;

    private Float zxZz4;

    private Float zxSz1;

    private Float zxSz2;

    private Float zxSz3;

    private Float zxSz4;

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
    private String projectName;

    @TableField(exist = false)
    private Long projectId;


    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    private String code2;
}