package com.ruoyi.pmp.domain.vo;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Data;

/**
 * @author lll
 * @date 2025/03/20
 */
@Data
public class CurtainWallWebVo {

    private String name;

    private String evaluate;

    private String fileKeys;

    private String numberOfSamples;

    private String failSamples;

    private String trueRate;

    private String weight;

    @JsonSerialize(using = ToStringSerializer.class)
    private Long projectId;
}
