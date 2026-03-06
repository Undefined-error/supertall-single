package com.ruoyi.pmp.enums;

import com.ruoyi.pmp.domain.RangeAndProbability;

import java.util.ArrayList;
import java.util.List;

/**
 * @author lll
 * @date 2024/12/03
 */

public enum HydrostaticRangeEnum {

    aisle1(290.0f,390.0f, 490.0f,690.0f,870.0f),

    aisle2( 385.0f, 485.0f, 590.0f,690.0f,842.0f),

    aisle3(461.0f,561.0f,650.0f,753.0f,860.0f),

    aisle4(491.0f, 591.0f,690.f,750.0f,828.0f),

    aisle5(626.0f,726.0f,760.0f,800.0f,839.0f),

    aisle6(549.0f,649.0f,689.0f,700.0f,725.0f),

    aisle7(387.0f,487.0f,525.0f,560.f,588.0f);

    private final float minValue;

    private final float section1;

    private final float section2;

    private final float section3;

    private final float maxValue;

    HydrostaticRangeEnum(float v, float section1, float section2, float section3, float v1) {
        this.minValue = v;
        this.section1 = section1;
        this.section2 = section2;
        this.section3 = section3;
        this.maxValue = v1;
    }

    public float getMaxValue() {
        return maxValue;
    }

    public float getMinValue() {
        return minValue;
    }

    public float getSection2() {
        return section2;
    }

    public float getSection1() {
        return section1;
    }

    public float getSection3() {
        return section3;
    }

    public List<RangeAndProbability> getRangeAndProbabilities() {
        List<RangeAndProbability> rangeAndProbabilities = new ArrayList<RangeAndProbability>();
        RangeAndProbability rangeAndProbability1 = new RangeAndProbability(this.getMinValue(), this.getSection1(), 0.993);
        RangeAndProbability rangeAndProbability2 = new RangeAndProbability(this.getSection1(), this.getSection2(), 0.002);
        RangeAndProbability rangeAndProbability3 = new RangeAndProbability(this.getSection2(), this.getSection3(), 0.0025);
        RangeAndProbability rangeAndProbability4 = new RangeAndProbability(this.getSection3(), this.getMaxValue(), 0.0025);
        rangeAndProbabilities.add(rangeAndProbability1);
        rangeAndProbabilities.add(rangeAndProbability2);
        rangeAndProbabilities.add(rangeAndProbability3);
        rangeAndProbabilities.add(rangeAndProbability4);
        return rangeAndProbabilities;
    }
}
