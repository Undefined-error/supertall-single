package com.ruoyi.graph.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
*
*@author lll
*@date 2025/05/20
*/
@Data
@TableName("graph_node")
public class GraphNode {

    @TableId
    private String id;

    private String name;

    private String type;

    private String properties;
}
