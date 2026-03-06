package com.ruoyi.pmp.enums;

import com.ruoyi.pmp.domain.RangeAndProbability;

import java.util.ArrayList;
import java.util.List;

/**
 * @author lll
 * @date 2024/12/05
 */
public enum StressometerEnum {

    pass1(0.0f,-92.0f,-200.0f,-700.0f,-800.0f),
    pass2(0.0f,-92.0f,-200.0f,-700.0f,-800.0f),
    pass3(0.0f,-92.0f,-200.0f,-700.0f,-800.0f),
    zx_sz1(0.0f,-92.0f,-200.0f,-700.0f,-800.0f),
    zx_sz2(0.0f,-92.0f,-200.0f,-700.0f,-800.0f),
    zx_sz3(0.0f,-92.0f,-200.0f,-700.0f,-800.0f),
    zx_sz4(0.0f,-92.0f,-200.0f,-700.0f,-800.0f);
    private final float minValue;

    private final float section1;

    private final float section2;

    private final float section3;

    private final float maxValue;

    StressometerEnum(float minValue, float section1, float section2, float section3, float maxValue) {
        this.minValue = minValue;
        this.section1 = section1;
        this.section2 = section2;
        this.section3 = section3;
        this.maxValue = maxValue;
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
    public List<RangeAndProbability> getRangeAndProbabilities() {
        List<RangeAndProbability> rangeAndProbabilities = new ArrayList<RangeAndProbability>();
        RangeAndProbability rangeAndProbability1 = new RangeAndProbability(this.getMinValue(), this.getSection1(), 0.997);
        RangeAndProbability rangeAndProbability2 = new RangeAndProbability(this.getSection1(), this.getSection2(), 0.002);
        RangeAndProbability rangeAndProbability3 = new RangeAndProbability(this.getSection2(), this.getSection3(), 0.0005);
        RangeAndProbability rangeAndProbability4 = new RangeAndProbability(this.getSection3(), this.getMaxValue(), 0.0005);
        rangeAndProbabilities.add(rangeAndProbability1);
        rangeAndProbabilities.add(rangeAndProbability2);
        rangeAndProbabilities.add(rangeAndProbability3);
        rangeAndProbabilities.add(rangeAndProbability4);
        return rangeAndProbabilities;
    }
}
