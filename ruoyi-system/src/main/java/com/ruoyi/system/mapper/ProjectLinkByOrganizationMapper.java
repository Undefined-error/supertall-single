package com.ruoyi.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.common.core.domain.entity.ProjectLinkByOrganizationEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface ProjectLinkByOrganizationMapper extends BaseMapper<ProjectLinkByOrganizationEntity> {

    int saveBatch(@Param("projectLinkByOrganizationEntities") List<ProjectLinkByOrganizationEntity> projectLinkByOrganizationEntities);

    int remove(@Param("oId") Long oId, @Param("pId") Long pId);


    List<String> queryProjectIdsByOrganizationIds(@Param("organizationIds") List<String> organizationIds);
}
