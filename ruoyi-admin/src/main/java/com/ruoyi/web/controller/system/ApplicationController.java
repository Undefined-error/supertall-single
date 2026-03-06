//package com.ruoyi.web.controller.system;
//
//
//import com.baomidou.mybatisplus.core.metadata.IPage;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.github.f4b6a3.ulid.UlidCreator;
//import com.ruoyi.common.annotation.Session;
//import com.ruoyi.common.core.domain.entity.ApplicationEntity;
//import com.ruoyi.common.enums.CommonErrorEnum;
//import com.ruoyi.common.model.ResponseResult;
//import com.ruoyi.system.domain.dto.ApplicationDto;
//import com.ruoyi.project.domain.vo.ApplicationHistoryVersionVo;
//import com.ruoyi.project.domain.vo.ApplicationVo;
//import com.ruoyi.project.service.IApplicationService;
//import io.swagger.annotations.ApiOperation;
//
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.BeanUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.validation.BindingResult;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;
//
//import javax.annotation.Resource;
//import javax.validation.Valid;
//import java.io.IOException;
//import java.util.Date;
//import java.util.List;
//
//
//@Slf4j
//@RestController
//@RequestMapping("/application")
//public class ApplicationController {
////    @Resource
////    private Hdfs hdfs;
//
//    @Autowired
//    private IApplicationService applicationService;
//
//  /*  @PostMapping("/upload")
//    public ResponseResult upload(MultipartFile file, String key) throws IOException {
//        String dir;
//        if (key.equals("init")) {
//            dir = UlidCreator.getMonotonicUlid().toString();
//
//        } else {
//            dir = key;
//        }
//
//        boolean mkdir = hdfs.mkdir(dir);
//        if (!mkdir) {
//            return ResponseResult.error(400, "文件夹创建失败");
//        }
//
//        hdfs.writeToHdfsByInputStream(dir + "/" + file.getOriginalFilename(), file.getInputStream());
//
//
//        return ResponseResult.success(dir);
//    }*/
//
//    @ApiOperation(value = "创建应用", tags = "application",nickname = "application:create")
//    @PostMapping("/generate")
//    public ResponseResult generate(@Valid ApplicationDto applicationDto, BindingResult bindingResult, @Session String X_REQUEST_ID) throws IOException {
//
//        if (bindingResult.hasErrors()) {
//            return ResponseResult.error(CommonErrorEnum.ILLEGAL_ARGUMENT);
//        }
//        String originalFilename = applicationDto.getFile().getOriginalFilename();
//        String logo = UlidCreator.getMonotonicUlid().toString();
//   //     hdfs.writeToHdfsByInputStream(logo, applicationDto.getLogo().getInputStream());
//
//        String file = UlidCreator.getMonotonicUlid().toString();
//      //  hdfs.writeToHdfsByInputStream(file+"-"+originalFilename, applicationDto.getFile().getInputStream());
//
//        ApplicationEntity applicationEntity = new ApplicationEntity();
//        BeanUtils.copyProperties(applicationDto, applicationEntity);
//        applicationEntity.setId(UlidCreator.getMonotonicUlid().toString());
//        applicationEntity.setGenerated(X_REQUEST_ID);
//        applicationEntity.setLogo(logo);
//        applicationEntity.setFile(file+"-"+originalFilename);
//        applicationEntity.setCreatedTime(new Date());
//        applicationEntity.setVersionStatus(1);
//
//        int result = applicationService.insert(applicationEntity);
//        if (result > 0) {
//            return ResponseResult.success();
//        } else {
//            return ResponseResult.error(400, "数据写入失败");
//        }
//    }
//    @ApiOperation(value = "下载应用课程", tags = "application", nickname = "application:download")
//    @GetMapping("/downloadCourse")
//    public ResponseEntity<StreamingResponseBody>  downloadCourse(@RequestParam String id) {
//        return null;
//        //  return hdfs.downloadAsResource(id);
//
//    }
//
//    @ApiOperation(value = "查询应用", tags = "application",nickname = "application:read")
//    @GetMapping("/queryList")
//    public ResponseResult queryList(@Session String X_REQUEST_ID) {
//        List<ApplicationEntity> applicationEntityList = applicationService.queryList(X_REQUEST_ID);
//        return ResponseResult.success(applicationEntityList);
//    }
//
//    @ApiOperation(value = "查询应用详情", tags = "application",nickname = "application:detail")
//    @GetMapping("/{id}")
//    public ResponseResult queryAllDataById(@PathVariable String id) {
//        ApplicationVo applicationVo = applicationService.queryAllDataById(id);
//        return ResponseResult.success(applicationVo);
//    }
//
//    @ApiOperation(value = "更新应用信息", tags = {"application"},nickname = "application:update")
//    @PutMapping("/update")
//    public ResponseResult update(@Valid ApplicationDto applicationDto, BindingResult bindingResult) throws IOException {
//        if (bindingResult.hasErrors()) {
//            return ResponseResult.error(CommonErrorEnum.ILLEGAL_ARGUMENT);
//        }
//        ApplicationEntity applicationEntity = new ApplicationEntity();
//        MultipartFile logoImg = applicationDto.getLogo();
//        if (logoImg != null && !logoImg.isEmpty()) {
//            String logo = UlidCreator.getMonotonicUlid().toString();
//       //     hdfs.writeToHdfsByInputStream(logo, applicationDto.getLogo().getInputStream());
//            applicationEntity.setLogo(logo);
//
//        }
//        BeanUtils.copyProperties(applicationDto, applicationEntity);
//        int result = applicationService.update(applicationEntity);
//        if (result > 0) {
//            return ResponseResult.success();
//        } else {
//            return ResponseResult.error(400, "数据更新失败");
//        }
//    }
//
//    @ApiOperation(value = "更新应用版本", tags = "application",nickname = "application:updateVersion")
//    @PutMapping("/applicationVersion")
//    public ResponseResult updateVersion(@Valid ApplicationDto applicationDto, BindingResult bindingResult, @Session String X_REQUEST_ID){
//
//        if (bindingResult.hasErrors()) {
//            return ResponseResult.error(CommonErrorEnum.ILLEGAL_ARGUMENT);
//        }
//
//        try {
//            int result = applicationService.updateVersion(applicationDto, X_REQUEST_ID);
//            return ResponseResult.success();
//        } catch (Exception e){
//            return ResponseResult.error(400, "数据写入失败");
//        }
//
//    }
//
//    @ApiOperation(value = "查询历史版本", tags = "application",nickname = "application:readHistoryVersion")
//    @GetMapping("/historyVersion")
//    public ResponseResult queryHistoryVersion(@RequestParam String id, @RequestParam Integer currentPage, @RequestParam Integer pageSize) {
//        Page page = new Page<>();
//        page.setCurrent(currentPage);
//        page.setSize(pageSize);
//        IPage<ApplicationHistoryVersionVo> list = applicationService.queryHistoryVersion(id, page);
//        return ResponseResult.success(list);
//    }
//
//}
