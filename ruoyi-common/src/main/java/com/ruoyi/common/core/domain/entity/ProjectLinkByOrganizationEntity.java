package com.ruoyi.common.core.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName(value = "project_link_by_organization")
public class ProjectLinkByOrganizationEntity {

    @TableId
    private Long id;

    @TableField(value = "\"projectId\"")
    private Long projectId;

//    private String projectName;

    @TableField(value = "\"organizationId\"")
    private Long organizationId;

    @TableField(value = "\"generatedBy\"")
    private Long generatedBy;

//    private String generatedByName;

    @TableField(value = "\"createdAt\"")
    private Date createdAt;

    @TableField(value = "\"updatedAt\"")
    private Date updatedAt;
}
