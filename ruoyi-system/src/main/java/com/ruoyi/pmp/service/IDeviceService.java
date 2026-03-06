package com.ruoyi.pmp.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.pmp.domain.Device;
import com.ruoyi.pmp.domain.dto.DeviceDto;
import com.ruoyi.pmp.domain.vo.DeviceVo;

import java.util.List;


public interface IDeviceService extends IService<Device> {

    int saveDevice(DeviceDto device);

    DeviceVo query(DeviceDto device);

    int updateDevice(DeviceDto deviceDto);

    List<Device> selectList();

//    List<DeviceVo> getWaringRecode(DeviceDto device);

}

