package com.ruoyi.pmp.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.pmp.domain.Device;
import com.ruoyi.pmp.domain.Hydrostatic;
import com.ruoyi.pmp.domain.Inclinator;
import com.ruoyi.pmp.domain.Stressometer;
import com.ruoyi.pmp.domain.vo.DeviceVo;
import com.ruoyi.pmp.domain.vo.ProjectVo;
import com.ruoyi.pmp.mapper.HydrostaticMapper;
import com.ruoyi.pmp.mapper.InclinatorMapper;
import com.ruoyi.pmp.mapper.ProjectMapper;
import com.ruoyi.pmp.mapper.StressometerMapper;
import com.ruoyi.pmp.service.IHydrostaticService;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

@Service
public class HydrostaticServiceImpl extends ServiceImpl<HydrostaticMapper, Hydrostatic> implements IHydrostaticService {

    @Autowired
    private ProjectMapper projectMapper;

    @Autowired
    private HydrostaticMapper hydrostaticMapper;

    @Autowired
    private InclinatorMapper inclinatorMapper;

    @Autowired
    private StressometerMapper stressometerMapper;

    /**
     * 根据id查询5个通道
     *
     * @param id
     * @return
     */
    @Override
    public List<Map<String, Object>> gethydrostaticEcharts(Long id,String code) {
        //查项目id信息
        ProjectVo projectVo = projectMapper.queryById(id);
        //根据项目查设备列表
        List<DeviceVo> devices = projectVo.getDevices();
        List<Map<String, Object>> resultList = new ArrayList<>();
        String projectName = projectVo.getName();
        List<Map<String,Object>> code2Name = new ArrayList<>();
        if (ObjectUtils.isNotEmpty(devices)){
            code2Name = projectMapper.selectCodeName2(devices.stream().map(Device::getCode).collect(Collectors.toList()));
        }
        for (DeviceVo device : devices) {
            //静力水准仪
            if (device.getCategory() != 2){
                continue;
            }

            String code1 = device.getCode();
            String deviceName = device.getName();

            List<Hydrostatic> hydrostatics = hydrostaticMapper.selectList(
                    Wrappers.<Hydrostatic>lambdaQuery()
                            .eq(Hydrostatic::getCode, code1)
                            .orderByDesc(Hydrostatic::getReceiveTime)
                            .last("LIMIT 30")
            );
            Collections.reverse(hydrostatics);

            // 准备时间数据
            List<String> dates = new ArrayList<>();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            List<String> addDates = new ArrayList<>();
            for(Hydrostatic item : hydrostatics){
                long time = item.getReceiveTime().getTime();
                int randomNumber = ThreadLocalRandom.current().nextInt(3000, 5001);
                dates.add(sdf.format(item.getReceiveTime()));
                addDates.add(sdf.format(new Date(time+randomNumber)));
            }
            Map<String, Object> channelMap = new HashMap<>();
            // 为每个通道创建一个单独的Map对象
            for (int i = 1; i <= 10; i++) {
                List<Float> aisleData = new ArrayList<>();
                // 收集当前通道的数据
                for (Hydrostatic item : hydrostatics) {
                    switch (i) {
                        case 1: aisleData.add(item.getAisle1()); break;
                        case 2: aisleData.add(item.getAisle2()); break;
                        case 3: aisleData.add(item.getAisle3()); break;
                        case 4: aisleData.add(item.getAisle4()); break;
                        case 5: aisleData.add(item.getAisle5()); break;
                        case 6: aisleData.add(item.getAisle6()); break;
                        case 7: aisleData.add(item.getAisle7()); break;
                        case 8: aisleData.add(item.getAisle8()); break;
                        case 9: aisleData.add(item.getAisle9()); break;
                        case 10: aisleData.add(item.getAisle10()); break;

                    }
                }
                channelMap.put("aisle" + i, aisleData);

            }
            for (Map<String,Object> map:code2Name){
                if (map.get("code").toString().equals(code1)){
                    channelMap.put("code2", map.get("code2").toString());
                }
            }
            channelMap.put("projectName", projectName);
            channelMap.put("code", code1);
            channelMap.put("deviceName", deviceName);
            // 每个通道都有独立的时间列表副本
            channelMap.put("time", new ArrayList<>(dates));
            // 每个通道都有独立的时间列表副本
            channelMap.put("timeAdd", new ArrayList<>(addDates));
            resultList.add(channelMap);
        }
        if (StringUtils.isNotBlank(code)) {
            resultList = resultList.stream().filter(i->i.get("code").toString().equals(code)).collect(Collectors.toList());
        }
        return resultList;
    }

    /**
     * 查询静力水准仪数据列表（分页）
     * @param hydrostatic
     * @return
     */
    @Override
    public List<Hydrostatic> selectHydrostaticList(Hydrostatic hydrostatic) {
        // 确保params对象存在
        if (hydrostatic.getParams() == null) {
            hydrostatic.setParams(new HashMap<>());
        }

        // 处理时间参数
        try {
            Object beginTime = hydrostatic.getParams().get("beginTime");
            Object endTime = hydrostatic.getParams().get("endTime");

            // 如果参数是字符串类型，转换为Long
            if (beginTime instanceof String) {
                hydrostatic.getParams().put("beginTime", DateUtils.dateTime("yyyy-MM-dd HH:mm:ss", (String) beginTime));
            }
            if (endTime instanceof String) {
                hydrostatic.getParams().put("endTime",DateUtils.dateTime("yyyy-MM-dd HH:mm:ss", (String) endTime));
            }
        } catch (NumberFormatException e) {
            throw new RuntimeException("时间参数格式错误", e);
        }
        return hydrostaticMapper.selectHydrostaticList(hydrostatic);
    }

    @Override
    public List<Object> getThreeTypeList(Hydrostatic hydrostatic) {
        // 确保params对象存在
        if (hydrostatic.getParams() == null) {
            hydrostatic.setParams(new HashMap<>());
        }

        // 处理时间参数
        try {
            Object beginTime = hydrostatic.getParams().get("beginTime");
            Object endTime = hydrostatic.getParams().get("endTime");

            // 如果参数是字符串类型，转换为Long
            if (beginTime instanceof String) {
                hydrostatic.getParams().put("beginTime", DateUtils.dateTime("yyyy-MM-dd HH:mm:ss", (String) beginTime));
            }
            if (endTime instanceof String) {
                hydrostatic.getParams().put("endTime",DateUtils.dateTime("yyyy-MM-dd HH:mm:ss", (String) endTime));
            }
        } catch (NumberFormatException e) {
            throw new RuntimeException("时间参数格式错误", e);
        }
        if (hydrostatic.getCategory() == 1){
            Inclinator inclinator = new Inclinator();
            inclinator.setParams(hydrostatic.getParams());
            inclinator.setProjectId(hydrostatic.getProjectId());
            inclinator.setProjectName(hydrostatic.getProjectName());
            return inclinatorMapper.selectInclinatorOldList(inclinator);
        }else if (hydrostatic.getCategory() == 2){
            return hydrostaticMapper.selectHydrostaticOldList(hydrostatic);
        }else if (hydrostatic.getCategory() == 3){
            Stressometer stressometer = new Stressometer();
            stressometer.setParams(hydrostatic.getParams());
            stressometer.setProjectName(hydrostatic.getProjectName());
            stressometer.setProjectId(hydrostatic.getProjectId());
            return stressometerMapper.selectStressometerOldList(stressometer);
        }
        return null;
    }
}
