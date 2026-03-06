//package com.ruoyi.web.controller.knowledgegraph;
//
//import com.ruoyi.graph.domain.EquipmentEntity;
//import com.ruoyi.graph.mapper.NodeRepository;
//import com.ruoyi.graph.mapper.RelationshipRepository;
//import com.ruoyi.graph.service.IServiceGraphService;
//import com.ruoyi.graph.vo.ImportResultVo;
//import org.neo4j.driver.Value;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.neo4j.core.schema.Node;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.util.*;
//import java.util.stream.Collectors;
//
//@RestController
//@RequestMapping("/graph")
//public class GraphController {
//
//    @Autowired
//    private IServiceGraphService serviceGraphService;
//
//    @Autowired
//    private NodeRepository nodeRepository;
//
//    @Autowired
//    private RelationshipRepository relationshipRepository; // 添加关系仓库注入
//
//    /**
//     * 解析 csv 文件
//     * @param file
//     * @return
//     */
//    @PostMapping("/import")
//    public ResponseEntity<ImportResultVo> importCsv(@RequestParam("file") MultipartFile file) {
//        try {
//            ImportResultVo result = serviceGraphService.importCsv(file);
//            return ResponseEntity.ok(result);
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body(new ImportResultVo(false, 0, 0, 1,
//                            Collections.singletonList(e.getMessage()),
//                            "导入失败: " + e.getMessage()));
//        }
//    }
//
//    /**
//    /**
//     * 查询所有
//     * @return
//     */
//    @GetMapping("/data")
//    public ResponseEntity<Map<String, Object>> getGraphData() {
//        Map<String, Object> response = new LinkedHashMap<>();
//        try {
//            // 1. 查询所有节点
//            List<EquipmentEntity> allNodes = nodeRepository.findAll();
//
//            // 2. 构建节点列表
//            List<Map<String, Object>> nodeList = allNodes.stream()
//                    .map(this::convertNodeToMap)
//                    .collect(Collectors.toList());
//
//            // 3. 查询所有关系
//            List<Map<String, Object>> linkList = relationshipRepository
//                    .findAllRelationships()
//                    .stream()
//                    .map(this::convertRelationshipToMap)
//                    .collect(Collectors.toList());
//
//            response.put("nodes", nodeList);
//            response.put("links", linkList);
//
//            return ResponseEntity.ok(response);
//        } catch (Exception e) {
//            response.put("error", e.getMessage());
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
//        }
//    }
//    // 关系数据转换方法
//    private Map<String, Object> convertRelationshipValueToMap(Value value) {
//        Map<String, Object> link = new LinkedHashMap<>();
//        link.put("source", value.get("source").asString());
//        link.put("target", value.get("target").asString());
//        link.put("type", value.get("type").asString());
//        link.put("properties", value.get("properties").asMap());
//        return link;
//    }
//    // 将每个节点转换为Map
//    private Map<String, Object> convertNodeToMap(EquipmentEntity node) {
//        Map<String, Object> nodeMap = new LinkedHashMap<>();
//        nodeMap.put("id", node.getName());
//        nodeMap.put("name", node.getName());
//        nodeMap.put("type", node.getType());
//        nodeMap.put("desc", Optional.ofNullable(node.getDescription()).orElse(""));
//        nodeMap.put("properties", Optional.ofNullable(node.getProperties()).orElseGet(HashMap::new));
//        return nodeMap;
//    }
//
//    // 转换 Relationship Value 为 Map
//    private Map<String, Object> convertRelationshipToMap(Value value) {
//        return value.asMap(); // 直接返回 Neo4j 的 Map 结构
//    }
//}