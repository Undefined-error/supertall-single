package com.ruoyi.pmp.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.pmp.domain.StructuralSafety;
import com.ruoyi.pmp.domain.vo.StructuralSafetyVo;
import com.ruoyi.pmp.domain.vo.StructuralSafetyWebVo;
import com.ruoyi.pmp.mapper.StructuralSafetyMapper;
import com.ruoyi.pmp.service.StructuralSafetyService;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author lll
 * @date 2025/03/21
 */
@Service
@Slf4j
public class StructuralSafetyServiceImpl extends ServiceImpl<StructuralSafetyMapper,StructuralSafety> implements StructuralSafetyService {

    @Autowired
    private StructuralSafetyMapper structuralSafetyMapper;

    @Override
    public AjaxResult getInfoToWeb(Integer type) {
        List<StructuralSafety> structuralSafetyList = structuralSafetyMapper.selectList(new LambdaQueryWrapper<StructuralSafety>()
                .eq(StructuralSafety::getType, type).orderByAsc(StructuralSafety::getId));

        List<StructuralSafetyWebVo> structuralSafetyWebVoList = new ArrayList<>();

        Map<Long, List<StructuralSafety>> listMap = structuralSafetyList.stream().collect(Collectors.groupingBy(StructuralSafety::getProjectId));

        for (Map.Entry<Long,List<StructuralSafety>> entry:listMap.entrySet()){
            Long projectId = entry.getKey();
            List<StructuralSafety> value = entry.getValue();
            StructuralSafetyWebVo structuralSafetyWebVo = new StructuralSafetyWebVo();
            structuralSafetyWebVo.setProjectId(projectId);
            structuralSafetyWebVo.setProjectName(structuralSafetyList.get(0).getProjectName());
            structuralSafetyWebVo.setStructuralSafetyList(value);
            structuralSafetyWebVoList.add(structuralSafetyWebVo);
        }
        return AjaxResult.success(structuralSafetyWebVoList);
    }

    /**
     * 查询结构安全
     *
     * @param id 结构安全主键
     * @return 结构安全
     */
    @Override
    public StructuralSafety selectStructuralSafetyById(Long id)
    {
        return structuralSafetyMapper.selectById(id);
    }

    /**
     * 查询结构安全列表
     *
     * @param structuralSafety 结构安全
     * @return 结构安全
     */
    @Override
    public List<StructuralSafety> selectStructuralSafetyList(StructuralSafety structuralSafety)
    {
        LambdaQueryWrapper<StructuralSafety> queryWrapper = new LambdaQueryWrapper<>();
        if (StringUtils.isNotBlank(structuralSafety.getProjectName())){
            queryWrapper.like(StructuralSafety::getProjectName,structuralSafety.getProjectName());
        }
        if (ObjectUtils.isNotEmpty(structuralSafety.getType())){
            queryWrapper.eq(StructuralSafety::getType,structuralSafety.getType());
        }
        queryWrapper.orderByDesc(StructuralSafety::getId);
        return structuralSafetyMapper.selectList(queryWrapper);
    }

    /**
     * 新增结构安全
     *
     * @param structuralSafety 结构安全
     * @return 结果
     */
    @Override
    public int insertStructuralSafety(StructuralSafety structuralSafety)
    {
        if (ObjectUtils.isNotEmpty(structuralSafety.getType()) && structuralSafety.getType() ==1){
            structuralSafety.setCreateTime(structuralSafety.getTime());
        }else {
            structuralSafety.setCreateTime(DateUtils.getNowDate());
        }
        return structuralSafetyMapper.insert(structuralSafety);
    }

    /**
     * 修改结构安全
     *
     * @param structuralSafety 结构安全
     * @return 结果
     */
    @Override
    public int updateStructuralSafety(StructuralSafety structuralSafety)
    {
        if (ObjectUtils.isNotEmpty(structuralSafety.getType()) && structuralSafety.getType() ==1){
            structuralSafety.setCreateTime(structuralSafety.getTime());
        }
        return structuralSafetyMapper.updateById(structuralSafety);
    }

    /**
     * 批量删除结构安全
     *
     * @param ids 需要删除的结构安全主键
     * @return 结果
     */
    @Override
    public int deleteStructuralSafetyByIds(Long[] ids)
    {
        return structuralSafetyMapper.deleteBatchIds(Arrays.asList(ids));
    }

    /**
     * 删除结构安全信息
     *
     * @param id 结构安全主键
     * @return 结果
     */
    @Override
    public int deleteStructuralSafetyById(String id)
    {
        return structuralSafetyMapper.deleteById(id);
    }


    @Override
    public AjaxResult getSafetyFromEcharts(Integer type) {
        List<StructuralSafety> structuralSafetyList = structuralSafetyMapper.selectList(new LambdaQueryWrapper<StructuralSafety>()
                .eq(StructuralSafety::getType, type).orderByAsc(StructuralSafety::getCreateTime));

        // 根据项目ID分组
        Map<Long, List<StructuralSafety>> listMap = structuralSafetyList.stream().collect(Collectors.groupingBy(StructuralSafety::getProjectId));

        List<StructuralSafetyVo> voList = new ArrayList<>();

        for (Map.Entry<Long, List<StructuralSafety>> entry : listMap.entrySet()) {
            StructuralSafetyVo vo = new StructuralSafetyVo();
            List<Double> startFrequencies = new ArrayList<>();
            List<Double> nowFrequencies = new ArrayList<>();
            List<Double> rates = new ArrayList<>();
            List<Double> inclinations = new ArrayList<>();
            List<Double> inclinationLimits = new ArrayList<>();
            List<Date> createTime = new ArrayList<>();

            // 遍历每个结构安全记录提取数据
            for (StructuralSafety safety : entry.getValue()) {
                // 获取可能为null的Double值
                Double startFreq = safety.getStartFrequency();
                Double nowFreq = safety.getNowFrequency();

                // 安全处理空值
                startFrequencies.add(startFreq);
                nowFrequencies.add(nowFreq);

                // 带空值判断的计算
                if (startFreq != null && nowFreq != null) {
                    BigDecimal start = BigDecimal.valueOf(startFreq);
                    BigDecimal now = BigDecimal.valueOf(nowFreq);
                    rates.add(start.subtract(now).doubleValue());
                } else {
                    rates.add(null); // 或默认值0.0d
                }
                createTime.add(safety.getCreateTime());
                inclinations.add(safety.getInclination());
                inclinationLimits.add(safety.getInclinationLimit());
            }

            vo.setProjectId(entry.getKey());
            vo.setProjectName(entry.getValue().get(0).getProjectName());
            vo.setStartFrequency(startFrequencies);
            vo.setNowFrequency(nowFrequencies);
            vo.setRate(rates);
            vo.setInclination(inclinations);
            vo.setInclinationLimit(inclinationLimits);
            vo.setCreateTime(createTime);

            voList.add(vo);
        }
        return AjaxResult.success(voList);
    }

}
