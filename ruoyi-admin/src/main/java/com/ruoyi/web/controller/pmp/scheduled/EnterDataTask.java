package com.ruoyi.web.controller.pmp.scheduled;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.uuid.SnowFlakeUtil;
import com.ruoyi.pmp.domain.*;
import com.ruoyi.pmp.enums.AlertLevelEnum;
import com.ruoyi.pmp.enums.HydrostaticRangeEnum;
import com.ruoyi.pmp.enums.InclinatorRangeEnum;
import com.ruoyi.pmp.enums.StressometerEnum;
import com.ruoyi.pmp.mapper.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.util.IdGenerator;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

/**
 * @author lll
 * @date 2024/12/03
 */
@Component
@Slf4j
public class EnterDataTask {


    @Autowired
    private EnvironmentMapper environmentMapper;

    @Autowired
    private HydrostaticMapper hydrostaticMapper;

    @Autowired
    private InclinatorMapper inclinatorMapper;

    @Autowired
    private StressometerMapper stressometerMapper;



    /**
     * 清理过多的环境数据
     */
    //@Scheduled(initialDelay = 20 , fixedDelay = 1800 , timeUnit = TimeUnit.SECONDS)
    private void clearEnvironment(){
        Long count = environmentMapper.selectCount(new LambdaQueryWrapper<Environment>());
        if (ObjectUtils.isNotEmpty(count) && count > 2000 ){
            QueryWrapper<Environment> wrapper = new QueryWrapper<>();
            wrapper.apply(" id < (   SELECT id \n" +
                    "    FROM environment \n" +
                    "    ORDER BY id DESC \n" +
                    "    OFFSET 2000 \n" +
                    "    LIMIT 1) ");
            environmentMapper.delete(wrapper);
        }

    }

    private Date getOldTime(){
        Date nowDate = DateUtils.getNowDate();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(nowDate);
        calendar.add(Calendar.DAY_OF_MONTH, -16);
        Date time = calendar.getTime();
        return time;
    }

    @Scheduled(cron = "0 11 * * * ?")
    private void generateStressometer() throws ParseException {
        List<String> codeList = stressometerMapper.selectCodeList();
        for (String code:codeList){
            Date time = getOldTime();
            Stressometer stressometer = stressometerMapper.selectOne(
                    new LambdaQueryWrapper<Stressometer>()
                            .eq(Stressometer::getCode,code)
                            .ge(Stressometer::getCreateTime, time)
                            .orderByAsc(Stressometer::getCreateTime)
                            .last("limit 1"));
            if(ObjectUtils.isNotEmpty(stressometer)){
                handleStressometer(stressometer);
                stressometer.setId(SnowFlakeUtil.getId());
                stressometerMapper.insert(stressometer);
            }
        }
    }

    private void handleStressometer(Stressometer stressometer) throws ParseException {
        Long time = System.currentTimeMillis();
        stressometer.setSendTimestamp(time);
        int increase = getIncrease();
        stressometer.setReceiveTimestamp(time+increase);
        stressometer.setConsumeTimestamp((long) increase);
        Date cDate = getCDate();
        stressometer.setReceiveTime(cDate);
        stressometer.setCreateTime(cDate);
    }


    /**
     * 处理水准数据
     */
    //@Scheduled(initialDelay = 20 , fixedDelay = 3600 , timeUnit = TimeUnit.SECONDS)
    @Scheduled(cron = "0 11 * * * ?")
    private void generateStressometerOld() throws ParseException {
        List<String> codeList = stressometerMapper.selectCodeList();
        for (String code:codeList){
            Date time = getOldTime();
            Map<String,Object> param = new HashMap<>();
            param.put("code",code);
            param.put("time",time);
            Stressometer stressometer = stressometerMapper.selectOneOld(param);
            if(ObjectUtils.isNotEmpty(stressometer)){
                handleStressometer(stressometer);
                stressometer.setId(SnowFlakeUtil.getId());
                stressometerMapper.insertOld(stressometer);
            }
        }
    }

    @Scheduled(cron = "0 19 * * * ?")
    private void generateHydrostatic() throws ParseException {
        List<String> codeList = hydrostaticMapper.selectCodeList();
        for (String code:codeList){
            Date time = getOldTime();
            Map<String,Object> param = new HashMap<>();
            param.put("code",code);
            param.put("time",time);
            Hydrostatic hydrostatic = hydrostaticMapper.selectOne(
                    new LambdaQueryWrapper<Hydrostatic>()
                            .eq(Hydrostatic::getCode,code)
                            .ge(Hydrostatic::getCreateTime, time)
                            .orderByAsc(Hydrostatic::getCreateTime)
                            .last("limit 1"));
            if(ObjectUtils.isNotEmpty(hydrostatic)){
                handleHydrostatic(hydrostatic);
                hydrostatic.setId(SnowFlakeUtil.getId());
                hydrostaticMapper.insert(hydrostatic);
            }
        }
    }
    @Scheduled(cron = "0 19 * * * ?")
    private void generateHydrostaticOld() throws ParseException {
        List<String> codeList = hydrostaticMapper.selectCodeList();
        for (String code:codeList){
            Date time = getOldTime();
            Map<String,Object> param = new HashMap<>();
            param.put("code",code);
            param.put("time",time);
            Hydrostatic hydrostatic = hydrostaticMapper.selectOneOld(param);
            if(ObjectUtils.isNotEmpty(hydrostatic)){
                handleHydrostatic(hydrostatic);
                hydrostatic.setId(SnowFlakeUtil.getId());
                hydrostaticMapper.insertOld(hydrostatic);
            }
        }
    }

    /**
     * 处理倾角仪数据
     */
    //@ScnitialDelay = 20 , fixedDelay = 3600 , timeUnit = TimeUnit.SECONDS)
    // 每小时执行一次（在整点过5分钟执行，避免整点高峰）
    @Scheduled(cron = "0 23 * * * ?")
    private void generateInclinator() throws ParseException {
        List<String> codeList = inclinatorMapper.selectCodeList();
        for (String code : codeList){
            Date time = getOldTime();
            Inclinator inclinator = inclinatorMapper.selectOne(
                    new LambdaQueryWrapper<Inclinator>()
                            .ge(Inclinator::getCreateTime,time)
                            .eq(Inclinator::getCode,code)
                            .orderByAsc(Inclinator::getCreateTime)
                            .last(" limit 1 ")
            );
            if(ObjectUtils.isNotEmpty(inclinator)){
                handleInclinator(inclinator);
                inclinator.setId(SnowFlakeUtil.getId());
                inclinatorMapper.insert(inclinator);
            }
        }
    }

    @Scheduled(cron = "0 23 * * * ?")
    private void generateInclinatorOld() throws ParseException {
        List<String> codeList = inclinatorMapper.selectCodeList();
        for (String code : codeList){
            Date time = getOldTime();
            Map<String,Object> param = new HashMap<>();
            param.put("code",code);
            param.put("time",time);

            Inclinator inclinator = inclinatorMapper.selectOneOld(param);
            if(ObjectUtils.isNotEmpty(inclinator)){
                handleInclinator(inclinator);
                inclinator.setId(SnowFlakeUtil.getId());
                inclinatorMapper.insertOld(inclinator);
            }
        }
    }

    private void handleInclinator(Inclinator inclinator) throws ParseException {
        Long time = System.currentTimeMillis();
        inclinator.setSendTimestamp(time);
        int increase = getIncrease();
        inclinator.setReceiveTimestamp(time+increase);
        inclinator.setConsumeTimestamp((long) increase);
        Date cDate = getCDate();
        inclinator.setReceiveTime(cDate);
        inclinator.setCreateTime(cDate);
    }

    private void handleHydrostatic(Hydrostatic hydrostatic) throws ParseException {
        Long time = System.currentTimeMillis();
        hydrostatic.setSendTimestamp(time);
        int increase = getIncrease();
        hydrostatic.setReceiveTimestamp(time+increase);
        hydrostatic.setConsumeTimestamp((long) increase);
        Date cDate = getCDate();
        hydrostatic.setReceiveTime(cDate);
        hydrostatic.setCreateTime(cDate);
    }

    private Date getCDate() throws ParseException {
        SimpleDateFormat sd1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:");
        SimpleDateFormat sd2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        int randomNumber = ThreadLocalRandom.current().nextInt(1, 59);
        String format = sd1.format(new Date()) + randomNumber;
        return sd2.parse(format);
    }

    private int getIncrease(){

        Random random = new Random();
        return random.nextInt(401) + 200;
    }

}
