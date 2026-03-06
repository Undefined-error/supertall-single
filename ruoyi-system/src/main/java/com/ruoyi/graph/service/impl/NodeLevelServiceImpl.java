package com.ruoyi.graph.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.graph.domain.NodeLevel;
import com.ruoyi.graph.mapper.NodeLevelMapper;
import com.ruoyi.graph.service.NodeLevelService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@Service
public class NodeLevelServiceImpl extends ServiceImpl<NodeLevelMapper, NodeLevel> implements NodeLevelService {
    @Resource
    NodeLevelMapper nodeLevelMapper;
    @Override
    public List<Map<String, String>> selectRelation() {

        return nodeLevelMapper.selectRelation();
    }
}
