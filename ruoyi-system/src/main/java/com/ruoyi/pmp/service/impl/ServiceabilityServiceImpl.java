package com.ruoyi.pmp.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.pmp.domain.Serviceability;
import com.ruoyi.pmp.domain.vo.ServiceabilityVo;
import com.ruoyi.pmp.domain.vo.ServiceabilityWebVo;
import com.ruoyi.pmp.mapper.ServiceabilityMapper;
import com.ruoyi.pmp.service.IServiceabilityService;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl; //添加


/**
 * 长期服役性Service业务层处理
 *
 * @author ruoyi
 * @date 2025-03-22
 */
@Service
public class ServiceabilityServiceImpl extends ServiceImpl<ServiceabilityMapper, Serviceability> implements IServiceabilityService //修改
{
    @Autowired
    private ServiceabilityMapper serviceabilityMapper;


    @Override
    public AjaxResult getInfoToWeb(Integer type) {
        List<Serviceability> serviceabilityList = serviceabilityMapper.selectList(new LambdaQueryWrapper<Serviceability>()
                .eq(Serviceability::getType, type).orderByAsc(Serviceability::getId));

        Map<Long, List<Serviceability>> listMap = serviceabilityList.stream().collect(Collectors.groupingBy(Serviceability::getProjectId));

        List<ServiceabilityWebVo> result = new ArrayList<>();

        for (Map.Entry<Long, List<Serviceability>> entry : listMap.entrySet()) {
            ServiceabilityWebVo vo = new ServiceabilityWebVo();
            vo.setProjectId(entry.getKey());
            vo.setProjectName(entry.getValue().get(0).getProjectName());
            vo.setServiceabilityList(entry.getValue());
            result.add(vo);
        }

        return AjaxResult.success(result);
    }

    /**
     *  数据整合
     * @return
     */
    @Override
    public List<ServiceabilityVo> getServiceabilityEcharts() {
        List<ServiceabilityVo> result = new ArrayList<>(5);

        // 使用枚举或Map来维护类型与名称的映射关系
        Map<Integer, String> typeNameMap = new HashMap<>();
        typeNameMap.put(1, "楼层剪力");
        typeNameMap.put(2, "楼层刚度");
        typeNameMap.put(3, "最大楼层位移");
        typeNameMap.put(4, "倾覆力矩");
        typeNameMap.put(5, "最大层间位移角");

        for (int type = 1; type <= 5; type++) {
            // 查询数据并按ID降序排列
            List<Serviceability> list = serviceabilityMapper.selectList(
                    new LambdaQueryWrapper<Serviceability>()
                            .eq(Serviceability::getType, type)
                            .orderByDesc(Serviceability::getId)
            );

            // 反转列表恢复时间顺序（旧->新）
            Collections.reverse(list);

            // 使用流式处理转换数据
            ServiceabilityVo typeVo = new ServiceabilityVo();
            typeVo.setTypeName(typeNameMap.get(type));
            typeVo.setFloor(list.stream().map(item -> Integer.valueOf(item.getFloor())).collect(Collectors.toList()));

            // 处理agoXdir字段（修复类型转换）--转换亿单位
            int finalType = type;
            typeVo.setAgoXdir(list.stream().map(item -> {
                if (finalType == 2 && item.getAgoXdir() != null) {
                    return BigDecimal.valueOf(item.getAgoXdir())
                            .divide(new BigDecimal("100000000"), 4, RoundingMode.HALF_UP)
                            .doubleValue(); // 改为doubleValue
                }
                return item.getAgoXdir() != null ? item.getAgoXdir() : 0.0; // 保持Double类型
            }).collect(Collectors.toList()));

            // 处理afterXdir字段（修复类型转换）--转换为亿单位
//            int finalType = type;
            typeVo.setAfterXdir(list.stream().map(item -> {
                if (finalType == 2 && item.getAfterXdir() != null) {
                    return BigDecimal.valueOf(item.getAfterXdir())
                            .divide(new BigDecimal("100000000"), 4, RoundingMode.HALF_UP)
                            .doubleValue(); // 改为doubleValue
                }
                return item.getAfterXdir() != null ? item.getAfterXdir() : 0.0; // 保持Double类型
            }).collect(Collectors.toList()));
            
            typeVo.setXRate(list.stream().map(Serviceability::getXRate).collect(Collectors.toList()));
            typeVo.setProjectName(list.stream().map(Serviceability::getProjectName).collect(Collectors.toList()));
            typeVo.setType(type);

            result.add(typeVo);
        }

        return result;
    }

    /**
     * 查询长期服役性
     *
     * @param id 长期服役性主键
     * @return 长期服役性
     */
    @Override
    public Serviceability selectServiceabilityById(Long id)
    {
        return serviceabilityMapper.selectById(id);
    }

    /**
     * 查询长期服役性列表
     *
     * @param serviceability 长期服役性
     * @return 长期服役性
     */
    @Override
    public List<Serviceability> selectServiceabilityList(Serviceability serviceability)
    {
        LambdaQueryWrapper<Serviceability> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        if (ObjectUtils.isNotEmpty(serviceability.getType())){
            lambdaQueryWrapper.eq(Serviceability::getType, serviceability.getType());
        }
        if (StringUtils.isNotBlank(serviceability.getProjectName())){
            lambdaQueryWrapper.like(Serviceability::getProjectName, serviceability.getProjectName());
        }
        lambdaQueryWrapper.orderByDesc(Serviceability::getId);
        return serviceabilityMapper.selectList(lambdaQueryWrapper);
    }

    /**
     * 新增长期服役性
     *
     * @param serviceability 长期服役性
     * @return 结果
     */
    @Override
    public int insertServiceability(Serviceability serviceability)
    {
            return serviceabilityMapper.insert(serviceability);
    }

    /**
     * 修改长期服役性
     *
     * @param serviceability 长期服役性
     * @return 结果
     */
    @Override
    public int updateServiceability(Serviceability serviceability)
    {
        return serviceabilityMapper.updateById(serviceability);
    }

    /**
     * 批量删除长期服役性
     *
     * @param ids 需要删除的长期服役性主键
     * @return 结果
     */
    @Override
    public int deleteServiceabilityByIds(Long[] ids)
    {
        return serviceabilityMapper.deleteBatchIds(Arrays.asList(ids));
    }

    /**
     * 删除长期服役性信息
     *
     * @param id 长期服役性主键
     * @return 结果
     */
    @Override
    public int deleteServiceabilityById(String id)
    {
        return serviceabilityMapper.deleteById(id);
    }
}
