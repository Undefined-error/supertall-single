package com.ruoyi.web.controller.pmp;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.pmp.domain.Hydrostatic;
import com.ruoyi.pmp.domain.Inclinator;
import com.ruoyi.pmp.domain.Stressometer;
import com.ruoyi.pmp.domain.vo.*;
//import com.ruoyi.pmp.service.IDeviceService;
import com.ruoyi.pmp.mapper.ProjectMapper;
import com.ruoyi.pmp.service.IHydrostaticService;
import com.ruoyi.pmp.service.IInclinatorService;
import com.ruoyi.pmp.service.IProjectService;
import com.ruoyi.pmp.service.IStressometerService;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;


/**
 * 静力水准仪监测, 应力计 , 倾角仪 监测数据)控制层
 *
 * @author makejava
 * @since 2024-12-02 19:21:43
 */
@RestController
@RequestMapping(value = "/device")
public class DeviceMonitoringController extends BaseController {

    @Autowired
    private IHydrostaticService hydrostaticService;

    @Autowired
    private IInclinatorService inclinatorService;

    @Autowired
    private IProjectService projectService;

    @Autowired
    private IStressometerService stressometerService;

    @Autowired
    private ProjectMapper projectMapper;
//    @Autowired
//    private IDeviceService deviceService;


    @GetMapping(value = "/hydrostatic")
    public AjaxResult getHydrostatic(String code) {
        return AjaxResult.success(hydrostaticService.list(
                Wrappers.<Hydrostatic>lambdaQuery()
                        .eq(Hydrostatic::getCode, code)
                        .orderByDesc(Hydrostatic::getReceiveTime)
                        .last("limit 6")
        ));
    }

    /**
     * 传入项目id
     * 根据项目id 查询code
     * 获取code 拿取静力水准仪数据
     * @param id
     * @return
     */
    @GetMapping(value = "/gethydrostaticEcharts")
    @Anonymous
    public AjaxResult gethydrostaticEcharts(@RequestParam(required = false) Long id,@RequestParam(required = false) String code) {

        if (id == null) {
            return AjaxResult.error("参数错误");
        }
       return AjaxResult.success( hydrostaticService.gethydrostaticEcharts(id,code));

    }

    @GetMapping(value = "/getHydrostaticByDate")
    public AjaxResult getHydrostaticByDate(
            String code,
            @DateTimeFormat(pattern = "yyyy/M/d") LocalDate beginDate,
            @DateTimeFormat(pattern = "yyyy/M/d") LocalDate endDate
    ) {

        LocalDateTime startLocalDateTime = beginDate.atTime(0, 0, 0);
        LocalDateTime endLocalDateTime = endDate.atTime(23, 59, 59);
        endLocalDateTime.withNano(999 * 1000000);

        return AjaxResult.success(hydrostaticService.list(
                Wrappers.<Hydrostatic>lambdaQuery()
                        .eq(Hydrostatic::getCode, code)
                        .between(Hydrostatic::getReceiveTime, startLocalDateTime, endLocalDateTime)
                        .orderByAsc(Hydrostatic::getReceiveTime)
        ));
    }

    /**
     * 静力水准仪告警数据
     *
     */

    @GetMapping(value = "/hydrostaticWaring")
    public AjaxResult getHydrostaticWaring( Long id ) {

        ProjectVo project = projectService.query(id);

        if(project == null) {
            return error();
        }

        List<DeviceVo> deviceVo = project.getDevices();
        startPage();
        if(deviceVo == null || deviceVo.isEmpty()) {
            return AjaxResult.success(getDataTable(Collections.emptyList()));
        }

        return AjaxResult.success(
                getDataTable(hydrostaticService.list(
                Wrappers.<Hydrostatic>lambdaQuery()
                        .in(Hydrostatic::getCode, deviceVo.stream().map(DeviceVo::getCode).collect(Collectors.toList()))
                        .in(Hydrostatic::getAlertLevel, new Short[]{2, 3, 4})
                        .orderByDesc(Hydrostatic::getReceiveTime)
        )));
    }



    @GetMapping(value = "/inclinatorWaring")
    public AjaxResult getInclinatorWaring( Long id ) {

        ProjectVo project = projectService.query(id);

        if(project == null) {
            return error();
        }

        List<DeviceVo> deviceVo = project.getDevices();
        startPage();
        if(deviceVo == null || deviceVo.isEmpty()) {
            return AjaxResult.success(getDataTable(Collections.emptyList()));
        }

        return AjaxResult.success(
                getDataTable(inclinatorService.list(
                        Wrappers.<Inclinator>lambdaQuery()
                                .in(Inclinator::getCode, deviceVo.stream().map(DeviceVo::getCode).collect(Collectors.toList()))
                                .in(Inclinator::getAlertLevel, new Short[]{2, 3, 4})
                                .orderByDesc(Inclinator::getReceiveTime)
                )));
    }

    @GetMapping(value = "/stressometerWaring")
    public AjaxResult getStressometerWaring( Long id ) {

        ProjectVo project = projectService.query(id);

        if(project == null) {
            return error();
        }

        List<DeviceVo> deviceVo = project.getDevices();
        startPage();
        if(deviceVo == null || deviceVo.isEmpty()) {
            return AjaxResult.success(getDataTable(Collections.emptyList()));
        }

        return AjaxResult.success(
                getDataTable(stressometerService.list(
                        Wrappers.<Stressometer>lambdaQuery()
                                .in(Stressometer::getCode, deviceVo.stream().map(DeviceVo::getCode).collect(Collectors.toList()))
                                .in(Stressometer::getAlertLevel, new Short[]{2, 3, 4})
                                .orderByDesc(Stressometer::getReceiveTime)
                )));
    }

    /**
     * 倾角仪监测数据
     * @param code
     * @return
     */
    @GetMapping(value = "/inclinator")
    public AjaxResult getInclinator(String code) {

        return AjaxResult.success(inclinatorService.list(
                Wrappers.<Inclinator>lambdaQuery()
                        .eq(Inclinator::getCode, code)
                        .orderByDesc(Inclinator::getReceiveTime)
                        .last("limit 6")
        ));

    }

    @GetMapping(value = "/getInclinatorByDate")
    public AjaxResult getInclinatorByDate(String code,
          @DateTimeFormat(pattern = "yyyy/M/d") LocalDate beginDate,
          @DateTimeFormat(pattern = "yyyy/M/d") LocalDate endDate
    ) {

        LocalDateTime startLocalDateTime = beginDate.atTime(0, 0, 0);
        LocalDateTime endLocalDateTime = endDate.atTime(23, 59, 59);
        endLocalDateTime.withNano(999 * 1000000);

        return AjaxResult.success(inclinatorService.list(
                Wrappers.<Inclinator>lambdaQuery()
                        .eq(Inclinator::getCode, code)
                        .between(Inclinator::getReceiveTime, startLocalDateTime, endLocalDateTime)
                        .orderByAsc(Inclinator::getReceiveTime)
        ));
    }


    @GetMapping(value = "/getStressometer")
    public AjaxResult getStressometer(String code) {
        return AjaxResult.success(stressometerService.list(
                Wrappers.<Stressometer>lambdaQuery()
                        .eq(Stressometer::getCode, code)
                        .orderByDesc(Stressometer::getReceiveTime)
                        .last("limit 6")
        ));
    }

    /**
     *
     * @param
     * @return
     */
    @Anonymous
    @GetMapping(value = "/getStressometerEcharts")
    public AjaxResult getStressometerEcharts(Long id,String code) {
        List<StressometerVo> stressometerEcharts = stressometerService.getStressometerEcharts(id,code);
        return AjaxResult.success(stressometerEcharts);
    }


    @GetMapping(value = "/getStressometerByDate")
    public AjaxResult getStressometerByDate(String code,
        @DateTimeFormat(pattern = "yyyy/M/d") LocalDate beginDate,
        @DateTimeFormat(pattern = "yyyy/M/d") LocalDate endDate
    ) {

        LocalDateTime startLocalDateTime = beginDate.atTime(0, 0, 0);
        LocalDateTime endLocalDateTime = endDate.atTime(23, 59, 59);
        endLocalDateTime.withNano(999 * 1000000);

        return AjaxResult.success(stressometerService.list(
                Wrappers.<Stressometer>lambdaQuery()
                        .eq(Stressometer::getCode, code)
                        .between(Stressometer::getReceiveTime, startLocalDateTime, endLocalDateTime)
                        .orderByAsc(Stressometer::getReceiveTime)
        ));
    }
    /**
     * 告警记录
     * @param code
     * @return
     */
//    @GetMapping(value = "/getWaringRecode")
//    public AjaxResult getWaringRecode(Long code) {
//
//
//        return AjaxResult.success(inclinatorService.getOne(
//                Wrappers.<Inclinator>lambdaQuery()
//                        .eq(Inclinator::getCode, code)
//                        .orderByDesc(Inclinator::getReceiveTime)
//                        .last("limit 1")
//        ));
//
//    }


}

