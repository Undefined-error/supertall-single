package com.ruoyi.pmp.enums;


import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @author lll
 * @date 2025/04/14
 */
public enum EnvironmentEnum {

    sr,
    o2,
    o3,
    no2,
    wd,
    ws,
    tp,
    hd,
    wv,
    ar,
    ur,
    ll,
    ap;

    public static boolean containsEnvironmentKey(Map<String, Object> data) {
        // 获取枚举类所有常量名称的集合
        Set<String> enumNames = Arrays.stream(EnvironmentEnum.values())
                .map(Enum::name)
                .collect(Collectors.toSet());

        // 检查Map的键是否包含任一枚举名称
        return data.keySet().stream().anyMatch(enumNames::contains);
    }
}
