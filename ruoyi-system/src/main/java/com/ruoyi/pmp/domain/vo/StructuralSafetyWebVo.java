package com.ruoyi.pmp.domain.vo;

import com.ruoyi.pmp.domain.StructuralSafety;
import lombok.Data;

import java.util.List;

/**
 * @author lll
 * @date 2025/03/22
 */
@Data
public class StructuralSafetyWebVo {

    private Long projectId;

    private String projectName;

    private List<StructuralSafety> structuralSafetyList;
}
