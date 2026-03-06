package com.ruoyi.pmp.domain.vo;

import lombok.Data;

import java.util.Date;

@Data
public class ApplicationHistoryVersionVo {
    private String id;
    private String version;
    private Date createdTime;
    private String generated;
    private String generatedName;

}
