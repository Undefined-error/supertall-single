package com.ruoyi.common.core.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName(value = "project_application")
public class ApplicationEntity {
    @TableId
    private String id;
    @TableField(value = "\"name\"")
    private String name;
    @TableField(value = "\"logo\"")
    private String logo;
    @TableField(value = "\"version\"")
    private String version;

    // 前置应用
    @TableField(value = "\"pre_application\"")
    private String preApplication;

    // 创建人id
    @TableField(value = "\"generated\"")
    private String generated;
    @TableField(value = "\"description\"")
    private String description;

    // 应用文件id
    @TableField(value = "\"file\"")
    private String file;

    // 教程文件id
    @TableField(value = "\"course\"")
    private String course;
    @TableField(value = "\"created_time\"")
    private Date createdTime;
    @TableField(value = "\"status\"")
    private Integer status;
    @TableField(value = "\"version_status\"")

    // 是否为最新版本
    private Integer versionStatus;
    // 应用的最初版本
    @TableField(value = "\"parent_version\"")
    private String parentVersion;
}
