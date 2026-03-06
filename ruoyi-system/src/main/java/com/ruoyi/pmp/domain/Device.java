package com.ruoyi.pmp.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.ruoyi.system.domain.AttachFile;
import lombok.Data;

import java.util.List;

@Data
public class Device {

    @TableId
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;

    private String name;

    private Short category;

    private java.util.Date createTime;

    private java.util.Date updateTime;

    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<KeyValuePair> performanceParameter;

    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<KeyValuePair> initialParameter;

    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<AttachFile> files;

    private List<AttachFile> specificationFiles;

    private String code;

    private String address;

    @TableField(typeHandler = JacksonTypeHandler.class)
    private AttachFile installationPicture;
}
