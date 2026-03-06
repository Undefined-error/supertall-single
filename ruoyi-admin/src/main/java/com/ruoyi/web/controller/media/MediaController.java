package com.ruoyi.web.controller.media;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.constant.HttpStatus;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.file.MinioUtil;

import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.pmp.domain.ProjectModelMedia;
import com.ruoyi.pmp.service.IProjectModelMediaService;
import com.ruoyi.system.domain.AttachFile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = {"/media"})
public class MediaController {


    @Autowired
    private IProjectModelMediaService projectModelMediaService;

    @Anonymous
    @GetMapping(value = "/{objectId}")
    public void getMediaByte(@PathVariable String objectId, HttpServletResponse response) {

        response.setContentType("application/octet-stream");
        InputStream  inputStream = MinioUtil.getStream(objectId);
        if (inputStream != null) {
            try (
                 BufferedInputStream bufferedOutputStream = new BufferedInputStream(inputStream)
            ){
                byte[] buffer = new byte[1024];
                int len = 0;
                while ((len = bufferedOutputStream.read(buffer)) != -1){
                    response.getOutputStream().write(buffer, 0, len);
                }
                bufferedOutputStream.close();
                inputStream.close();

            } catch (IOException ioException){
                response.setStatus(HttpStatus.NOT_FOUND);
            }
        } else {
            response.setStatus(HttpStatus.NOT_FOUND);
        }

    }

    @Anonymous
    @GetMapping(value = "/dirList/{objectId}")
    public AjaxResult getDirList(@PathVariable Long objectId){
        QueryWrapper<ProjectModelMedia> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("project_id",objectId);
        List<ProjectModelMedia> list = projectModelMediaService.list(queryWrapper);

        List<String> result = list.stream().map(ProjectModelMedia::getOriginalName).collect(Collectors.toList());

        return AjaxResult.success(result);
    }


    @Anonymous
    @PostMapping(value = "/")
    public AjaxResult putMediaFile(@RequestBody MultipartFile file) {

//        List<AttachFile> attachFiles = new ArrayList<>();
//        for (MultipartFile file : files) {
            try(InputStream inputStream = file.getInputStream()) {
                AttachFile attachFile = new AttachFile();
                attachFile.setFileName(file.getOriginalFilename());
                attachFile.setFileType(file.getContentType());
                attachFile.setFileSize(file.getSize());
                attachFile.setFilePath(IdUtils.fastSimpleUUID());
                MinioUtil.putObject(attachFile.getFilePath(), inputStream);
                inputStream.close();
//                attachFiles.add(attachFile);
                return AjaxResult.success(attachFile);
            } catch (IOException e) {
                return AjaxResult.error(e.getMessage());
            }
//        }


    }


}
