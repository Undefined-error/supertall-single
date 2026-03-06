package com.ruoyi.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.entity.OrganizationEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface OrganizationMapper extends BaseMapper<OrganizationEntity> {

    IPage page(Page page);

    OrganizationEntity findById(Long id);

    List<OrganizationEntity> page();

    IPage<OrganizationEntity> pageByKeyword(Page page,@Param("keyword") String keyword);

    List<String> queryLowerIdAndSelf(@Param("id")Long id);

    IPage<OrganizationEntity> pageLimitOrg(Page page,@Param("keyword") String keyword,@Param("orgIds") List<String> orgIds);

    List<String> queryLowerOrganizationId(@Param("chain") String chain);
}
