package com.ruoyi.web.controller.pmp;
//
//import fun.barryhome.cloud.model.ResponseResult;
//import io.swagger.annotations.Api;
//import io.swagger.annotations.ApiOperation;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.util.StringUtils;
//import org.springframework.web.bind.annotation.*;
//
//import javax.validation.Valid;
//
//@RestController
//@RequestMapping("/iot/runtime")
//@Api(tags = "设备运行数据")
//public class DeviceController {
//    @Autowired
//    private IFunctionInvoke functionInvoke;
//    @Resource
//    private IDeviceRuntimeService runtimeService;
//
//    /**
//     * 服务下发
//     * 例如modbus 格式如下
//     *
//     * @see InvokeReqDto#getRemoteCommand()
//     * key = 寄存器地址
//     * value = 寄存器地址值
//     * <p>
//     * 其他协议 key = identifier
//     * value = 值
//     * {
//     * "serialNumber": "860061060282358",
//     * "productId": "2",
//     * "identifier": "temp",
//     * "remoteCommand": {
//     * "4": "4"
//     * }
//     * }
//     */
//    @PostMapping("/service/invoke")
//    @ApiOperation(value = "服务下发", httpMethod = "POST", response = ResponseResult.class, notes = "服务下发")
//    public ResponseResult invoke(@Valid @RequestBody InvokeReqDto reqDto) {
//        reqDto.setValue(new JSONObject(reqDto.getRemoteCommand()));
//        String messageId = functionInvoke.invokeNoReply(reqDto);
//        return AjaxResult.success(messageId);
//    }
//
//
//    /**
//     * 根据messageId查询服务回执
//     */
//    @GetMapping(value = "fun/get")
//    //@PreAuthorize("@ss.hasPermi('iot:service:get')")
//    @ApiOperation(value = "根据messageId查询服务回执", httpMethod = "GET", response = ResponseResult.class, notes = "根据messageId查询服务回执")
//    public ResponseResult reply(String serialNumber, String messageId) {
//        if (StringUtils.isEmpty(messageId) || StringUtils.isEmpty(serialNumber)) {
//            ResponseResult.error();
//        }
//        // TODO - 根据消息id查询
//        //DeviceTdReq req = new DeviceTdReq();
//        //req.setImei(serialNumber);
//        //req.setMessageId(messageId);
//        //DeviceTdData data = deviceTdService.selectReplyMsg(req);
//        //return toAjax(data)
//        return ResponseResult.success();
//    }
//
//
//    /**
//     * 实时状态
//     * @param serialNumber 设备类型
//     * @param type 物模型类型
//     * @return 结果
//     */
//    @GetMapping(value = "/runState")
//    @ApiOperation(value = "实时状态")
//    public AjaxResult runState(String serialNumber, Integer type,Long productId,Integer slaveId){
//        ThingsModelType modelType = ThingsModelType.getType(type);
//        List<DeviceLog> logList = runtimeService.runtimeBySerialNumber(serialNumber, modelType,productId,slaveId);
//        return AjaxResult.success(logList);
//    }
//
//    /**
//     * 设备服务下发日志
//     */
//    @GetMapping(value = "/funcLog")
//    @ApiOperation(value = "设备服务下发日志")
//    public TableDataInfo funcLog(String serialNumber){
//        startPage();
//        List<FunctionLog> logList = runtimeService.runtimeReply(serialNumber);
//        return getDataTable(logList);
//    }
//}


import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.file.MinioUtil;
import com.ruoyi.pmp.domain.Device;
import com.ruoyi.pmp.domain.dto.DeviceDto;
import com.ruoyi.pmp.service.IDeviceService;
import com.ruoyi.system.domain.AttachFile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping(value = "/device")
public class DeviceController extends BaseController {

    @Autowired
    private IDeviceService deviceService;

    @RequestMapping(value = "/", method = RequestMethod.GET)
    public AjaxResult lists() {

        startPage();
//        TableDataInfo dataTable = getDataTable(
//                deviceService.list(Wrappers.lambdaQuery(Device.class)
//                        .orderByDesc(Device::getCreateTime)
//                        .orderByDesc(Device::getCreateTime)));

        List<Device> list =   deviceService.selectList();

        return AjaxResult.success(getDataTable(list));

    }

    @RequestMapping(value = "/allList", method = RequestMethod.GET)
    public AjaxResult allList() {

        return AjaxResult.success(deviceService.selectList());
    }

    @RequestMapping(value = "/query", method = RequestMethod.GET)
    public AjaxResult query(DeviceDto device) {

        return AjaxResult.success(deviceService.query(device));

    }
//
//    @RequestMapping(value = "/query", method = RequestMethod.GET)
//    public AjaxResult query(DeviceDto device) {
//
//        return AjaxResult.success(deviceService.query(device));
//
//    }

    @RequestMapping(value = "/", method = RequestMethod.POST)
    public AjaxResult save(DeviceDto device) {

        if(!StringUtils.hasText(device.getName())){
            return AjaxResult.error("设备名称不能为空");
        }
        if(device.getCategory() == null){
            return AjaxResult.error("类型不能为空");
        }

        return deviceService.saveDevice(device) > 0 ? AjaxResult.success() : AjaxResult.error("创建失败");
    }

    @RequestMapping(value = "/", method = RequestMethod.PUT)
    public AjaxResult update(DeviceDto device) {


        if(device.getId() == null){
            return AjaxResult.error("ID不能为空");
        }

        return deviceService.updateDevice(device) > 0 ? AjaxResult.success() : AjaxResult.error("更新失败");
    }

    @Transactional(rollbackFor = Exception.class)
    @RequestMapping(value = "/", method = RequestMethod.DELETE)
    public AjaxResult del(@RequestBody DeviceDto deviceDto) {

        if(deviceDto.getId() == null){
            return AjaxResult.error("id不能为空");
        }
        Device device = deviceService.getById(deviceDto.getId());
        if(device == null){
           return error("设备不存在");
        }
        if ( device.getFiles() != null ) {
            for (AttachFile file : device.getFiles()) {
                MinioUtil.deleteObject(file.getFilePath());
            }
        }
        return deviceService.removeById(deviceDto.getId()) ? AjaxResult.success() : AjaxResult.error("删除失败");
    }
}