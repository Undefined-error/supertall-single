package com.ruoyi.pmp.domain.dto;

import com.ruoyi.pmp.domain.Project;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;


@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjectDto extends Project {

    private MultipartFile[] modelFile;  //模型

    private MultipartFile coverFile;


    private String query;

    private Long pageSize;

    private Long pageCurrent;

    private Long offset;

    private Long[] deptIds;

    private Long[] devices;

    private Integer category;

}
