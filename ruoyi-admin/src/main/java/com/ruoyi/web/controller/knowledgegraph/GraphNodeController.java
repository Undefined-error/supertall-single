package com.ruoyi.web.controller.knowledgegraph;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.StringUtils;

import com.ruoyi.graph.domain.GraphNode;
import com.ruoyi.graph.domain.GraphRelation;
import com.ruoyi.graph.service.GraphNodeService;
import com.ruoyi.graph.service.GraphRelationService;
import org.springframework.web.bind.annotation.*;


import javax.annotation.Resource;
import java.io.*;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


/**
 * @author lll
 * @date 2025/05/20
 */
@RestController
@RequestMapping("/node")
public class GraphNodeController {


    @Resource
    private GraphNodeService graphNodeService;

    @Resource
    private GraphRelationService graphRelationService;

    /**
     * 目标节点查询
     * @param id
     * @return
     */
    @GetMapping("/like/{id}")
    @Anonymous
    public AjaxResult getLike(@PathVariable String id) {
        return AjaxResult.success(graphNodeService.list(new LambdaQueryWrapper<GraphNode>()
                .like(GraphNode::getId, id)));
    }

    /**
     * 根据目标节点查询下面的关系
     * @param source
     * @return
     */
    @GetMapping({"/relations", "/relations/{source}"})
    @Anonymous
    public Map<String, Object> getBySource(@PathVariable(required = false) String source) {

        // 1.根据源节点查询 连接的所有关系
        // 1.根据源节点查询连接的所有关系，如果source为空则查询全部
        List<GraphRelation> graphRelationList;
        List<Map<String, Object>> processedNodes;
        List<Map<String, Object>> processedLinks;
        Map<String, Object> result = new HashMap<>();
        if (StringUtils.isBlank(source)) {
            graphRelationList = graphRelationService.list();
            List<GraphNode> graphNodes = graphNodeService.list();
            processedNodes = convertGraphNodeListToMap(graphNodes);
            processedLinks = convertGraphRelationListToMap(graphRelationList);
            result.put("nodes", processedNodes);
            result.put("links", processedLinks);
            return result;

        } else {
            graphRelationList = graphRelationService.list(
                    new LambdaQueryWrapper<GraphRelation>().eq(GraphRelation::getSource, source)
            );
        }

        //2.把目标节点收集起来
        List<String> nodeIds = graphRelationList.stream()
                .map(GraphRelation::getTarget)
                .collect(Collectors.toList());
        nodeIds.add(source);

        //3.根据目标节点查询 节点的所有数据
        List<GraphNode> graphNodes = graphNodeService.listByIds(nodeIds);

        //4.处理 Nodes：将 properties 字符串转为 JSON 对象
        processedNodes = convertGraphNodeListToMap(graphNodes);
        processedLinks = convertGraphRelationListToMap(graphRelationList);

        //6.返回结果
        result.put("nodes", processedNodes);
        result.put("links", processedLinks);
        return result;
    }

    public List<Map<String, Object>> convertGraphNodeListToMap(List<GraphNode> graphNodes) {
        return graphNodes.stream().map(node -> {
            Map<String, Object> nodeMap = new HashMap<>();
            nodeMap.put("id", node.getId());
            nodeMap.put("name", node.getName());
            nodeMap.put("type", node.getType());
            try {
                // 使用 FastJSON2 解析 JSON 字符串
                nodeMap.put("properties", JSONObject.parseObject(node.getProperties()));
            } catch (Exception e) {
                // 解析失败时返回空对象
                nodeMap.put("properties", new JSONObject());
            }
            return nodeMap;
        }).collect(Collectors.toList());
    }

    public List<Map<String,Object>> convertGraphRelationListToMap(List<GraphRelation> graphRelations) {
        return  graphRelations.stream().map(link -> {
            Map<String, Object> linkMap = new HashMap<>();
            linkMap.put("source", link.getSource());
            linkMap.put("target", link.getTarget());
            try {
                // 使用 FastJSON2 解析 JSON 字符串
                linkMap.put("properties", JSONObject.parseObject(link.getProperties()));
            } catch (Exception e) {
                // 解析失败时返回空对象
                linkMap.put("properties", new JSONObject());
            }
            return linkMap;
        }).collect(Collectors.toList());
    }
}
