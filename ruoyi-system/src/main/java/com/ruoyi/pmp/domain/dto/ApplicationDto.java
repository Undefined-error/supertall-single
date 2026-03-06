package com.ruoyi.pmp.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotBlank;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationDto {
    private String id;

    @NotBlank
    private String name;

    private Integer status;

    private MultipartFile logo;

    private String preApplication; // 前置应用

    private String version;


    private MultipartFile file;

    private MultipartFile course;

    private String description;
}
