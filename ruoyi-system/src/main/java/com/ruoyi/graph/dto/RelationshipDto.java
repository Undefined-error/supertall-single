package com.ruoyi.graph.dto;

import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RelationshipDto {
    private String sourceName;
    private String targetName;
    private String type;
    private Map<String, String> properties;
}