package com.ruoyi.common.core.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;


@TableName(value = "project_organization" )
@Data
public class OrganizationEntity {

    @TableId
    private Long id;

    private String name;

    private String cover;

    private String description;

    @TableField(value = "\"generatedBy\"")
    private Long generatedBy;

    private String generatedByName;

    @TableField(value = "\"parentId\"")
    private String parentId;

    private Integer status;

    private String district;

    //private Integer deleted;

    @TableField(value = "\"createdAt\"")
    private Date createdAt;

    @TableField(value = "\"updatedAt\"")
    private Date updatedAt;

    private String chain;

}
