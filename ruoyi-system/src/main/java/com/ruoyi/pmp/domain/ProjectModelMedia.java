package com.ruoyi.pmp.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@TableName(value = "project_model_media")
public class ProjectModelMedia {

    private Long id;

    private String originalName;

    private Long mediaId;

    private Long projectId;

    private java.util.Date createTime;

    private Long fileSize;

}
