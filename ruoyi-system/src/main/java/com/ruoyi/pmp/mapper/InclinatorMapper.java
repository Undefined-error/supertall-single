package com.ruoyi.pmp.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.pmp.domain.Inclinator;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface InclinatorMapper extends BaseMapper<Inclinator> {

    void insertEntity(Inclinator inclinator);

    Inclinator selectIdMaxAlertLevel();

    List<Inclinator> selectInclinatorList(Inclinator inclinator);

    List<String> selectCodeList();

    Inclinator selectOneOld(Map<String, Object> param);

    void insertOld(Inclinator inclinator);

    List<Double> findAmountsByDateRange();

    List<Object> selectInclinatorOldList(Inclinator inclinator);
}
