package com.ruoyi.pmp.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.pmp.domain.ProjectModelMedia;

public interface ProjectModelMediaMapper extends BaseMapper<ProjectModelMedia> {

    Long countProjectModelMedia(Long projectId);

}
