package com.ruoyi.pmp.enums;

/**
 * @author lll
 * @date 2024/12/04
 */
public enum AlertLevelEnum {

    NORMAL(1),
    YELLOW(2),
    ORANGE(3),
    RED(4);


    /**
     * 等级比较时使用
     */
    private final Integer value;

    AlertLevelEnum( Integer value) {

        this.value = value;
    }


    public Integer getValue() {
        return value;
    }
}
