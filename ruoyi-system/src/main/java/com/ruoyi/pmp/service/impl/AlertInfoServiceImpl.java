package com.ruoyi.pmp.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.pmp.domain.AlertInfo;
import com.ruoyi.pmp.domain.vo.AlertInfoVo;
import com.ruoyi.pmp.mapper.AlertInfoMapper;
import com.ruoyi.pmp.service.IAlertInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl; //添加


/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author ruoyi
 * @date 2024-12-06
 */
@Service
public class AlertInfoServiceImpl extends ServiceImpl<AlertInfoMapper, AlertInfo> implements IAlertInfoService //修改
{
    @Autowired
    private AlertInfoMapper alertInfoMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public AlertInfoVo selectAlertInfoById(Long id)
    {
        return alertInfoMapper.selectAlertInfoById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     *
     * @param alertInfo 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<AlertInfo> selectAlertInfoList(AlertInfo alertInfo)
    {
        return alertInfoMapper.selectAlertInfoList(alertInfo);
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param alertInfo 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertAlertInfo(AlertInfo alertInfo)
    {
                alertInfo.setCreateTime(DateUtils.getNowDate());
            return alertInfoMapper.insertAlertInfo(alertInfo);
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param alertInfo 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateAlertInfo(AlertInfo alertInfo)
    {
        return alertInfoMapper.updateAlertInfo(alertInfo);
    }

    /**
     * 批量删除【请填写功能名称】
     *
     * @param ids 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteAlertInfoByIds(String[] ids)
    {
        return alertInfoMapper.deleteAlertInfoByIds(ids);
    }

    /**
     * 删除【请填写功能名称】信息
     *
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteAlertInfoById(String id)
    {
        return alertInfoMapper.deleteAlertInfoById(id);
    }
}