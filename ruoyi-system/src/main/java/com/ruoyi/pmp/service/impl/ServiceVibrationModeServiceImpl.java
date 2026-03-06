package com.ruoyi.pmp.service.impl;

import java.util.*;
import java.util.stream.Collectors;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.pmp.domain.ServiceVibrationMode;
import com.ruoyi.pmp.domain.vo.ServiceVibrationModeVo;
import com.ruoyi.pmp.domain.vo.ServiceVibrationModeWebVo;
import com.ruoyi.pmp.mapper.ServiceVibrationModeMapper;
import com.ruoyi.pmp.service.IServiceVibrationModeService;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl; //添加


/**
 * 长期服役振型Service业务层处理
 *
 * @author ruoyi
 * @date 2025-03-22
 */
@Service
public class ServiceVibrationModeServiceImpl extends ServiceImpl<ServiceVibrationModeMapper, ServiceVibrationMode> implements IServiceVibrationModeService //修改
{
    @Autowired
    private ServiceVibrationModeMapper serviceVibrationModeMapper;


    @Override
    public AjaxResult getInfoToWeb(Integer stage) {
        List<ServiceVibrationMode> serviceVibrationModes = serviceVibrationModeMapper.selectList(new LambdaQueryWrapper<ServiceVibrationMode>()
                .eq(ServiceVibrationMode::getStage, stage).orderByAsc(ServiceVibrationMode::getId));
        Map<Long, List<ServiceVibrationMode>> listMap =
                serviceVibrationModes.stream().collect(Collectors.groupingBy(ServiceVibrationMode::getProjectId));

        List<ServiceVibrationModeWebVo> result = new ArrayList<>();
        for (Map.Entry<Long, List<ServiceVibrationMode>> entry : listMap.entrySet()) {
            ServiceVibrationModeWebVo vo = new ServiceVibrationModeWebVo();
            vo.setProjectId(entry.getKey());
            vo.setProjectName(entry.getValue().get(0).getProjectName());
            vo.setServiceVibrationModeList(entry.getValue());
            result.add(vo);
        }
        return AjaxResult.success(result);
    }

    @Override
    public List<ServiceVibrationModeVo> getServiceVibrationModeEcharts() {
        List<ServiceVibrationModeVo> result = new ArrayList<>();
    
        // 遍历三个阶段
        for (int stage = 1; stage <= 3; stage++) {
            ServiceVibrationModeVo stageVo = new ServiceVibrationModeVo();
            
            // 查询当前阶段数据并按楼层排序
            List<ServiceVibrationMode> dataList = serviceVibrationModeMapper.selectList(
                new LambdaQueryWrapper<ServiceVibrationMode>()
                    .eq(ServiceVibrationMode::getStage, stage)
                    .orderByAsc(ServiceVibrationMode::getFloor)
            );
    
            // 提取各字段数据
            stageVo.setFloor(dataList.stream().map(ServiceVibrationMode::getFloor).collect(Collectors.toList()));
            stageVo.setBeCompleted(dataList.stream().map(ServiceVibrationMode::getBeCompleted).collect(Collectors.toList()));
            stageVo.setRemoveMast(dataList.stream().map(ServiceVibrationMode::getRemoveMast).collect(Collectors.toList()));
            stageVo.setStage(stage);
    
            result.add(stageVo);
        }
        return result;
    }

    /**
     * 查询长期服役振型
     *
     * @param id 长期服役振型主键
     * @return 长期服役振型
     */
    @Override
    public ServiceVibrationMode selectServiceVibrationModeById(Long id)
    {
        return serviceVibrationModeMapper.selectById(id);
    }

    /**
     * 查询长期服役振型列表
     *
     * @param serviceVibrationMode 长期服役振型
     * @return 长期服役振型
     */
    @Override
    public List<ServiceVibrationMode> selectServiceVibrationModeList(ServiceVibrationMode serviceVibrationMode)
    {
        LambdaQueryWrapper<ServiceVibrationMode> lambdaQueryWrapper = new LambdaQueryWrapper<ServiceVibrationMode>();
        if(StringUtils.hasText(serviceVibrationMode.getProjectName())){
            lambdaQueryWrapper.like(ServiceVibrationMode::getProjectName, serviceVibrationMode.getProjectName());
        }
        if (ObjectUtils.isNotEmpty(serviceVibrationMode.getStage())){
            lambdaQueryWrapper.eq(ServiceVibrationMode::getStage, serviceVibrationMode.getStage());
        }
        lambdaQueryWrapper.orderByDesc(ServiceVibrationMode::getId);
        return serviceVibrationModeMapper.selectList(lambdaQueryWrapper);

    }

    /**
     * 新增长期服役振型
     *
     * @param serviceVibrationMode 长期服役振型
     * @return 结果
     */
    @Override
    public int insertServiceVibrationMode(ServiceVibrationMode serviceVibrationMode)
    {
                serviceVibrationMode.setCreateTime(DateUtils.getNowDate());
            return serviceVibrationModeMapper.insert(serviceVibrationMode);
    }

    /**
     * 修改长期服役振型
     *
     * @param serviceVibrationMode 长期服役振型
     * @return 结果
     */
    @Override
    public int updateServiceVibrationMode(ServiceVibrationMode serviceVibrationMode)
    {
        return serviceVibrationModeMapper.updateById(serviceVibrationMode);
    }

    /**
     * 批量删除长期服役振型
     *
     * @param ids 需要删除的长期服役振型主键
     * @return 结果
     */
    @Override
    public int deleteServiceVibrationModeByIds(Long[] ids)
    {
        return serviceVibrationModeMapper.deleteBatchIds(Arrays.asList(ids));
    }

    /**
     * 删除长期服役振型信息
     *
     * @param id 长期服役振型主键
     * @return 结果
     */
    @Override
    public int deleteServiceVibrationModeById(Long id)
    {
        return serviceVibrationModeMapper.deleteById(id);
    }
}
