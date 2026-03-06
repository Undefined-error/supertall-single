package com.ruoyi.pmp.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.pmp.domain.CurtainWallEvaluation;
import com.ruoyi.pmp.domain.vo.CurtainWallWebVo;
import lombok.Data;

import java.util.List;

/**
 * @author lll
 * @date 2025/03/14
 */

public interface CurtainWallEvaluationMapper extends BaseMapper<CurtainWallEvaluation> {

    List<CurtainWallWebVo> selectOneListWebVo();

    List<CurtainWallWebVo> selectTowListWebVo();
}
