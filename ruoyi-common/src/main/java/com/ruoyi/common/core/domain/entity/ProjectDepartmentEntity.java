package com.ruoyi.common.core.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName(value = "project_department")
public class ProjectDepartmentEntity {

    @TableId
    private String id;

    private String name;

    @TableField(value = "\"parentId\"")
    private String parentId;

    @TableField(value = "\"projectId\"")
    private String projectId;

    private String description;

    @TableField(value = "\"generatedBy\"")
    private String generatedBy;

    @TableField(value = "\"deletedAt\"")
    private Date deletedAt;

    private String tiers;

    @TableField(value = "\"createdAt\"")
    private Date createdAt;

    @TableField(value = "\"updatedAt\"")
    private Date updatedAt;
}
