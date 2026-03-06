package com.ruoyi.web.controller.pmp;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.uuid.SnowFlakeUtil;
import com.ruoyi.pmp.domain.AlertInfo;
import com.ruoyi.pmp.domain.dto.InvalidationOfWarningRecordsDto;
import com.ruoyi.pmp.service.IAlertInfoService;
import com.ruoyi.pmp.service.IInvalidationOfWarningRecordsService;
import com.ruoyi.validatedGroups.InsertValidated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping(value = "/invalidationOfWarningRecord")
public class InvalidationOfWarningRecordsController extends BaseController {

    @Autowired
    private IInvalidationOfWarningRecordsService invalidationOfWarningRecordsService;

    @Autowired
    private IAlertInfoService alertInfoService;

    @PostMapping(value = "/")
    public AjaxResult save(@RequestBody @Validated(InsertValidated.class) InvalidationOfWarningRecordsDto invalidationOfWarningRecordsDto, BindingResult bindingResult) {

        if(bindingResult.hasErrors()){
            return error(bindingResult.getFieldError().getDefaultMessage());
        }
        invalidationOfWarningRecordsDto.setId(SnowFlakeUtil.getId());

//        List<AttachFile> attachFiles = new ArrayList<>();
//        if(invalidationOfWarningRecordsDto.getUploadMediaFiles() != null){
//
//            for (MultipartFile file : invalidationOfWarningRecordsDto.getUploadMediaFiles()) {
//                try(InputStream inputStream = file.getInputStream()){
//                    AttachFile attachFile = new AttachFile();
//                    attachFile.setFileName(file.getOriginalFilename());
//                    attachFile.setFileType(file.getContentType());
//                    attachFile.setFileSize(file.getSize());
//                    attachFile.setFilePath(IdUtils.fastSimpleUUID());
//                    MinioUtil.putObject(attachFile.getFilePath(), inputStream);
//                    attachFiles.add(attachFile);
//                    inputStream.close();
//                } catch (IOException e) {
//                    return error("文件上传失败");
//                }
//            }
//        }
//        invalidationOfWarningRecordsDto.setMedia(attachFiles);
        boolean result = invalidationOfWarningRecordsService.save(invalidationOfWarningRecordsDto);
        AlertInfo alertInfo = new AlertInfo();
        alertInfo.setId(invalidationOfWarningRecordsDto.getAlertInfoId());
        alertInfo.setStatus(1);
        alertInfoService.updateById(alertInfo);
        return result ?  success() :  error();

    }



}
