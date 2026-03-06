package com.ruoyi.pmp.enums;

/**
 * @author lll
 * @date 2024/12/25
 */
public enum HydrostaticTotalEnum {

    aisle1(0.0f,120.0f, 160.0f,200.0f,10000.0f),

    aisle2( 0.0f,120.0f, 160.0f,200.0f,10000.0f),

    aisle3(0.0f,120.0f, 160.0f,200.0f,10000.0f),

    aisle4(0.0f,120.0f, 160.0f,200.0f,10000.0f),

    aisle5(0.0f,120.0f, 160.0f,200.0f,10000.0f),

    aisle6(0.0f,120.0f, 160.0f,200.0f,10000.0f),

    aisle7(0.0f,120.0f, 160.0f,200.0f,10000.0f),

    aisle8(0.0f,120.0f, 160.0f,200.0f,10000.0f),

    aisle9(0.0f,120.0f, 160.0f,200.0f,10000.0f),

    aisle10(0.0f,120.0f, 160.0f,200.0f,10000.0f);

    private final float minValue;

    private final float section1;

    private final float section2;

    private final float section3;

    private final float maxValue;

    HydrostaticTotalEnum(float v, float section1, float section2, float section3, float v1) {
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


}
