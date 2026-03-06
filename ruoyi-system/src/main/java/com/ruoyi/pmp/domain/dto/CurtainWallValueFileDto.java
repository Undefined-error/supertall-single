package com.ruoyi.pmp.domain.dto;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author lll
 * @date 2025/03/14
 */
@Data
public class CurtainWallValueFileDto {

    private Long id;

    @NotNull(message = "evaluationId 不能为空")
    private Long evaluationId;

    @NotNull(message = "projectId 不能为空")
    private Long projectId;

    @NotNull(message = "文件列表 multipartFileList 不能为空")
    private List<MultipartFile> files;
}
