//package com.ruoyi.graph.service.impl;
//
//import java.util.Map;
//import cn.hutool.core.io.BOMInputStream;
//import com.ruoyi.common.utils.StringUtils;
//import com.ruoyi.graph.domain.EquipmentEntity;
//import com.ruoyi.graph.mapper.NodeRepository;
//import com.ruoyi.graph.mapper.RelationshipRepository;
//import com.ruoyi.graph.service.IServiceGraphService;
//import com.ruoyi.graph.vo.ImportResultVo;
//import lombok.Data;
//import org.apache.commons.csv.CSVFormat;
//import org.apache.commons.csv.CSVParser;
//import org.apache.commons.csv.CSVRecord;
//import org.neo4j.driver.Session;
//import org.neo4j.driver.Values;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.neo4j.core.Neo4jTemplate;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Propagation;
//import org.springframework.transaction.annotation.Transactional;
//import org.springframework.web.multipart.MultipartFile;
//import org.neo4j.driver.Driver;       // Neo4j 驱动接口
//import org.neo4j.driver.Session;     // 数据库会话
//import org.neo4j.driver.Transaction; // 事务（可选）
//
//
//import java.io.IOException;
//import java.io.InputStreamReader;
//import java.io.Reader;
//import java.util.*;
//import java.util.regex.Matcher;
//import java.util.regex.Pattern;
//import java.util.stream.Collectors;
//
//
//@Service
//public class ServiceGraphService implements IServiceGraphService {
//
//    @Autowired
//    private NodeRepository nodeRepository;
//
//    @Autowired
//    private RelationshipRepository relationshipRepository;
//
//    @Autowired
//    private Neo4jTemplate neo4jTemplate;
//
//    @Autowired
//    private Driver neo4jDriver;
//
//    // 用于解析属性键值对
//    private static final Pattern NODE_PATTERN =
//            Pattern.compile("^\\(:(?<labels>[^\\{]+)(?:\\s*\\{(?<properties>[^\\}]*)\\})?\\)$");
//    //用于解析关系字符串，格式如 [:TYPE]
//    private static final Pattern REL_PATTERN =
//            Pattern.compile("^\\[:(?<type>[^\\]]+)\\]$");
//    //用于解析节点字符串，格式如 (:Label{name:"value"})
//    private static final Pattern PROP_PATTERN =
//            Pattern.compile("(?<key>[^:\\s,]+)\\s*:\\s*(?<value>[^,]+)");
//
//    /**
//     * 解析 csv 文件
//     * @param file
//     * @return
//     */
//    @Transactional(propagation = Propagation.REQUIRED) // 确保方法在事务中运行
//    @Override
//    public ImportResultVo importCsv(MultipartFile file) {
//        try {
//            // 1. 验证文件类型是否为CSV
//            if (!Objects.equals(file.getContentType(), "text/csv") &&
//                    !Objects.equals(file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf(".")), ".csv")) {
//                return ImportResultVo.failure("仅支持CSV文件");
//            }
//
//            // 2. 配置CSV解析格式
//            CSVFormat format = CSVFormat.DEFAULT
//                    .withDelimiter(',')  // 改为逗号分隔符
//                    .withFirstRecordAsHeader()
//                    .withIgnoreEmptyLines()
//                    .withTrim()
//                    .withQuote('"')
//                    .withEscape('\\')
//                    .withIgnoreSurroundingSpaces(true)
//                    .withRecordSeparator("\n")
//                    .withNullString("")
//                    .withAllowMissingColumnNames(false)
//                    // 新增容错配置
//                    .withAllowDuplicateHeaderNames()
//                    .withIgnoreHeaderCase();
//            //3. 使用BOMInputStream处理字节顺序标记
//            try (BOMInputStream bomInputStream = new BOMInputStream(file.getInputStream());
//                 // 使用GBK编码读取文件
//                 Reader reader = new InputStreamReader(bomInputStream, "GBK");
//                 CSVParser csvParser = new CSVParser(reader, format)) {
//
//                int totalCount = 0;
//                int successCount = 0;
//                List<String> errorMessages = new ArrayList<>();
//
//                // 4. 逐行处理CSV记录
//                for (CSVRecord record : csvParser) {
//                    totalCount++;
//                    try {
//                        // 验证记录完整性
//                        if (record.size() < 3) {
//                            throw new IllegalArgumentException("记录缺少必要字段(需要3列)");
//                        }
//
//                        processRecord(record);
//                        //统计处理结果并返回
//                        successCount++;
//
//                    } catch (Exception e) {
//                        String errorMsg = String.format("行%d: %s - 错误: %s",
//                                record.getRecordNumber(),
//                                StringUtils.abbreviate(String.join("|", record), 100),
//                                e.getMessage());
//                        errorMessages.add(errorMsg);
////                        log.error("CSV导入错误 - {}", errorMsg);
//                    }
//                }
//
//                // 4. 返回处理结果
//                if (errorMessages.isEmpty()) {
//                    return ImportResultVo.success(totalCount);
//                } else {
//                    return ImportResultVo.withErrors(totalCount, successCount, errorMessages);
//                }
//            }
//        } catch (IOException e) {
//            String errorDetail = e.getMessage();
//            if (e.getCause() != null) {
//                errorDetail += " - " + e.getCause().getMessage();
//            }
////            log.error("CSV文件解析失败: {}", errorDetail, e);
//            return ImportResultVo.failure("CSV文件格式错误: " + errorDetail);
//        } catch (Exception e) {
////            log.error("导入系统错误", e);
//            return ImportResultVo.failure("系统错误: " + e.getMessage());
//        }
//    }
//
//    /**
//     *  处理一行行的csv内容
//     * @param record
//     */
//    private void processRecord(CSVRecord record) {
//        try {
////           打印原始记录内容用于调试
////           System.out.println("Processing record: " + String.join("|", record));
//            //处理单行CSV记录
//            //每行应包含3列：源节点、关系、目标节点
//            String sourceNodeStr = record.get(0); //源节点
//            String relStr = record.get(1);       // 关系
//            String targetNodeStr =record.get(2); // 尾节点
//
//            //调用解析方法将字符串转换为节点和关系对象
//            ParsedNode sourceNode = parseNode(sourceNodeStr);
//            ParsedNode targetNode = parseNode(targetNodeStr);
//            ParsedRelationship rel = parseRelationship(relStr);
//
//            //调用保存方法存储到数据库
//            saveNodesAndRelationship(sourceNode, targetNode, rel);
//        } catch (Exception e) {
//            throw new RuntimeException("Error processing record: " + record.getRecordNumber() +
//                    " Content: " + String.join("|", record), e);
//        }
//    }
//
//    /**
//     * 解析节点
//     * @param input
//     * @return
//     */
//    private ParsedNode parseNode(String input) {
//        //使用正则表达式解析节点字符串
//        Matcher matcher = NODE_PATTERN.matcher(input.trim());
//        if (!matcher.matches()) {
//            throw new IllegalArgumentException("Invalid node format: " + input);
//        }
//
//        //提取标签(labels)和属性(properties)
//        ParsedNode node = new ParsedNode();
//        node.labels = Arrays.stream(matcher.group("labels").split(":"))
//                .map(String::trim)
//                .filter(label -> !label.isEmpty())
//                .collect(Collectors.toList());
//        String propsStr = matcher.group("properties");
//        if (propsStr != null) {
//            Matcher propMatcher = PROP_PATTERN.matcher(propsStr);
//            while (propMatcher.find()) {
//                node.properties.put(
//                        propMatcher.group("key").trim(),
//                        propMatcher.group("value").trim()
//                );
//            }
//        }
//        //返回ParsedNode对象
//        return node;
//    }
//
//    /**
//     * 解析关系
//     * @param input
//     * @return
//     */
//    private ParsedRelationship parseRelationship(String input) {
//        //使用正则表达式解析关系字符串
//        Matcher matcher = REL_PATTERN.matcher(input.trim());
//        if (!matcher.matches()) {
//            throw new IllegalArgumentException("Invalid relationship format: " + input);
//        }
//        //提取关系类型(type)
//        ParsedRelationship rel = new ParsedRelationship();
//        rel.type = matcher.group("type").trim();
//
//        //返回ParsedRelationship对象
//        return rel;
//    }
//
//    /**
//     *  保存源节点和目标节点的关系
//     * @param source
//     * @param target
//     * @param rel
//     */
//    private void saveNodesAndRelationship(ParsedNode source, ParsedNode target, ParsedRelationship rel) {
//
//        // 保存或更新源节点和目标节点
//        EquipmentEntity sourceEntity = createOrUpdateNode(source);
//        EquipmentEntity targetEntity = createOrUpdateNode(target);
//
//        // 确保关系类型不为null
//        String relType =  rel.type != null ? rel.type : "RELATED_TO"; // 默认类型
//
//        // 合并属性（如果需要）
//        Map<String, Object> properties = new HashMap<>();
//        if (target.properties != null) {
//            properties.putAll(target.properties);
//        }
//        // 也可以将type存入属性
//        properties.put("type", relType);
//
//        relationshipRepository.createRelationship(
//                sourceEntity.getName(),
//                targetEntity.getName(),
//                relType,
//                Values.value(properties)
//        );
//    }
//    /**
//     * 该方法的主要功能是根据输入的ParsedNode对象，创建或更新一个NodeEntity对象：
//     * 如果parsed.properties中的name对应的NodeEntity已存在，则更新该对象的属性。
//     * 如果不存在，则创建一个新的NodeEntity对象并设置属性。
//     * 最后保存到数据库并返回。
//     * @param parsed
//     * @return
//     */
//    private EquipmentEntity createOrUpdateNode(ParsedNode parsed) {
//        //检查输入参数有效性
//        if (parsed == null || parsed.properties == null || parsed.labels == null || parsed.labels.isEmpty()) {
//            throw new IllegalArgumentException("ParsedNode or its properties/labels cannot be null");
//        }
//
//        //确保节点有name属性
//        String name = parsed.properties.get("name");
//        if (name == null) {
//            throw new IllegalArgumentException("Node must have a name property");
//        }
//
//        //根据name查询现有节点或创建新节点
//        EquipmentEntity entity = nodeRepository.findByName(name)
//                .orElse(new EquipmentEntity());
//
//        //设置节点属性(名称、描述、类型等)
//        entity.setName(name);
//        entity.setDescription(parsed.properties.getOrDefault("desc", ""));
//        entity.setType(parsed.labels.get(0));
//
//        Map<String, String> props = parsed.properties.entrySet().stream()
//                .filter(entry -> !"name".equals(entry.getKey()) && !"desc".equals(entry.getKey()))
//                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
//        entity.setProperties(props);
//
//        //保存节点并返回
//        return nodeRepository.save(entity);
//    }
//
//    /**
//     * 辅助类
//     * 用于临时存储解析后的节点和关系数据
//     */
//    @Data
//    private static class ParsedNode {
//        private List<String> labels = new ArrayList<>();
//        private Map<String, String> properties = new HashMap<>();
//    }
//
//    /**
//     * 辅助类
//     * 用于临时存储解析后的节点和关系数据
//     */
//    @Data
//    private static class ParsedRelationship {
//        private String type;
//        private Map<String, String> properties = new HashMap<>();  // 添加属性字段
//    }
//
//}
