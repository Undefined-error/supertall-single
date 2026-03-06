//package com.ruoyi.graph.mapper;
//
//import com.ruoyi.graph.domain.EquipmentEntity;
//import org.springframework.data.neo4j.core.schema.Node;
//import org.springframework.data.neo4j.repository.Neo4jRepository;
//import org.springframework.data.neo4j.repository.query.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//
//
//import java.util.List;
//import java.util.Optional;
//
//// 节点仓库
//@Repository
//public interface NodeRepository extends Neo4jRepository<EquipmentEntity, Long> {
//
//    // 查询当前设备（按名称）
//    Optional<EquipmentEntity> findByName(String name);
//
////    @Query("MATCH (n:Equipment {name: $name})--(related) RETURN DISTINCT related")  //无方向限制
//    @Query("MATCH (n:Equipment {name: $name})-[r]->(related) RETURN DISTINCT related")  //有方向限制
//    List<EquipmentEntity> findRelatedNodes(@Param("name") String name);
//
//    // 查询当前设备连接了哪些设备（OUTGOING 关系）
//    @Query("MATCH (n:Equipment {name: $name})-[r]->(related) RETURN DISTINCT related")
//    List<EquipmentEntity> findConnectedDevices(@Param("name") String name);
//}