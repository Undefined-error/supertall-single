package com.ruoyi.pmp.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.pmp.domain.CurtainWallEvaluation;
import com.ruoyi.pmp.domain.CurtainWallValue;
import com.ruoyi.pmp.domain.dto.CurtainWallValueFileDto;
import com.ruoyi.pmp.domain.dto.CurtainWallValueRemoveFileDto;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

/**
 * @author lll
 * @date 2025/03/14
 */
public interface CurtainWallEvaluationService extends IService<CurtainWallEvaluation> {

    int addOrUpdate( List<CurtainWallEvaluation> curtainWallEvaluationList);

    AjaxResult uploadImage(CurtainWallValueFileDto curtainWallValueFileDto) throws IOException;

    AjaxResult deleteImage(CurtainWallValueRemoveFileDto curtainWallValueRemoveFileDto);

    AjaxResult getInfoByProjectId(Long projectId);

    AjaxResult getInfoToWeb();

    AjaxResult getCurtainWallList();
}
