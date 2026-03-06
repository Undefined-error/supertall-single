package com.ruoyi.web.controller.pmp;

import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.pmp.domain.CurtainWallEvaluation;
import com.ruoyi.pmp.domain.dto.CurtainWallValueFileDto;
import com.ruoyi.pmp.domain.dto.CurtainWallValueRemoveFileDto;
import com.ruoyi.pmp.service.CurtainWallEvaluationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


import java.io.IOException;
import java.util.List;

/**
 * @author lll
 * @date 2025/03/14
 */
@Validated
@RestController
@RequestMapping(value = "/curtainWallEvaluation")
@Api("幕墙数据")
public class CurtainWallEvaluationController extends BaseController {

    @Autowired
    private CurtainWallEvaluationService curtainWallEvaluationService;

    /**
     * 新增或修改幕墙数据
     */

    @PostMapping(value = "/addOrUpdate")
    @ApiOperation("幕墙数据修改或者新增，传CurtainWallValue的id就是修改，不传就是新增")
    public AjaxResult addOrUpdate(@RequestBody @Validated List<CurtainWallEvaluation> curtainWallEvaluationList)
    {
        return toAjax(curtainWallEvaluationService.addOrUpdate(curtainWallEvaluationList));
    }




    @PostMapping(value = "/uploadImage")
    @ApiOperation("上传对应标题图片")
    public AjaxResult uploadImage(@Validated CurtainWallValueFileDto curtainWallValueFileDto) throws IOException {
        return curtainWallEvaluationService.uploadImage(curtainWallValueFileDto);
    }



    @PostMapping(value = "/deleteImage")
    @ApiOperation("删除对应标题图片")
    public AjaxResult deleteImage(@Validated @RequestBody CurtainWallValueRemoveFileDto curtainWallValueRemoveFileDto) throws IOException {
        return curtainWallEvaluationService.deleteImage(curtainWallValueRemoveFileDto);
    }


    @GetMapping(value = "/{projectId}")
    public AjaxResult getInfoByProjectId(@PathVariable Long projectId) throws IOException {
        return curtainWallEvaluationService.getInfoByProjectId(projectId);
    }

    @GetMapping(value = "/getInfoToWeb")
    @Anonymous
    public AjaxResult getInfoToWeb() throws IOException {
        return curtainWallEvaluationService.getInfoToWeb();
    }

    @GetMapping(value = "/getCurtainWallList")
    @Anonymous
    public AjaxResult getCurtainWallList() throws IOException {
        return curtainWallEvaluationService.getCurtainWallList();
    }

}
