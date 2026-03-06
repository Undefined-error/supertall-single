package com.ruoyi.system.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.common.core.domain.entity.OrganizationDepartmentEntity;
import com.ruoyi.common.core.domain.entity.ProjectDepartmentEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface ProjectDepartmentMapper extends BaseMapper<ProjectDepartmentEntity> {


    int saveBatch(@Param(value = "departmentEntities") List<OrganizationDepartmentEntity> departmentEntities);


}
