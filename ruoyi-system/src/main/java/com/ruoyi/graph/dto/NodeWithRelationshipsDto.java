//package com.ruoyi.graph.dto;
//
//import com.ruoyi.graph.domain.NodeEntity;
//import lombok.Data;
//
//import java.util.Set;
//import java.util.stream.Collectors;
//
//@Data
//public class NodeWithRelationshipsDto {
//    private NodeDto node;
//    private Set<RelationshipDto> relationships;
//
//    public static NodeWithRelationshipsDto fromEntity(NodeEntity entity) {
//        NodeWithRelationshipsDto dto = new NodeWithRelationshipsDto();
//        dto.setNode(NodeDto.fromEntity(entity));
//        dto.setRelationships(entity.getRelationships().stream()
//                .map(RelationshipDto::fromEntity)
//                .collect(Collectors.toSet()));
//        return dto;
//    }
//}
