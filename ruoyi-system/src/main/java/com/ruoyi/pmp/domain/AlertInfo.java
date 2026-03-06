package com.ruoyi.pmp.domain;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId; //添加
import com.baomidou.mybatisplus.annotation.TableName; //添加
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.ruoyi.validatedGroups.UpdateValidated;
import lombok.Data; //添加

import javax.validation.constraints.NotNull;
import java.io.Serializable; //添加


/**
 * 【请填写功能名称】对象 alert_info
 *
 * @author ruoyi
 * @date 2024-12-06
 */
@Data //添加
@TableName("alert_info") //添加
public class AlertInfo  implements Serializable {


    @TableId
    @NotNull(message = "主键ID不能为空", groups = {UpdateValidated.class})
    private Long id;

    /** 设备编码 */
    private String code;

    /** 设备名称 */
    private String deviceName;

    /** 设备类型1-倾角仪、2-静力水准仪、3-应力 */
    private Integer deviceType;

    /** 1-normal正常 2-yellow黄色 3-orange橙色 4-red红色 */
    private Integer alertLevel;

    /** 具体告警通道字段 */
    private String alertAisle;

    /** 关联表的具体数据id */
    private Long associatedTableId;

    /** 关联的表名称 */
    private String associatedTableName;


    private Date receiveTime;


    private Date createTime;

    private String alertValue;

    @JsonSerialize(using = ToStringSerializer.class)
    private Long deviceId;

    @NotNull(groups = {UpdateValidated.class}, message = "状态不能为空")
    private Integer status;

}