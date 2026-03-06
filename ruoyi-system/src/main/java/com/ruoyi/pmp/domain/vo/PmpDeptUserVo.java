package com.ruoyi.pmp.domain.vo;

import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysUser;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.List;

/**
 * 组织(PmpRelationDept)实体类
 *
 * @author makejava
 * @since 2024-11-25 14:37:18
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PmpDeptUserVo extends SysDept implements Serializable {

    List<SysUser> depUsers;

}

