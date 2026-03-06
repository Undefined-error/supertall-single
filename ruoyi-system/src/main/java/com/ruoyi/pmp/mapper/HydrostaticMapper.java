package com.ruoyi.pmp.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.pmp.domain.Hydrostatic;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface HydrostaticMapper extends BaseMapper<Hydrostatic> {

    void insertEntity(Hydrostatic hydrostatic);

    List<Hydrostatic> selectHydrostaticList(Hydrostatic hydrostatic);

    List<String> selectCodeList();

    Hydrostatic selectOneOld(Map<String, Object> param);

    void insertOld(Hydrostatic hydrostatic);

    List<Object> selectHydrostaticOldList(Hydrostatic hydrostatic);
}
