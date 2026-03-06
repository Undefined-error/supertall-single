package com.ruoyi.pmp.domain;

import lombok.Data;

/**
 * @author lll
 * @date 2024/12/03
 */
@Data
public class RangeAndProbability {

    double min;
    double max;
    double probability;

    public RangeAndProbability(double min, double max, double probability) {
        this.min = min;
        this.max = max;
        this.probability = probability;
    }
}
