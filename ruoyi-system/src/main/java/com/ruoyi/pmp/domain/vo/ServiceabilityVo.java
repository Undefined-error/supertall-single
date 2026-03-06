package com.ruoyi.pmp.domain.vo;

import lombok.Data;

import java.util.List;

/**
 * echarts数据整合
 */

@Data
public class ServiceabilityVo {

    /**
     * 楼层
     */
    private List<Integer> floor;
    /**
     * 修正前x-dir
     */
    private List<Double> agoXdir;
    /**
     * 修正后x-dir
     */
    private List<Double> afterXdir;
    /**
     * x变化率
     */
    private List<Double> xRate;
    /** 1 楼层剪力  2楼层刚度 3 最大楼层位移 4倾覆力矩 5最大层间位移交 */
    private String typeName;

    private List<String> projectName;
    private String projectId;
    /** 1 楼层剪力  2楼层刚度 3 最大楼层位移 4倾覆力矩 5最大层间位移交 */
    private Integer type; //类型


}
