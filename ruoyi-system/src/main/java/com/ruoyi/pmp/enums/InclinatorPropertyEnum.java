package com.ruoyi.pmp.enums;

import lombok.Getter;

/**
 * @author lll
 * @date 2024/12/25
 */
@Getter
public enum InclinatorPropertyEnum {

    X("qjy_szx"),
    Y("qjy_szy"),
    Z("qjy_sznh");

    InclinatorPropertyEnum(String val) {
        this.value = val;
    }

    String value;
}
