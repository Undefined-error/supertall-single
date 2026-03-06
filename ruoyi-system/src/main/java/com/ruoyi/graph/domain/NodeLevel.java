package com.ruoyi.graph.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("node_level")
public class NodeLevel {

    private Long id;

    private String name;


    private Integer level;

    @TableField("parent_id")
    private Long parentId;

}
