package com.ruoyi.pmp.service.impl;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.pmp.domain.Spaceborne;
import com.ruoyi.pmp.domain.vo.SpaceborneValueVo;
import com.ruoyi.pmp.domain.vo.SpaceborneVo;
import com.ruoyi.pmp.mapper.SpaceborneMapper;
import com.ruoyi.pmp.service.ISpaceborneService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl; //添加


/**
 * 星载数据Service业务层处理
 *
 * @author ruoyi
 * @date 2025-03-24
 */
@Service
public class SpaceborneServiceImpl extends ServiceImpl<SpaceborneMapper, Spaceborne> implements ISpaceborneService //修改
{
    @Autowired
    private SpaceborneMapper spaceborneMapper;


    @Override
    public AjaxResult getInfoToWeb(Long projectId) {
        LambdaQueryWrapper<Spaceborne> spaceborneLambdaQueryWrapper = new LambdaQueryWrapper<Spaceborne>();
        if (Objects.nonNull(projectId)) {
            spaceborneLambdaQueryWrapper.eq(Spaceborne::getProjectId, projectId);
        }
        spaceborneLambdaQueryWrapper.orderByAsc(Spaceborne::getId);

        List<Spaceborne> spacebornes = spaceborneMapper.selectList(spaceborneLambdaQueryWrapper);
        List<SpaceborneVo> spaceborneVoList = new ArrayList<SpaceborneVo>();
        spacebornes.forEach(spaceborne -> {
            SpaceborneVo spaceborneVo = new SpaceborneVo();
            SpaceborneValueVo spaceborneValueVo = new SpaceborneValueVo();
            BeanUtils.copyProperties(spaceborne, spaceborneVo);
            BeanUtils.copyProperties(spaceborne, spaceborneValueVo);

            Map<String,Object> map = JSONObject.parseObject(spaceborne.getValue(), Map.class);
            Map<String, Object> sortedMap = new TreeMap<>(new Comparator<String>() {
                @Override
                public int compare(String key1, String key2) {
                    // 提取日期部分进行比较（去掉开头的"d"）
                    String date1 = key1.substring(1);
                    String date2 = key2.substring(1);
                    return date1.compareTo(date2);
                }
            });
            sortedMap.putAll(map);
            for (Map.Entry<String,Object> entry : sortedMap.entrySet()) {
                System.out.println(entry.getKey() + "--------" + entry.getValue());
            }

            spaceborneVo.setValue(sortedMap);

            spaceborneVo.setName(spaceborne.getName());

            List timeList = JSONObject.parseObject(spaceborne.getTime(), List.class);
            spaceborneVo.setCreateTimeList(timeList);
            spaceborneVoList.add(spaceborneVo);
        });
        return AjaxResult.success(spaceborneVoList);
    }

    /**
     * 查询星载数据
     *
     * @param id 星载数据主键
     * @return 星载数据
     */
    @Override
    public Spaceborne selectSpaceborneById(Long id)
    {
        return spaceborneMapper.selectById(id);
    }

    /**
     * 查询星载数据列表
     *
     * @param spaceborne 星载数据
     * @return 星载数据
     */
    @Override
    public List<SpaceborneVo> selectSpaceborneList(Spaceborne brone)
    {
        LambdaQueryWrapper<Spaceborne> spaceborneLambdaQueryWrapper = new LambdaQueryWrapper<>();
        if (StringUtils.isNotBlank(brone.getProjectName())){
            spaceborneLambdaQueryWrapper.like(Spaceborne::getProjectName,brone.getProjectName());
        }
        List<Spaceborne> spacebornes = spaceborneMapper.selectList(spaceborneLambdaQueryWrapper);
        List<SpaceborneVo> spaceborneVoList = new ArrayList<SpaceborneVo>();
        spacebornes.forEach(spaceborne -> {
            SpaceborneVo spaceborneVo = new SpaceborneVo();
            SpaceborneValueVo spaceborneValueVo = new SpaceborneValueVo();
            BeanUtils.copyProperties(spaceborne, spaceborneVo);
            BeanUtils.copyProperties(spaceborne, spaceborneValueVo);
            Map map = JSONObject.parseObject(spaceborne.getValue(), Map.class);


            Map<String, Object> sortedMap = new TreeMap<>(new Comparator<String>() {
                @Override
                public int compare(String key1, String key2) {
                    // 提取日期部分进行比较（去掉开头的"d"）
                    String date1 = key1.substring(1);
                    String date2 = key2.substring(1);
                    return date1.compareTo(date2);
                }
            });
            sortedMap.putAll(map);

            spaceborneVo.setValue(sortedMap);
            spaceborneVo.setName(spaceborne.getName());

            List timeList = JSONObject.parseObject(spaceborne.getTime(), List.class);
            spaceborneVo.setCreateTimeList(timeList);


            spaceborneVoList.add(spaceborneVo);
        });
        return spaceborneVoList;
    }

    /**
     * 新增星载数据
     *
     * @param spaceborne 星载数据
     * @return 结果
     */
    @Override
    public int insertSpaceborne(Spaceborne spaceborne)
    {
            return spaceborneMapper.insert(spaceborne);
    }

    /**
     * 修改星载数据
     *
     * @param spaceborne 星载数据
     * @return 结果
     */
    @Override
    public int updateSpaceborne(Spaceborne spaceborne)
    {
        return spaceborneMapper.updateById(spaceborne);
    }

    /**
     * 批量删除星载数据
     *
     * @param ids 需要删除的星载数据主键
     * @return 结果
     */
    @Override
    public int deleteSpaceborneByIds(Long[] ids)
    {
        return spaceborneMapper.deleteBatchIds(Arrays.asList(ids));
    }

    /**
     * 删除星载数据信息
     *
     * @param id 星载数据主键
     * @return 结果
     */
    @Override
    public int deleteSpaceborneById(Long id)
    {
        return spaceborneMapper.deleteById(id);
    }
}