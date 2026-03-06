package com.ruoyi.pmp.service.impl;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.pmp.domain.Device;
import com.ruoyi.pmp.domain.PmpRelationDevice;
import com.ruoyi.pmp.mapper.DeviceMapper;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl; //添加
import com.ruoyi.pmp.mapper.EnvironmentMapper;
import com.ruoyi.pmp.domain.Environment;
import com.ruoyi.pmp.service.IEnvironmentService;

/**
 * 环境实时数据表Service业务层处理
 *
 * @author ruoyi
 * @date 2025-04-14
 */
@Service
public class EnvironmentServiceImpl extends ServiceImpl<EnvironmentMapper, Environment> implements IEnvironmentService {
    @Autowired
    private EnvironmentMapper environmentMapper;

    @Autowired
    private PmpRelationDeviceServiceImpl pmpRelationDeviceService;

    @Autowired
    private DeviceMapper deviceMapper;

    @Override
    public AjaxResult getDataInfo(Long projectId) {
        List<PmpRelationDevice> list = pmpRelationDeviceService.list(
                new LambdaQueryWrapper<PmpRelationDevice>().eq(PmpRelationDevice::getProjectId, projectId));
        List<Long> deviceIds = list.stream().map(PmpRelationDevice::getDeviceId).collect(Collectors.toList());
        if (ObjectUtils.isEmpty(deviceIds)) {
            return AjaxResult.success();
        }
        List<Device> devices = deviceMapper.selectList(new LambdaQueryWrapper<Device>().in(Device::getId, deviceIds).eq(Device::getCategory, 5));
        deviceIds = devices.stream().map(Device::getId).collect(Collectors.toList());
        AjaxResult ajaxResult = AjaxResult.success();
        List<Map<String,Object>> mapList= new ArrayList<>();
        if (!deviceIds.isEmpty()) {
            for (Long deviceId : deviceIds) {
                int start = new Random().nextInt(98000) + 1;
                List<Environment> environmentList = environmentMapper.selectList(
                        new LambdaQueryWrapper<Environment>()
                                .eq(Environment::getDeviceId, deviceId)
                                .ge(Environment::getWd, 0)
                                .ge(Environment::getWs, 0)
                                .orderByAsc(Environment::getId)
                                .last("limit 50 offset "+start+  " ")
                );
                Map<String,Object> map = new HashMap<>();
                map.put("deviceId",deviceId);
                List<Date> dates = generateTimeSeries();
                Collections.reverse(dates);
                map.put("createTime",dates);
                map.put("wd",environmentList.stream().map(Environment::getWd).collect(Collectors.toList()));
                map.put("ws",environmentList.stream().map(Environment::getWs).collect(Collectors.toList()));
                mapList.add(map);
            }
        }
        ajaxResult.put("data",mapList);
        return ajaxResult;
    }
    public static List<Date> generateTimeSeries() {
        List<Date> times = new ArrayList<>();
        Instant current = Instant.now();  // 获取当前UTC时间

        // 生成50个时间点（当前时间 + 前推15秒的49个点）
        for (int i = 0; i < 50; i++) {
            // 计算每个时间点：当前时间减去i*15秒
            Instant instant = current.minus(i * 1L, ChronoUnit.SECONDS);
            // 将Instant转换为Date
            times.add(Date.from(instant));
        }

        return times;
    }
    /**
     * 查询环境实时数据表
     *
     * @param id 环境实时数据表主键
     * @return 环境实时数据表
     */
    @Override
    public Environment selectEnvironmentById(Long id)
    {
        return environmentMapper.selectById(id);
    }

    /**
     * 查询环境实时数据表列表
     *
     * @param environment 环境实时数据表
     * @return 环境实时数据表
     */
    @Override
    public List<Environment> selectEnvironmentList(Environment environment)
    {
        return environmentMapper.selectList(null);
    }

    /**
     * 新增环境实时数据表
     *
     * @param environment 环境实时数据表
     * @return 结果
     */
    @Override
    public int insertEnvironment(Environment environment)
    {
                environment.setCreateTime(DateUtils.getNowDate());
            return environmentMapper.insert(environment);
    }

    /**
     * 修改环境实时数据表
     *
     * @param environment 环境实时数据表
     * @return 结果
     */
    @Override
    public int updateEnvironment(Environment environment)
    {
        return environmentMapper.updateById(environment);
    }

    /**
     * 批量删除环境实时数据表
     *
     * @param ids 需要删除的环境实时数据表主键
     * @return 结果
     */
    @Override
    public int deleteEnvironmentByIds(Long[] ids)
    {
        return environmentMapper.deleteBatchIds(Arrays.asList(ids));
    }

    /**
     * 删除环境实时数据表信息
     *
     * @param id 环境实时数据表主键
     * @return 结果
     */
    @Override
    public int deleteEnvironmentById(Long id)
    {
        return environmentMapper.deleteById(id);
    }
}