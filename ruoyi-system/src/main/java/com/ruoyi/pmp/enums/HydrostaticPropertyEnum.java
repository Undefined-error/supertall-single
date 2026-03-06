package com.ruoyi.pmp.enums;

import lombok.Getter;

/**
 * @author lll
 * @date 2024/12/25
 */
@Getter
public enum HydrostaticPropertyEnum {

    aisle1("sen_jlr1"),

    aisle2( "sen_jlr2"),

    aisle3("sen_jlr3"),

    aisle4("sen_jlr4"),

    aisle5("sen_jlr5"),

    aisle6("sen_jlr6"),

    aisle7("sen_jlr7"),

    aisle8("sen_jlr8"),

    aisle9("sen_jlr9"),

    aisle10("sen_jlr10");

    HydrostaticPropertyEnum(String val) {
        this.value = val;
    }

    String value;
}
