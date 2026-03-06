//package com.ruoyi.graph.domain;
//
//
//
//import lombok.Data;
//import org.springframework.data.annotation.Id;
//import org.springframework.data.neo4j.core.schema.GeneratedValue;
//import org.springframework.data.neo4j.core.schema.Property;
//import org.springframework.data.neo4j.core.schema.RelationshipProperties;
//import org.springframework.data.neo4j.core.schema.TargetNode;
//
//
//@RelationshipProperties
//@Data
//public class RelationshipEntity {
//    @Id
//    @GeneratedValue
//    private Long id;
//
//    @TargetNode
//    private EquipmentEntity target;
//
//    @Property("type")
//    private String type;
//
//}