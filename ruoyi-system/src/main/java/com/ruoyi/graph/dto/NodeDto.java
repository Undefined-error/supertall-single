//package com.ruoyi.graph.dto;
//
//import com.ruoyi.graph.domain.NodeEntity;
//import lombok.Data;
//
//import java.util.Map;
//
//@Data
//public class NodeDto {
//    private String id;
//    private String name;
//    private String type;
//    private String description;
//    private Map<String, String> properties;
//
//    public static NodeDto fromEntity(NodeEntity entity) {
//        NodeDto dto = new NodeDto();
//        dto.setId(entity.getId());
//        dto.setName(entity.getName());
//        dto.setType(entity.getType());
//        dto.setDescription(entity.getDescription());
//        dto.setProperties(entity.getProperties());
//        return dto;
//    }
//}
