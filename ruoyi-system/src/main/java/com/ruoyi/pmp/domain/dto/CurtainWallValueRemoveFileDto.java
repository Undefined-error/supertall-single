package com.ruoyi.pmp.domain.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author lll
 * @date 2025/03/14
 */
@Data
public class CurtainWallValueRemoveFileDto {

    @NotNull(message = "id 不能为空")
    private Long id;

    @NotNull(message = "文件 key 不能为空")
    private String key;
}
