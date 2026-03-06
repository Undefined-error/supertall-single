package com.ruoyi.pmp.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.pmp.domain.Device;
import com.ruoyi.pmp.domain.Stressometer;
import com.ruoyi.pmp.domain.vo.DeviceVo;
import com.ruoyi.pmp.domain.vo.ProjectVo;
import com.ruoyi.pmp.domain.vo.StressometerVo;
import com.ruoyi.pmp.mapper.ProjectMapper;
import com.ruoyi.pmp.mapper.StressometerMapper;
import com.ruoyi.pmp.service.IStressometerService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;


/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author ruoyi
 * @date 2024-12-05
 */
@Service
public class StressometerServiceImpl extends ServiceImpl<StressometerMapper, Stressometer> implements IStressometerService //修改
{
    @Autowired
    private StressometerMapper stressometerMapper;

    @Autowired
    private ProjectMapper projectMapper;
    /**
     * 查询【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public Stressometer selectStressometerById(String id)
    {
        return stressometerMapper.selectStressometerById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     *
     * @param stressometer 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<Stressometer> selectStressometerList(Stressometer stressometer)
    {
        // 处理时间参数
        if (stressometer.getParams() != null){
            try {
                Object beginTime = stressometer.getParams().get("beginTime");
                Object endTime = stressometer.getParams().get("endTime");

                // 如果参数是字符串类型，转换为Long
                if (beginTime instanceof String) {
                    stressometer.getParams().put("beginTime", DateUtils.dateTime("yyyy-MM-dd HH:mm:ss", (String) beginTime));
                }
                if (endTime instanceof String) {
                    stressometer.getParams().put("endTime",DateUtils.dateTime("yyyy-MM-dd HH:mm:ss", (String) endTime));
                }
            } catch (NumberFormatException e) {
                throw new RuntimeException("时间参数格式错误", e);
            }
        }

        return stressometerMapper.selectStressometerList(stressometer);
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param stressometer 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertStressometer(Stressometer stressometer)
    {
                stressometer.setCreateTime(DateUtils.getNowDate());
            return stressometerMapper.insertStressometer(stressometer);
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param stressometer 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateStressometer(Stressometer stressometer)
    {
        return stressometerMapper.updateStressometer(stressometer);
    }

    /**
     * 批量删除【请填写功能名称】
     *
     * @param ids 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteStressometerByIds(String[] ids)
    {
        return stressometerMapper.deleteStressometerByIds(ids);
    }

    /**
     * 删除【请填写功能名称】信息
     *
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteStressometerById(String id)
    {
        return stressometerMapper.deleteStressometerById(id);
    }

    /**
     * 整合：
     *  根据项目id 查询项目下面所有的设备
     *  根据设备id 查询每个设备的数据
     *  整个每个设备的数据
     *
     * @param id
     * @return
     */
    @Override
    public List<StressometerVo> getStressometerEcharts(Long id,String code1) { // 修改返回类型
        ProjectVo projectVo = projectMapper.queryById(id);
        List<DeviceVo> devices = projectVo.getDevices();
        List<Map<String,Object>> code2Name = projectMapper.selectCodeName2(devices.stream().map(Device::getCode).collect(Collectors.toList()));
        List<StressometerVo> voList = new ArrayList<>(); // 直接返回设备列表
    
        for (DeviceVo device : devices) {
            if (device.getCategory() != 3) {
                continue;
            }
    
            String code = device.getCode();
            List<Stressometer> stressometers = stressometerMapper.selectList(
                Wrappers.<Stressometer>lambdaQuery()
                    .eq(Stressometer::getCode, code)
                    .orderByDesc(Stressometer::getReceiveTime)
                    .last("limit 30")
            );
            Collections.reverse(stressometers);
    
            StressometerVo vo = new StressometerVo(); //返回应变
            List<Float> zxZz1 = new ArrayList<>();
            List<Float> zxZz2= new ArrayList<>();
            List<Float> zxZz3 = new ArrayList<>();
            List<Float> zxZz4 = new ArrayList<>();
            List<String> dates = new ArrayList<>();
            List<String> addDates = new ArrayList<>();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    
            for (Stressometer item : stressometers) { //获取应变值
                zxZz1.add(item.getZxZz1());
                zxZz2.add(item.getZxZz2());
                zxZz3.add(item.getZxZz3());
                zxZz4.add(item.getZxZz4());
                dates.add(sdf.format(item.getReceiveTime()));
                long time = item.getReceiveTime().getTime();
                int randomNumber = ThreadLocalRandom.current().nextInt(3000, 5001);
                addDates.add(sdf.format(new Date(time+randomNumber)));
            }

            vo.setZxZz1(zxZz1);
            vo.setZxZz2(zxZz2);
            vo.setZxZz3(zxZz3);
            vo.setZxZz4(zxZz4);
            vo.setCreateTime(dates);
            vo.setAddDates(addDates);
            vo.setCode(code);
            vo.setProjectName(projectVo.getName());
            for (Map<String,Object> map:code2Name){
                if (map.get("code").toString().equals(code)){
                    vo.setCode2( map.get("code2").toString());
                }
            }
            voList.add(vo);
        }
        if (StringUtils.isNotBlank(code1)){
            voList = voList.stream().filter( i -> i.getCode().equals(code1)).collect(Collectors.toList());
        }
        return voList; // 直接返回列表
    }


}
