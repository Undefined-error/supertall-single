package com.ruoyi.pmp.domain.vo;

import lombok.Data;

import java.util.List;

/**
 * @author lll
 * @date 2025/03/20
 */
@Data
public class CurtainWallVo {


    private String projectName;

    private CurtainWallWebVo allEvaluate;

    private List<CurtainWallWebVo> towEvaluate;
}
