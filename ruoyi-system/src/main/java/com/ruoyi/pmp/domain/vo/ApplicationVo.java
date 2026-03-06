package com.ruoyi.pmp.domain.vo;

import lombok.Data;

import java.util.HashMap;
import java.util.List;
@Data
public class ApplicationVo {
    private String id;
    private String version;
    private String description;
    private String name;
    private List<HashMap<String, String>> preApplications;
    private String developer = "城安院";
    private Integer status;
    private String logo;
    private String file;
}
