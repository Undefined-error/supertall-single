package com.ruoyi.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.common.core.domain.entity.ApplicationEntity;
import com.ruoyi.pmp.domain.vo.ApplicationHistoryVersionVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface ApplicationMapper extends BaseMapper<ApplicationEntity> {
    @Select("SELECT * FROM project_application where version_status = 1 ORDER BY created_time DESC")
    List<ApplicationEntity> queryList();

    int insertApplication(ApplicationEntity application);

    List<ApplicationHistoryVersionVo> selectHistoryVersionPage(@Param("size") Long size, @Param("parentVersionId") String parentVersionId, @Param("offset") Long offset);

    int selectHistoryVersionCount(String parentVersionId);

    int updateApplication(ApplicationEntity applicationEntity);
}
