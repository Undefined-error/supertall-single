package com.ruoyi.pmp.service.impl;

import java.text.SimpleDateFormat;
import java.util.*;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.PageUtils;
import com.ruoyi.pmp.domain.WindVibrate;
import com.ruoyi.pmp.domain.vo.WindVibrateVo;
import com.ruoyi.pmp.mapper.WindVibrateMapper;
import com.ruoyi.pmp.service.IWindVibrateService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl; //添加


/**
 * 振动 风速风向Service业务层处理
 *
 * @author ruoyi
 * @date 2025-03-25
 */
@Service
public class WindVibrateServiceImpl extends ServiceImpl<WindVibrateMapper, WindVibrate> implements IWindVibrateService //修改
{
    @Autowired
    private WindVibrateMapper windVibrateMapper;


    @Override
    public AjaxResult getWindInfoToWeb() {
        List<WindVibrate> windVibrateList = windVibrateMapper.selectList(new LambdaQueryWrapper<WindVibrate>()
                .select(WindVibrate::getWind1, WindVibrate::getWind2, WindVibrate::getId, WindVibrate::getCreateTime)
                .orderByAsc(WindVibrate::getId)
        );

        return AjaxResult.success(windVibrateList);
    }


    @Override
    public AjaxResult getVibrateInfoToWeb() {
        List<WindVibrate> windVibrateList = windVibrateMapper.selectList(new LambdaQueryWrapper<WindVibrate>()
                .select(WindVibrate::getPass1, WindVibrate::getPass2, WindVibrate::getPass3, WindVibrate::getPass4,
                        WindVibrate::getPass5, WindVibrate::getPass6, WindVibrate::getPass7, WindVibrate::getPass8,
                        WindVibrate::getCreateTime, WindVibrate::getId).orderByAsc(WindVibrate::getId
                )
        );
        return AjaxResult.success(windVibrateList);
    }

    @Override
    public List<WindVibrateVo> getEchartData(Long projectId) {
        LambdaQueryWrapper<WindVibrate> windVibrateLambdaQueryWrapper = new LambdaQueryWrapper<>();


        if (Objects.nonNull(projectId)) {
            windVibrateLambdaQueryWrapper.eq(WindVibrate::getProjectId, projectId);
        }
        windVibrateLambdaQueryWrapper.orderByAsc(WindVibrate::getId);
        int start = new Random().nextInt(120000) + 1;
        windVibrateLambdaQueryWrapper.last("limit 500  offset "+start+  " ");
        List<WindVibrate> windVibrates = windVibrateMapper.selectList(windVibrateLambdaQueryWrapper);

        WindVibrateVo windVibrateVo = new WindVibrateVo();
        List<Date> createTimeList = new ArrayList<>();
        List<Double> pass1List = new ArrayList<>();
        List<Double> pass2List = new ArrayList<>();
        List<Double> pass3List = new ArrayList<>();
        List<Double> pass4List = new ArrayList<>();
        List<Double> pass5List = new ArrayList<>();
        List<Double> pass6List = new ArrayList<>();
        List<Double> pass7List = new ArrayList<>();
        List<Double> pass8List = new ArrayList<>();
        List<Double> pass9List = new ArrayList<>();
        List<Double> pass10List = new ArrayList<>();
        List<Double> pass11List = new ArrayList<>();
        List<Double> pass12List = new ArrayList<>();
        List<Double> pass13List = new ArrayList<>();
        List<Double> pass14List = new ArrayList<>();
        List<Double> pass15List = new ArrayList<>();
        List<Double> pass16List = new ArrayList<>();

        Date date = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");


        for (WindVibrate windVibrate : windVibrates) {
            
            String strDate = simpleDateFormat.format(calendar.getTime());
            Date dateTime = DateUtils.dateTime("yyyy-MM-dd HH:mm:ss", strDate);
            createTimeList.add(dateTime);
            calendar.add(Calendar.SECOND, -1);
            pass1List.add(windVibrate.getPass1());
            pass2List.add(windVibrate.getPass2());
            pass3List.add(windVibrate.getPass3());
            pass4List.add(windVibrate.getPass4());
            pass5List.add(windVibrate.getPass5());
            pass6List.add(windVibrate.getPass6());
            pass7List.add(windVibrate.getPass7());
            pass8List.add(windVibrate.getPass8());
            pass9List.add(windVibrate.getPass9());
            pass10List.add(windVibrate.getPass10());
            pass11List.add(windVibrate.getPass11());
            pass12List.add(windVibrate.getPass12());
            pass13List.add(windVibrate.getPass13());
            pass14List.add(windVibrate.getPass14());
            pass15List.add(windVibrate.getPass15());
            pass16List.add(windVibrate.getPass16());

        }
        Collections.reverse(createTimeList);
        windVibrateVo.setCreateTime(createTimeList);
        windVibrateVo.setPass1(pass1List);
        windVibrateVo.setPass2(pass2List);
        windVibrateVo.setPass3(pass3List);
        windVibrateVo.setPass4(pass4List);
        windVibrateVo.setPass5(pass5List);
        windVibrateVo.setPass6(pass6List);
        windVibrateVo.setPass7(pass7List);
        windVibrateVo.setPass8(pass8List);
        windVibrateVo.setPass9(pass9List);
        windVibrateVo.setPass10(pass10List);
        windVibrateVo.setPass11(pass11List);
        windVibrateVo.setPass12(pass12List);
        windVibrateVo.setPass13(pass13List);
        windVibrateVo.setPass14(pass14List);
        windVibrateVo.setPass15(pass15List);
        windVibrateVo.setPass16(pass16List);


        return Collections.singletonList(windVibrateVo);
    }

    /**
     * 查询振动 风速风向
     *
     * @param id 振动 风速风向主键
     * @return 振动 风速风向
     */
    @Override
    public WindVibrate selectWindVibrateById(Long id)
    {
        return windVibrateMapper.selectById(id);
    }

    /**
     * 查询振动 风速风向列表
     *
     * @param windVibrate 振动 风速风向
     * @return 振动 风速风向
     */
    @Override
    public List<WindVibrate> selectWindVibrateList(WindVibrate windVibrate)
    {
        LambdaQueryWrapper<WindVibrate> windVibrateLambdaQueryWrapper = new LambdaQueryWrapper<>();
        if (StringUtils.isNotBlank(windVibrate.getProjectName())){
            windVibrateLambdaQueryWrapper.like(WindVibrate::getProjectName,windVibrate.getProjectName());
        }
        return windVibrateMapper.selectList(windVibrateLambdaQueryWrapper);
    }

    /**
     * 新增振动 风速风向
     *
     * @param windVibrate 振动 风速风向
     * @return 结果
     */
    @Override
    public int insertWindVibrate(WindVibrate windVibrate)
    {
                windVibrate.setCreateTime(DateUtils.getNowDate());
            return windVibrateMapper.insert(windVibrate);
    }

    /**
     * 修改振动 风速风向
     *
     * @param windVibrate 振动 风速风向
     * @return 结果
     */
    @Override
    public int updateWindVibrate(WindVibrate windVibrate)
    {
        return windVibrateMapper.updateById(windVibrate);
    }

    /**
     * 批量删除振动 风速风向
     *
     * @param ids 需要删除的振动 风速风向主键
     * @return 结果
     */
    @Override
    public int deleteWindVibrateByIds(Long[] ids)
    {
        return windVibrateMapper.deleteBatchIds(Arrays.asList(ids));
    }

    /**
     * 删除振动 风速风向信息
     *
     * @param id 振动 风速风向主键
     * @return 结果
     */
    @Override
    public int deleteWindVibrateById(Long id)
    {
        return windVibrateMapper.deleteById(id);
    }
}
