package com.ruoyi.graph.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.graph.domain.NodeLevel;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;


public interface NodeLevelMapper extends BaseMapper<NodeLevel> {

    @Select("SELECT * from node_level_relation;")
    List<Map<String, String>> selectRelation();
}
