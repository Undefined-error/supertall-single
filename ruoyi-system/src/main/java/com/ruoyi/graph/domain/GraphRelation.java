package com.ruoyi.graph.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * @author lll
 * @date 2025/05/20
 */
@Data
@TableName("graph_relation")
public class GraphRelation {

    private Long id;

    private String source;

    private String target;

    private String type;

    private String properties;
}
