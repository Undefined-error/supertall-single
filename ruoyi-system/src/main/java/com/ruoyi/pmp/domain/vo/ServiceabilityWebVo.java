package com.ruoyi.pmp.domain.vo;

import com.ruoyi.pmp.domain.Serviceability;
import lombok.Data;

import java.util.List;

/**
 * @author lll
 * @date 2025/03/22
 */
@Data
public class ServiceabilityWebVo {

    private Long projectId;

    private String projectName;

    private List<Serviceability> serviceabilityList;
}
