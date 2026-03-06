package com.ruoyi.pmp.domain.dto;

import com.ruoyi.pmp.domain.Device;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.web.multipart.MultipartFile;

@EqualsAndHashCode(callSuper = true)
@Data
public class DeviceDto extends Device {

    private MultipartFile[] deviceFiles;

    //说明书
    private MultipartFile[] uploadSpecificationFiles;

    //安装图片
    private MultipartFile uploadInstallationPictureFile;

}
