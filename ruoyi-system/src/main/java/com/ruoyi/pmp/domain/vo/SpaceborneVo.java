package com.ruoyi.pmp.domain.vo;

import com.baomidou.mybatisplus.annotation.TableId;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author lll
 * @date 2025/04/01
 */
@Data
public class SpaceborneVo {


    private String height;


    private String vel;

    private String name;


    private Long id;

    private Long projectId;

    private String projectName;

    private List<String> createTimeList;

    private Map<String,Object> value;


}
