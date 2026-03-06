//package com.ruoyi.graph.mapper;
//
//import com.ruoyi.graph.domain.RelationshipEntity;
//import org.neo4j.driver.Value;
//import org.springframework.data.neo4j.repository.Neo4jRepository;
//import org.springframework.data.neo4j.repository.query.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.Arrays;
//import java.util.List;
//import java.util.Map;
//
//@Repository
//public interface RelationshipRepository extends Neo4jRepository<RelationshipEntity, Long> {
//
//    // 查询所有节点
//    @Query("MATCH (s)-[r]->(t) " +
//            "WHERE (s.name = $name OR t.name = $name) " +  // 只查询与指定节点相关的关系
//            "AND s.name IS NOT NULL AND t.name IS NOT NULL " +
//            "RETURN { " +
//            "  source: s.name, " +
//            "  target: t.name, " +
//            "  type: r.type, " +
//            "  properties: properties(r) " +
//            "} as relationship")
//    List<Value> findAllRelationshipsFormatted();  // 直接返回 Neo4j Driver 的 Value 类型
//
//    //创建关系 (createRelationship)
//    @Query("MATCH (s:Equipment {name: $sourceName}), (t:Equipment {name: $targetName}) " +
//            "MERGE (s)-[r:`#{#relType}`]->(t) " +  // SDN 5.x 专用语法  m
//            "SET r += $properties")
//    void createRelationship(
//            @Param("sourceName") String sourceName,
//            @Param("targetName") String targetName,
//            @Param("relType") String relType,  // 必须命名为 relType
//            @Param("properties") Value properties
//    );
//
//    // 查询当前设备的所有 OUTGOING 关系
//    @Query("MATCH (n:Equipment {name: $name})-[r]->(target) " +
//            "RETURN { " +
//            "  source: n.name, " +
//            "  target: target.name, " +
//            "  type: type(r), " +
//            "  properties: properties(r) " +
//            "} as relationship")
//    List<Value> findOutgoingRelationships(@Param("name") String name);
//
//    // 查询所有关系（全图）
//    @Query("MATCH (s)-[r]->(t) " +
//            "WHERE s.name IS NOT NULL AND t.name IS NOT NULL " +
//            "RETURN { " +
//            "  source: s.name, " +
//            "  target: t.name, " +
//            "  type: type(r), " +
//            "  properties: properties(r) " +
//            "} as relationship")
//    List<Value> findAllRelationships();
//}