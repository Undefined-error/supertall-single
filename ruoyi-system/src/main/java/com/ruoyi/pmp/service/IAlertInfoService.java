package com.ruoyi.pmp.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.pmp.domain.AlertInfo;

import java.util.List;


/**
 * 【请填写功能名称】Service接口
 * 
 * @author ruoyi
 * @date 2024-12-06
 */
public interface IAlertInfoService extends IService<AlertInfo>
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public AlertInfo selectAlertInfoById(Long id);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param alertInfo 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<AlertInfo> selectAlertInfoList(AlertInfo alertInfo);

    /**
     * 新增【请填写功能名称】
     * 
     * @param alertInfo 【请填写功能名称】
     * @return 结果
     */
    public int insertAlertInfo(AlertInfo alertInfo);

    /**
     * 修改【请填写功能名称】
     * 
     * @param alertInfo 【请填写功能名称】
     * @return 结果
     */
    public int updateAlertInfo(AlertInfo alertInfo);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteAlertInfoByIds(String[] ids);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteAlertInfoById(String id);
}
