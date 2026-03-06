package com.ruoyi.pmp.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.io.Serializable;

/**
 * (PmpRelationDevice)实体类
 *
 * @author makejava
 * @since 2024-11-28 15:31:14
 */
@Setter
@Getter
public class PmpRelationDevice implements Serializable {

    private static final long serialVersionUID = 134490568785587790L;

    @TableId
    private Long id;

    @TableField("create_id")
    private Long createId;

    @TableField("project_id")
    private Long projectId;

    @TableField("create_time")
    private Date createTime;

    @TableField("device_id")
    private Long deviceId;


}

