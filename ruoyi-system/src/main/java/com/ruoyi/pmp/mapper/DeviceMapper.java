package com.ruoyi.pmp.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.pmp.domain.Device;
import com.ruoyi.pmp.domain.KeyValuePair;
import com.ruoyi.pmp.domain.dto.DeviceDto;
import com.ruoyi.pmp.domain.vo.DeviceVo;
import com.ruoyi.system.domain.AttachFile;

import java.util.List;

public interface DeviceMapper extends BaseMapper<Device> {

    int saveDevice(Device device);

    DeviceVo queryDevice(DeviceDto device);

    KeyValuePair queryPerformanceParameter(Long id);

    KeyValuePair queryInitialParameter(Long id);

    List<AttachFile> queryFiles(Long id);

    int updateDeviceById(Device device);

    List<Device> selectPageList();

    void updateDeviceAddressAddressByCode(Device device);
}
