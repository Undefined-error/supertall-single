//package com.ruoyi.graph.domain;
//
//
//import lombok.Data;
//import org.springframework.data.annotation.Id;
//import org.springframework.data.neo4j.core.schema.CompositeProperty;
//import org.springframework.data.neo4j.core.schema.GeneratedValue;
//import org.springframework.data.neo4j.core.schema.Node;
//
//
//import org.springframework.data.neo4j.core.schema.Property;
//
//import java.util.*;
//
//@Node("Equipment")
//@Data
//public class EquipmentEntity {
//
//    @Id
//    @GeneratedValue
//    private Long id;
//
//    @Property("name")
//    private String name;
//
//    @Property("type")
//    private String type;
//
//    @Property("description")
//    private String description;
//
//    @CompositeProperty
//    private Map<String, String> properties = new HashMap<>();  // 确保有这个字段
//
//    // 添加关系集合
////    @Relationship(type = "REL_TYPE", direction = Relationship.Direction.OUTGOING)
////    private Set<RelationshipEntity> relationships = new HashSet<>();
//}