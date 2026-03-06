package com.ruoyi.pmp.domain.vo;

import com.ruoyi.pmp.domain.AlertInfo;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = false)
public class AlertInfoVo extends AlertInfo {

    private List<DeviceVo> devices;

}
