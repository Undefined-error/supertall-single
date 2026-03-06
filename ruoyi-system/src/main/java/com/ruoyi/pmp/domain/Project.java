package com.ruoyi.pmp.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.ruoyi.system.domain.AttachFile;
import lombok.Data;
import org.apache.ibatis.type.JdbcType;
import java.util.Date;

@Data
@TableName("project")
public class Project {

    @TableId
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;

    private String name;  //项目名称

//    private String model;  //项目图片

//    private String parentName;

    private String description;  //项目描述


    @TableField(typeHandler = JacksonTypeHandler.class, jdbcType = JdbcType.VARCHAR, javaType = true)
    private AttachFile cover;

    private Integer status;

    //  看守人 监护人 管理人
    private Long keeper;

//    行政区域
    private String district;

    private Date createTime;

    private Date updateTime;

    @JsonSerialize(using = ToStringSerializer.class)
    private Long userId;


    private java.util.Date deleteTime;


}
