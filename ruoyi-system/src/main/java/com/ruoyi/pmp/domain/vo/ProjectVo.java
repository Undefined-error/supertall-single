package com.ruoyi.pmp.domain.vo;

import com.ruoyi.common.core.domain.entity.BasicSysUser;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.pmp.domain.Project;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
public class ProjectVo extends Project {

    private BasicSysUser user;

    private BasicSysUser keeperUser;

    private Long hasModel;

    private List<SysDept> dept;

    private List<DeviceVo> devices;

    private List<String> codes;


}
