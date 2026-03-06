package com.ruoyi.pmp.domain;

import lombok.Data;

import java.util.Date;
import java.io.Serializable;

/**
 * 组织(PmpRelationDept)实体类
 *
 * @author makejava
 * @since 2024-11-25 14:37:18
 */
@Data
public class PmpRelationDept implements Serializable {

    private static final long serialVersionUID = -27237422742458444L;

    private Long id;

    private Long createId;

    private Long projectId;

    private Date createTime;

    private Long deptId;

}

