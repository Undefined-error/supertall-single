package com.ruoyi.graph.vo;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Collections;
import java.util.List;

@Data
@AllArgsConstructor
public class ImportResultVo {
    private boolean success;
    private int totalCount;
    private int successCount;
    private int failureCount;
    private List<String> errorMessages;
    private String message;

    public static ImportResultVo success(int totalCount) {
        return new ImportResultVo(true, totalCount, totalCount, 0,
                Collections.emptyList(), "导入成功");
    }

    public static ImportResultVo withErrors(int totalCount, int successCount,
                                          List<String> errorMessages) {
        return new ImportResultVo(
                successCount > 0,
                totalCount,
                successCount,
                totalCount - successCount,
                errorMessages,
                String.format("导入完成(成功%d/失败%d/总计%d)",
                        successCount, totalCount - successCount, totalCount)
        );
    }

    public static ImportResultVo failure(String errorMessage) {
        return new ImportResultVo(
                false,
                0,
                0,
                1,
                Collections.singletonList(errorMessage),
                errorMessage
        );
    }
}