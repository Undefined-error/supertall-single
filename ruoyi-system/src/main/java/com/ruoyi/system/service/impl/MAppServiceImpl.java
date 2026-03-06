package com.ruoyi.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.core.domain.entity.MApp;
import com.ruoyi.common.core.domain.entity.ReceiveData;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.common.utils.uuid.SnowFlakeUtil;
import com.ruoyi.pmp.domain.*;
import com.ruoyi.pmp.enums.*;
import com.ruoyi.pmp.mapper.*;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl; //添加
import com.ruoyi.system.mapper.MAppMapper;

import com.ruoyi.system.service.IMAppService;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.IdGenerator;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author ruoyi
 * @date 2024-11-04
 */
@Service
public class MAppServiceImpl extends ServiceImpl<MAppMapper, MApp> implements IMAppService //修改
{
    @Autowired
    private MAppMapper mAppMapper;

    @Autowired
    private StressometerMapper stressometerMapper;

    @Autowired
    private AlertInfoMapper alertInfoMapper;

    @Autowired
    private DeviceMapper deviceMapper;

    @Autowired
    private InclinatorMapper inclinatorMapper;

    @Autowired
    private HydrostaticMapper hydrostaticMapper;

    @Autowired
    private EnvironmentMapper environmentMapper;

    private static final int  splitLine  = 12;

    private static final Map<Integer,String> TABLE_NAME_MAP = new HashMap<>();

    static {
        //初始化 字段值对应表名
        TABLE_NAME_MAP.put(1,"inclinator");
        TABLE_NAME_MAP.put(2,"hydrostatic");
        TABLE_NAME_MAP.put(3,"stressometer");
    }
    /**
     * 查询【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public MApp selectMAppById(Long id)
    {
        return mAppMapper.selectMAppById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     *
     * @param mApp 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<MApp> selectMAppList(MApp mApp)
    {
        return mAppMapper.selectMAppList(mApp);
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param mApp 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertMApp(MApp mApp)
    {
                mApp.setCreateTime(DateUtils.getNowDate());
            return mAppMapper.insertMApp(mApp);
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param mApp 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateMApp(MApp mApp)
    {
                mApp.setUpdateTime(DateUtils.getNowDate());
        return mAppMapper.updateMApp(mApp);
    }

    /**
     * 批量删除【请填写功能名称】
     *
     * @param ids 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteMAppByIds(Long[] ids)
    {
        return mAppMapper.deleteMAppByIds(ids);
    }

    /**
     * 删除【请填写功能名称】信息
     *
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteMAppById(Long id)
    {
        return mAppMapper.deleteMAppById(id);
    }

    @Override
    public MApp selectMAppByAppId(String appId) {
        return mAppMapper.selectMAppByAppId(appId);
    }

    @Override
    @Transactional
    public void handleData(String params) {
        ReceiveData receiveData = parseReceiveData(params);
        Map<String, Object> data = receiveData.getData();
        Map<String, Object> tempMap = new HashMap<>();
        for (Map.Entry<String, Object> entry : data.entrySet()) {
            String lowerKey = entry.getKey().toLowerCase();
            tempMap.put(lowerKey, entry.getValue());
        }
        // 清空原Map并存入处理后的数据
        data.clear();
        data.putAll(tempMap);
//        if (data.containsKey(StressometerPropertyEnum.zx_sz1.getValue())
//                && data.containsKey(StressometerPropertyEnum.zx_sz2.getValue())
//                && data.containsKey(StressometerPropertyEnum.zx_sz3.getValue())
//                && data.containsKey(StressometerPropertyEnum.zx_sz4.getValue())) {
//            saveStressometer(data, receiveData);
//        }
////        }else if (data.containsKey(InclinatorPropertyEnum.Y.getValue()) &&
////                data.containsKey(InclinatorPropertyEnum.X.getValue()) &&
////                data.containsKey(InclinatorPropertyEnum.Z.getValue())){
////
////            //saveInclinator(data,receiveData);
////        }else if (data.containsKey(HydrostaticPropertyEnum.aisle1.getValue()) && data.containsKey(HydrostaticPropertyEnum.aisle2.getValue())
////                && data.containsKey(HydrostaticPropertyEnum.aisle3.getValue()) && data.containsKey(HydrostaticPropertyEnum.aisle4.getValue())){
////            //saveHydrostatic(data,receiveData);
////
//        else
        if (EnvironmentEnum.containsEnvironmentKey(data)){
           saveEnvironment(data,receiveData);
       }
    }

    private void saveEnvironment(Map<String, Object> data, ReceiveData receiveData) {
        Short c = 4;
        Device device = getDevice(receiveData.getDeviceId(),"气象环境监测仪",c);
        Environment environment = Environment.builder()
                .sr(data.get("sr")==null?null:Double.valueOf(data.get("sr").toString()))
                .o2(data.get("o2")==null?null:Double.valueOf(data.get("o2").toString()))
                .o3(data.get("o3")==null?null:Double.valueOf(data.get("o3").toString()))
                .no2(data.get("no2")==null?null:Double.valueOf(data.get("no2").toString()))
                .wd(data.get("wd")==null?null:Double.valueOf(data.get("wd").toString()))
                .ws(data.get("ws")==null?null:Double.valueOf(data.get("ws").toString()))
                .tp(data.get("tp")==null?null:Double.valueOf(data.get("tp").toString()))
                .hd(data.get("hd")==null?null:Double.valueOf(data.get("hd").toString()))
                .wv(data.get("wv")==null?null:Double.valueOf(data.get("wv").toString()))
                .ar(data.get("ar")==null?null:Double.valueOf(data.get("ar").toString()))
                .ur(data.get("ur")==null?null:Double.valueOf(data.get("ur").toString()))
                .ll(data.get("ll")==null?null:Double.valueOf(data.get("ll").toString()))
                .ap(data.get("ap")==null?null:Double.valueOf(data.get("ap").toString()))
                .id(SnowFlakeUtil.getId())
                .createTime(DateUtils.getNowDate())
                .deviceId(device.getId())
                .build();
        environmentMapper.insert(environment);
    }

    private void saveHydrostatic(Map<String, Object> data, ReceiveData receiveData) {
        Short c = 2;
        Device device = getDevice(receiveData.getDeviceId(),"压差静力水准仪",c);
        Hydrostatic hydrostatic = new Hydrostatic();

        hydrostatic.setAisle1(data.get(HydrostaticPropertyEnum.aisle1.getValue()) == null ? 0 : Float.parseFloat(data.get(HydrostaticPropertyEnum.aisle1.getValue()).toString()));
        hydrostatic.setAisle2(data.get(HydrostaticPropertyEnum.aisle2.getValue()) == null ? 0 : Float.parseFloat(data.get(HydrostaticPropertyEnum.aisle2.getValue()).toString()));
        hydrostatic.setAisle3(data.get(HydrostaticPropertyEnum.aisle3.getValue()) == null ? 0 : Float.parseFloat(data.get(HydrostaticPropertyEnum.aisle3.getValue()).toString()));
        hydrostatic.setAisle4(data.get(HydrostaticPropertyEnum.aisle4.getValue()) == null ? 0 : Float.parseFloat(data.get(HydrostaticPropertyEnum.aisle4.getValue()).toString()));
        hydrostatic.setAisle5(data.get(HydrostaticPropertyEnum.aisle5.getValue()) == null ? 0 : Float.parseFloat(data.get(HydrostaticPropertyEnum.aisle5.getValue()).toString()));
        hydrostatic.setAisle6(data.get(HydrostaticPropertyEnum.aisle6.getValue()) == null ? 0 : Float.parseFloat(data.get(HydrostaticPropertyEnum.aisle6.getValue()).toString()));
        hydrostatic.setAisle7(data.get(HydrostaticPropertyEnum.aisle7.getValue()) == null ? 0 : Float.parseFloat(data.get(HydrostaticPropertyEnum.aisle7.getValue()).toString()));
        hydrostatic.setAisle8(data.get(HydrostaticPropertyEnum.aisle8.getValue()) == null ? 0 : Float.parseFloat(data.get(HydrostaticPropertyEnum.aisle8.getValue()).toString()));
        hydrostatic.setAisle9(data.get(HydrostaticPropertyEnum.aisle9.getValue()) == null ? 0 : Float.parseFloat(data.get(HydrostaticPropertyEnum.aisle9.getValue()).toString()));
        hydrostatic.setAisle10(data.get(HydrostaticPropertyEnum.aisle10.getValue()) == null ? 0 : Float.parseFloat(data.get(HydrostaticPropertyEnum.aisle10.getValue()).toString()));
        Date date = new Date();
        hydrostatic.setCreateTime(date);
        hydrostatic.setReceiveTime(date);
        hydrostatic.setFloor(-3.0f);
        hydrostatic.setArea("东区");
        hydrostatic.setMansion("报业大厦");
        hydrostatic.setCode(device.getCode());
        //初始画默认
        hydrostatic.setAlertLevel(AlertLevelEnum.NORMAL.getValue());

        boolean flag = selectEnum(hydrostatic);
        if (flag){
            setHydrostaticAlertLevelValue(hydrostatic,getHydrostaticAlertLevelValue(hydrostatic.getAisle1(), HydrostaticTotalEnum.aisle1),"aisle1", hydrostatic.getAisle1());
            setHydrostaticAlertLevelValue(hydrostatic,getHydrostaticAlertLevelValue(hydrostatic.getAisle2(), HydrostaticTotalEnum.aisle2),"aisle2",hydrostatic.getAisle2());
            setHydrostaticAlertLevelValue(hydrostatic,getHydrostaticAlertLevelValue(hydrostatic.getAisle3(), HydrostaticTotalEnum.aisle3),"aisle3",hydrostatic.getAisle3());
            setHydrostaticAlertLevelValue(hydrostatic,getHydrostaticAlertLevelValue(hydrostatic.getAisle4(), HydrostaticTotalEnum.aisle4),"aisle4",hydrostatic.getAisle4());
            setHydrostaticAlertLevelValue(hydrostatic,getHydrostaticAlertLevelValue(hydrostatic.getAisle5(), HydrostaticTotalEnum.aisle5),"aisle5",hydrostatic.getAisle5());
            setHydrostaticAlertLevelValue(hydrostatic,getHydrostaticAlertLevelValue(hydrostatic.getAisle6(), HydrostaticTotalEnum.aisle6),"aisle6",hydrostatic.getAisle6());
            setHydrostaticAlertLevelValue(hydrostatic,getHydrostaticAlertLevelValue(hydrostatic.getAisle7(), HydrostaticTotalEnum.aisle7),"aisle7",hydrostatic.getAisle7());
            setHydrostaticAlertLevelValue(hydrostatic,getHydrostaticAlertLevelValue(hydrostatic.getAisle8(), HydrostaticTotalEnum.aisle8),"aisle8",hydrostatic.getAisle8());
            setHydrostaticAlertLevelValue(hydrostatic,getHydrostaticAlertLevelValue(hydrostatic.getAisle9(), HydrostaticTotalEnum.aisle9),"aisle9",hydrostatic.getAisle9());
            setHydrostaticAlertLevelValue(hydrostatic,getHydrostaticAlertLevelValue(hydrostatic.getAisle10(), HydrostaticTotalEnum.aisle10),"aisle10",hydrostatic.getAisle10());
        }else {
            setHydrostaticAlertLevelValue(hydrostatic,getHydrostaticAlertLevelValue(hydrostatic.getAisle1(), HydrostaticSenJlrEnum.aisle1),"aisle1", hydrostatic.getAisle1());
            setHydrostaticAlertLevelValue(hydrostatic,getHydrostaticAlertLevelValue(hydrostatic.getAisle2(), HydrostaticSenJlrEnum.aisle2),"aisle2",hydrostatic.getAisle2());
            setHydrostaticAlertLevelValue(hydrostatic,getHydrostaticAlertLevelValue(hydrostatic.getAisle3(), HydrostaticSenJlrEnum.aisle3),"aisle3",hydrostatic.getAisle3());
            setHydrostaticAlertLevelValue(hydrostatic,getHydrostaticAlertLevelValue(hydrostatic.getAisle4(), HydrostaticSenJlrEnum.aisle4),"aisle4",hydrostatic.getAisle4());
            setHydrostaticAlertLevelValue(hydrostatic,getHydrostaticAlertLevelValue(hydrostatic.getAisle5(), HydrostaticSenJlrEnum.aisle5),"aisle5",hydrostatic.getAisle5());
            setHydrostaticAlertLevelValue(hydrostatic,getHydrostaticAlertLevelValue(hydrostatic.getAisle6(), HydrostaticSenJlrEnum.aisle6),"aisle6",hydrostatic.getAisle6());
            setHydrostaticAlertLevelValue(hydrostatic,getHydrostaticAlertLevelValue(hydrostatic.getAisle7(), HydrostaticSenJlrEnum.aisle7),"aisle7",hydrostatic.getAisle7());
            setHydrostaticAlertLevelValue(hydrostatic,getHydrostaticAlertLevelValue(hydrostatic.getAisle8(), HydrostaticSenJlrEnum.aisle8),"aisle8",hydrostatic.getAisle8());
            setHydrostaticAlertLevelValue(hydrostatic,getHydrostaticAlertLevelValue(hydrostatic.getAisle9(), HydrostaticSenJlrEnum.aisle9),"aisle9",hydrostatic.getAisle9());
            setHydrostaticAlertLevelValue(hydrostatic,getHydrostaticAlertLevelValue(hydrostatic.getAisle10(), HydrostaticSenJlrEnum.aisle10),"aisle10",hydrostatic.getAisle10());
        }


        String alertValue = hydrostatic.getAlertValue();

        hydrostaticMapper.insertEntity(hydrostatic);

        Integer alertLevel = hydrostatic.getAlertLevel();
        if (alertLevel > AlertLevelEnum.NORMAL.getValue()){

            insertAlertInfo(hydrostatic.getId(), alertLevel, hydrostatic.getAlertAisle(),alertValue,device);
        }
    }

    private boolean selectEnum(Hydrostatic hydrostatic) {
        if (hydrostatic.getAisle1() > splitLine ){
            return true;
        }else if (hydrostatic.getAisle2() > splitLine ){
            return true;
        }else if (hydrostatic.getAisle3() > splitLine ){
            return true;
        }else if (hydrostatic.getAisle4() > splitLine ){
            return true;
        }else if (hydrostatic.getAisle5() > splitLine ){
            return true;
        }else if (hydrostatic.getAisle6() > splitLine ){
            return true;
        }else if (hydrostatic.getAisle7() > splitLine ){
            return true;
        }else if (hydrostatic.getAisle8() > splitLine ){
            return true;
        }else if (hydrostatic.getAisle9() > splitLine ){
            return true;
        }else if (hydrostatic.getAisle10() > splitLine ){
            return true;
        }
        return false;
    }

    private void saveInclinator(Map<String, Object> data, ReceiveData receiveData) {
        Short c = 1;
        Device device = getDevice(receiveData.getDeviceId(),"LRK-RG911高精度无线双轴倾角仪",c);
        Inclinator inclinator = new Inclinator();
        inclinator.setX(data.get(InclinatorPropertyEnum.X.getValue()) == null ? 0 : Float.parseFloat(data.get(InclinatorPropertyEnum.X.getValue()).toString()));
        inclinator.setY(data.get(InclinatorPropertyEnum.Y.getValue()) == null ? 0 : Float.parseFloat(data.get(InclinatorPropertyEnum.Y.getValue()).toString()));
        inclinator.setZ(data.get(InclinatorPropertyEnum.Z.getValue()) == null ? 0 : Float.parseFloat(data.get(InclinatorPropertyEnum.Z.getValue()).toString()));
        inclinator.setAlertLevel(AlertLevelEnum.NORMAL.getValue());

        setInclinatorAlertLevelValue(inclinator,getInclinatorAlertLevelValue(inclinator.getX(), InclinatorRangeEnum.X),"x", inclinator.getX());
        setInclinatorAlertLevelValue(inclinator,getInclinatorAlertLevelValue(inclinator.getY(), InclinatorRangeEnum.Y),"y", inclinator.getY());


        Date date = new Date();
        inclinator.setCreateTime(date);
        inclinator.setCode(device.getCode());
        inclinator.setAddress("NH");
        inclinator.setFloor(3.000f);
        inclinator.setReceiveTime(date);
        String alertValue = inclinator.getAlertValue();
        inclinatorMapper.insertEntity(inclinator);
        Integer alertLevel = inclinator.getAlertLevel();
        if (alertLevel > AlertLevelEnum.NORMAL.getValue()){
            //查询id最大的一条告警记录
            Inclinator inclinator1 = inclinatorMapper.selectIdMaxAlertLevel();
            insertAlertInfo(inclinator1.getId(), alertLevel, inclinator.getAlertAisle(),alertValue,device);
        }
    }

    private void saveStressometer(Map<String, Object> data,ReceiveData receiveData) {
        Short c = 3;
        Device device = getDevice(receiveData.getDeviceId(),"表贴应变计",c);

        Stressometer stressometer = new Stressometer();
        stressometer.setZxSz1(data.get(StressometerPropertyEnum.zx_sz1.getValue())==null? null: Float.parseFloat(data.get(StressometerPropertyEnum.zx_sz1.getValue()).toString()));
        stressometer.setZxSz2(data.get(StressometerPropertyEnum.zx_sz2.getValue())==null? null: Float.parseFloat(data.get(StressometerPropertyEnum.zx_sz2.getValue()).toString()));
        stressometer.setZxSz3(data.get(StressometerPropertyEnum.zx_sz3.getValue())==null? null: Float.parseFloat(data.get(StressometerPropertyEnum.zx_sz3.getValue()).toString()));
        stressometer.setZxSz4(data.get(StressometerPropertyEnum.zx_sz4.getValue())==null? null: Float.parseFloat(data.get(StressometerPropertyEnum.zx_sz4.getValue()).toString()));
        stressometer.setZxZz1(data.get(StressometerPropertyEnum.zx_zz1.getValue())==null? null: Float.parseFloat(data.get(StressometerPropertyEnum.zx_zz1.getValue()).toString()));
        stressometer.setZxZz2(data.get(StressometerPropertyEnum.zx_zz2.getValue())==null? null: Float.parseFloat(data.get(StressometerPropertyEnum.zx_zz2.getValue()).toString()));
        stressometer.setZxZz3(data.get(StressometerPropertyEnum.zx_zz3.getValue())==null? null: Float.parseFloat(data.get(StressometerPropertyEnum.zx_zz3.getValue()).toString()));
        stressometer.setZxZz4(data.get(StressometerPropertyEnum.zx_zz4.getValue())==null? null: Float.parseFloat(data.get(StressometerPropertyEnum.zx_zz4.getValue()).toString()));

        float pass1 =  0 ;
        float pass2 =  0 ;
        float pass3 =  0 ;

        stressometer.setPass1(pass1);
        stressometer.setPass2(pass2);
        stressometer.setPass3(pass3);
        //初始画默认
        stressometer.setAlertLevel(AlertLevelEnum.NORMAL.getValue());

        setStressometerAlertLevelValue(stressometer,getStressometerAlertLevelValue(pass1, StressometerEnum.pass1),"pass1",stressometer.getPass1());
        setStressometerAlertLevelValue(stressometer,getStressometerAlertLevelValue(pass2, StressometerEnum.pass2),"pass2",stressometer.getPass2());
        setStressometerAlertLevelValue(stressometer,getStressometerAlertLevelValue(pass3, StressometerEnum.pass3),"pass3",stressometer.getPass3());

        setStressometerAlertLevelValue(stressometer,getStressometerAlertLevelValue(stressometer.getZxSz1(), StressometerEnum.zx_sz1),"zxSz1",stressometer.getZxSz1());
        setStressometerAlertLevelValue(stressometer,getStressometerAlertLevelValue(stressometer.getZxSz2(), StressometerEnum.zx_sz2),"zxSz2",stressometer.getZxSz2());
        setStressometerAlertLevelValue(stressometer,getStressometerAlertLevelValue(stressometer.getZxSz3(), StressometerEnum.zx_sz3),"zxSz3",stressometer.getZxSz3());
        setStressometerAlertLevelValue(stressometer,getStressometerAlertLevelValue(stressometer.getZxSz4(), StressometerEnum.zx_sz4),"zxSz4",stressometer.getZxSz4());

        stressometer.setCode(device.getCode());
        Date date = new Date();
        stressometer.setCreateTime(date);
        stressometer.setReceiveTime(date);
        String alertValue = stressometer.getAlertValue();
        stressometerMapper.insertStressometer(stressometer);

        Integer alertLevel = stressometer.getAlertLevel();
        if (alertLevel > AlertLevelEnum.NORMAL.getValue()){
            insertAlertInfo(stressometer.getId(), alertLevel, stressometer.getAlertAisle(),alertValue,device);
        }
    }

    private Device getDevice(String code,String name,Short c) {
        Device device = deviceMapper.selectOne(new LambdaQueryWrapper<Device>().eq(Device::getCode, code));
        if (ObjectUtils.isEmpty(device)){
            device = new Device();
            device.setId(SnowFlakeUtil.getId());
            device.setCreateTime(DateUtils.getNowDate());
            device.setUpdateTime(DateUtils.getNowDate());
            device.setCode(code);
            device.setCategory(c);
            device.setName(name);
            device.setAddress("报业大厦");
            deviceMapper.insert(device);
        }
        return device;
    }

    public void insertAlertInfo(Long id, Integer alertLevel, String alertAisle, String alertValue, Device device){
        AlertInfo alertInfo = new AlertInfo();
        alertInfo.setAlertLevel(alertLevel);
        alertInfo.setAlertAisle(alertAisle);
        alertInfo.setDeviceName(device.getName());
        alertInfo.setCode(device.getCode());
        alertInfo.setAssociatedTableId(id);
        alertInfo.setAssociatedTableName(TABLE_NAME_MAP.get(Integer.valueOf(device.getCategory())));
        alertInfo.setDeviceType(Integer.valueOf(device.getCategory()));
        Date date = new Date();
        alertInfo.setCreateTime(date);
        alertInfo.setReceiveTime(date);
        alertInfo.setAlertValue(alertValue);
        alertInfo.setDeviceId(device.getId());
        alertInfoMapper.insertAlertInfo(alertInfo);
    }



    public void setHydrostaticAlertLevelValue(Hydrostatic hydrostatic, AlertLevelEnum alertLevelEnum,String property,float alertValue){
        if (alertLevelEnum.getValue() > AlertLevelEnum.NORMAL.getValue()){
            if (hydrostatic.getAlertLevel() == null || hydrostatic.getAlertLevel() == 0){
                hydrostatic.setAlertLevel(alertLevelEnum.getValue());
                hydrostatic.setAlertValue(alertValue+"");
            }else{
                Integer alertLevel = hydrostatic.getAlertLevel();
                if (alertLevel < alertLevelEnum.getValue()){
                    alertLevel = alertLevelEnum.getValue();
                    hydrostatic.setAlertValue(alertValue+"");
                }
                hydrostatic.setAlertLevel(alertLevel);
            }

            String alertAisle = hydrostatic.getAlertAisle();
            if (StringUtils.isNotBlank(alertAisle)){
                alertAisle += ","+property;
            }else {
                alertAisle = property;
            }
            hydrostatic.setAlertAisle(alertAisle);
        }
    }

    private void setInclinatorAlertLevelValue(Inclinator inclinator, AlertLevelEnum alertLevelEnum, String property,float alertValue) {
        if (alertLevelEnum.getValue() > AlertLevelEnum.NORMAL.getValue()){
            if (inclinator.getAlertLevel() == null || inclinator.getAlertLevel() ==0){
                inclinator.setAlertLevel(alertLevelEnum.getValue());
                inclinator.setAlertValue(alertValue+"");
            }else{
                Integer alertLevel = inclinator.getAlertLevel();
                if (alertLevel < alertLevelEnum.getValue()){
                    alertLevel = alertLevelEnum.getValue();
                    inclinator.setAlertValue(alertValue+"");
                }
                inclinator.setAlertLevel(alertLevel);
            }

            String alertAisle = inclinator.getAlertAisle();
            if (StringUtils.isNotBlank(alertAisle)){
                alertAisle += ","+property;
            }else {
                alertAisle = property;
            }
            inclinator.setAlertAisle(alertAisle);
        }
    }

    public void setStressometerAlertLevelValue(Stressometer stressometer, AlertLevelEnum alertLevelEnum, String property, float alertValue){
        if (alertLevelEnum.getValue() > AlertLevelEnum.NORMAL.getValue()){
            if (stressometer.getAlertLevel() == null || stressometer.getAlertLevel() ==0){
                stressometer.setAlertLevel(alertLevelEnum.getValue());
                stressometer.setAlertValue(alertValue+"");
            }else{
                Integer alertLevel = stressometer.getAlertLevel();
                if (alertLevel < alertLevelEnum.getValue()){
                    alertLevel = alertLevelEnum.getValue();
                    stressometer.setAlertValue(alertValue+"");
                }
                stressometer.setAlertLevel(alertLevel);
            }

            String alertAisle = stressometer.getAlertAisle();
            if (StringUtils.isNotBlank(alertAisle)){
                alertAisle += ","+property;
            }else {
                alertAisle = property;
            }
            stressometer.setAlertAisle(alertAisle);
        }
    }

    public static AlertLevelEnum getHydrostaticAlertLevelValue(float value, HydrostaticTotalEnum hydrostaticTotalEnum){
        if (value < hydrostaticTotalEnum.getMinValue()) {
            return AlertLevelEnum.NORMAL;
        }
        if ( value >= hydrostaticTotalEnum.getMinValue() && value < hydrostaticTotalEnum.getSection1() ){
            return AlertLevelEnum.NORMAL;
        }else if ( value >= hydrostaticTotalEnum.getSection1() && value < hydrostaticTotalEnum.getSection2() ){
            return AlertLevelEnum.YELLOW;
        }else if (value >= hydrostaticTotalEnum.getSection2() && value < hydrostaticTotalEnum.getSection3() ){
            return AlertLevelEnum.ORANGE;
        }else {
            return AlertLevelEnum.RED;
        }
    }


    public static AlertLevelEnum getHydrostaticAlertLevelValue(float value, HydrostaticSenJlrEnum hydrostaticSenJlrEnum){
        if (value < hydrostaticSenJlrEnum.getMinValue()) {
            return AlertLevelEnum.NORMAL;
        }
        if ( value >= hydrostaticSenJlrEnum.getMinValue() && value < hydrostaticSenJlrEnum.getSection1() ){
            return AlertLevelEnum.NORMAL;
        }else if ( value >= hydrostaticSenJlrEnum.getSection1() && value < hydrostaticSenJlrEnum.getSection2() ){
            return AlertLevelEnum.YELLOW;
        }else if (value >= hydrostaticSenJlrEnum.getSection2() && value < hydrostaticSenJlrEnum.getSection3() ){
            return AlertLevelEnum.ORANGE;
        }else {
            return AlertLevelEnum.RED;
        }
    }

    public static AlertLevelEnum getInclinatorAlertLevelValue(float value,InclinatorRangeEnum inclinatorRangeEnum){
        if (value < inclinatorRangeEnum.getMinValue()){
            return AlertLevelEnum.NORMAL;
        }
        if ( value >= inclinatorRangeEnum.getMinValue() && value < inclinatorRangeEnum.getSection1() ){
            return AlertLevelEnum.NORMAL;
        }else if ( value >= inclinatorRangeEnum.getSection1() && value < inclinatorRangeEnum.getSection2() ){
            return AlertLevelEnum.YELLOW;
        }else if (value >= inclinatorRangeEnum.getSection2() && value < inclinatorRangeEnum.getSection3() ){
            return AlertLevelEnum.ORANGE;
        }else {
            return AlertLevelEnum.RED;
        }
    }

    //负数比较
    public static AlertLevelEnum getStressometerAlertLevelValue(float value, StressometerEnum stressometerEnum){
        if (value > stressometerEnum.getMinValue()){
            return AlertLevelEnum.NORMAL;
        }
        if (  value > stressometerEnum.getSection1() && value <= stressometerEnum.getMinValue() ){
            return AlertLevelEnum.NORMAL;
        }else if ( value > stressometerEnum.getSection2() && value <= stressometerEnum.getSection1() ){
            return AlertLevelEnum.YELLOW;
        }else if (value > stressometerEnum.getSection3() && value <= stressometerEnum.getSection2() ){
            return AlertLevelEnum.ORANGE;
        }else {
            return AlertLevelEnum.RED;
        }
    }


    public static ReceiveData parseReceiveData(String str) {
        ReceiveData receiveData = new ReceiveData();
        Pattern pattern = Pattern.compile("deviceId=(.*?), type=(.*?), identifier=(.*?), data=(.*)}");
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            receiveData.setDeviceId(matcher.group(1));
            receiveData.setType(matcher.group(2));
            receiveData.setIdentifier(matcher.group(3));
            String dataStr = matcher.group(4);
            Map<String, Object> dataMap = new HashMap<>();
            Pattern dataPattern = Pattern.compile("(\\w+)=([^,}]+)");
            Matcher dataMatcher = dataPattern.matcher(dataStr);
            while (dataMatcher.find()) {
                dataMap.put(dataMatcher.group(1), dataMatcher.group(2));
            }
            receiveData.setData(dataMap);
        }
        return receiveData;
    }
}