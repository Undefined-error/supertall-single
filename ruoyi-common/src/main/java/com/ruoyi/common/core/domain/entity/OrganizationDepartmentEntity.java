package com.ruoyi.common.core.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName(value = "project_organization_department")
public class OrganizationDepartmentEntity {

    @TableId
    private Long id;

    private String name;

    @TableField(value = "\"parentId\"")
    private Long parentId;

    @TableField(value = "\"organizationId\"")
    private String organizationId;

    private String description;

    @TableField(value = "\"generatedBy\"")
    private String generatedBy;

    @TableField(value = "\"deletedAt\"")
    private Date deletedAt;

    @TableField(value = "\"createdAt\"")
    private Date createdAt;

    @TableField(value = "\"updatedAt\"")
    private Date updatedAt;
}
