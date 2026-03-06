package com.ruoyi.pmp.enums;

import lombok.Getter;

/**
 * @author lll
 * @date 2024/12/25
 */
@Getter
public enum StressometerPropertyEnum {
    zx_zz1("zx_zz1"),
    zx_zz2("zx_zz2"),
    zx_zz3("zx_zz3"),
    zx_zz4("zx_zz4"),
    zx_sz1("zx_sz1"),
    zx_sz2("zx_sz2"),
    zx_sz3("zx_sz3"),
    zx_sz4("zx_sz4");

    StressometerPropertyEnum(String val) {
        this.value = val;
    }

    String value;
}
