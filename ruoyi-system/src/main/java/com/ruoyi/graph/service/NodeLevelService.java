package com.ruoyi.graph.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.graph.domain.NodeLevel;

import java.util.List;
import java.util.Map;

public interface NodeLevelService extends IService<NodeLevel> {
    List<Map<String, String>> selectRelation();
}
