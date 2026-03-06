package com.ruoyi.pmp.enums;

import com.ruoyi.pmp.domain.RangeAndProbability;

import java.util.ArrayList;
import java.util.List;

/**
 * @author lll
 * @date 2024/12/03
 */

public enum InclinatorRangeEnum {

    X(0.0f,0.12f,0.16f,0.2f,0.25f),
    Y(0.0f,0.12f,0.16f,0.2f,0.25f),
    Z(85.7f, 86.7f,87.7f,88.7f ,89.1f),
    matching(0.86f, 1.8f,2.8f,3.8f,4.37f),
    temperature(25.0f, 27.0f,29.0f,31.0f,33.0f);

    private final float minValue;

    private final float section1;

    private final float section2;

    private final float section3;

    private final float maxValue;

    InclinatorRangeEnum(float v, float v1, float v2, float v3, float v4) {
        this.minValue = v;
        this.section1 = v1;
        this.section2 = v2;
        this.section3 = v3;
        this.maxValue = v4;

    }




    public float getMaxValue() {
        return maxValue;
    }

    public float getMinValue() {
        return minValue;
    }

    public float getSection1() {
        return section1;
    }

    public float getSection2() {
        return section2;
    }

    public float getSection3() {
        return section3;
    }

    /**
     * 生成范围内概率小数
     * @return
     */
    public  List<RangeAndProbability>  getRangeAndProbabilities() {
        List<RangeAndProbability> rangeAndProbabilities = new ArrayList<RangeAndProbability>();
        RangeAndProbability rangeAndProbability1 = new RangeAndProbability(this.getMinValue(), this.getSection1(), 0.99);
        RangeAndProbability rangeAndProbability2 = new RangeAndProbability(this.getSection1(), this.getSection2(), 0.05);
        RangeAndProbability rangeAndProbability3 = new RangeAndProbability(this.getSection2(), this.getSection3(), 0.025);
        RangeAndProbability rangeAndProbability4 = new RangeAndProbability(this.getSection3(), this.getMaxValue(), 0.025);
        rangeAndProbabilities.add(rangeAndProbability1);
        rangeAndProbabilities.add(rangeAndProbability2);
        rangeAndProbabilities.add(rangeAndProbability3);
        rangeAndProbabilities.add(rangeAndProbability4);
        return rangeAndProbabilities;
    }
}
