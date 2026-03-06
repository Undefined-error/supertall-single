package com.ruoyi.pmp.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.common.utils.file.MinioUtil;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.common.utils.uuid.SnowFlakeUtil;
import com.ruoyi.pmp.domain.Device;
import com.ruoyi.pmp.domain.dto.DeviceDto;
import com.ruoyi.pmp.domain.vo.DeviceVo;
import com.ruoyi.pmp.mapper.DeviceMapper;
import com.ruoyi.pmp.service.IDeviceService;
import com.ruoyi.system.domain.AttachFile;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class DeviceImpl extends ServiceImpl<DeviceMapper, Device> implements IDeviceService {

    @Autowired
    private DeviceMapper deviceMapper;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public int saveDevice(DeviceDto device) {

        if(device.getDeviceFiles() != null){

            device.setFiles(new ArrayList<>());
            try {
                MultipartFile[] files = device.getDeviceFiles();
                for (MultipartFile file : files) {
                    AttachFile attachFile = new AttachFile();
                    attachFile.setFileName(file.getOriginalFilename());
                    attachFile.setFileType(file.getContentType());
                    attachFile.setFileSize(file.getSize());
                    attachFile.setFilePath(IdUtils.fastUUID());
                    InputStream inputStream = file.getInputStream();

                    MinioUtil.putObject( attachFile.getFilePath(), inputStream );
                    inputStream.close();
                    device.getFiles().add(attachFile);
                }
            } catch (Exception e) {
                log.error(e.getMessage());
                throw new RuntimeException(e);
            }
        }

        if(device.getUploadInstallationPictureFile() != null){
            MultipartFile file = device.getUploadInstallationPictureFile();
            AttachFile attachFile = new AttachFile();
            attachFile.setFileName(file.getOriginalFilename());
            attachFile.setFileType(file.getContentType());
            attachFile.setFileSize(file.getSize());
            attachFile.setFilePath(IdUtils.fastUUID());
            try(InputStream inputStream = file.getInputStream()) {
                MinioUtil.putObject(attachFile.getFilePath(), inputStream);
                inputStream.close();
                device.setInstallationPicture(attachFile);
            } catch (IOException e) {
                log.error(e.getMessage());
                throw new RuntimeException(e);
            }

        }

        if(device.getUploadSpecificationFiles() != null){
            MultipartFile[] files = device.getUploadSpecificationFiles();
            List<AttachFile> attachFiles = new ArrayList<>();
            for (MultipartFile file : files) {
                AttachFile attachFile = new AttachFile();
                attachFile.setFileName(file.getOriginalFilename());
                attachFile.setFileType(file.getContentType());
                attachFile.setFileSize(file.getSize());
                attachFile.setFilePath(IdUtils.fastUUID());
                try(InputStream inputStream = file.getInputStream()) {
                    MinioUtil.putObject(attachFile.getFilePath(), inputStream);
                    inputStream.close();
                    attachFiles.add(attachFile);

                } catch (IOException e) {
                    log.error(e.getMessage());
                    throw new RuntimeException(e);
                }
            }
            device.setSpecificationFiles(attachFiles);

        }

        device.setId(SnowFlakeUtil.getId());
        device.setCode(String.valueOf(device.getId()));
        return deviceMapper.saveDevice(device);

    }

    @Override
    public DeviceVo query(DeviceDto device) {
        return deviceMapper.queryDevice(device);
    }

    @Override
    public List<Device> selectList() {
        return deviceMapper.selectPageList();
    }

    @Override
    public int updateDevice(DeviceDto device) {

        List<AttachFile> uploadFiles = null;

        if(device.getDeviceFiles() != null){

            uploadFiles = deviceMapper.queryFiles(device.getId());

            device.setFiles(new ArrayList<AttachFile>());

            try {
                MultipartFile[] files = device.getDeviceFiles();
                for (MultipartFile file : files) {
                    AttachFile attachFile = new AttachFile();
                    attachFile.setFileName(file.getOriginalFilename());
                    attachFile.setFileType(file.getContentType());
                    attachFile.setFileSize(file.getSize());
                    attachFile.setFilePath(IdUtils.fastUUID());
                    InputStream inputStream = file.getInputStream();

                    MinioUtil.putObject( attachFile.getFilePath(), inputStream );
                    inputStream.close();
                    device.getFiles().add(attachFile);
                }

            } catch (Exception e) {
                log.error(e.getMessage());
                throw new RuntimeException(e);
            }
        } else {
//            device.setFiles(null);
        }
        if(device.getUploadInstallationPictureFile() != null){
            MultipartFile file = device.getUploadInstallationPictureFile();
            AttachFile attachFile = new AttachFile();
            attachFile.setFileName(file.getOriginalFilename());
            attachFile.setFileType(file.getContentType());
            attachFile.setFileSize(file.getSize());
            attachFile.setFilePath(IdUtils.fastUUID());
            try(InputStream inputStream = file.getInputStream()) {
                MinioUtil.putObject(attachFile.getFilePath(), inputStream);
                inputStream.close();
                device.setInstallationPicture(attachFile);
            } catch (IOException e) {
                log.error(e.getMessage());
                throw new RuntimeException(e);
            }

        }

        if(device.getUploadSpecificationFiles() != null){
            MultipartFile[] files = device.getUploadSpecificationFiles();
            List<AttachFile> attachFiles = new ArrayList<>();
            for (MultipartFile file : files) {
                AttachFile attachFile = new AttachFile();
                attachFile.setFileName(file.getOriginalFilename());
                attachFile.setFileType(file.getContentType());
                attachFile.setFileSize(file.getSize());
                attachFile.setFilePath(IdUtils.fastUUID());
                try(InputStream inputStream = file.getInputStream()) {
                    MinioUtil.putObject(attachFile.getFilePath(), inputStream);
                    inputStream.close();
                    attachFiles.add(attachFile);

                } catch (IOException e) {
                    log.error(e.getMessage());
                    throw new RuntimeException(e);
                }
            }
            device.setSpecificationFiles(attachFiles);

        } else {
//            device.setSpecificationFiles(null);
        }
        if (StringUtils.isNotBlank(device.getAddress())){
            Device device1 = deviceMapper.selectById(device.getId());
            device1.setAddress(device.getAddress());
            deviceMapper.updateDeviceAddressAddressByCode(device1);
        }

        if(deviceMapper.updateDeviceById(device) > 0){
            if(uploadFiles != null){
                for(AttachFile attachFile : uploadFiles){
                    MinioUtil.deleteObject(attachFile.getFilePath());
                }
            }
            return 1;
        }

        return 0;

    }

//    @Override
//    public List<DeviceVo> getWaringRecode(DeviceDto device) {
//        return deviceMapper.getWaringRecode(device);
//    }

}
