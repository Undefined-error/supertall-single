package com.ruoyi.pmp.mapper;

import java.util.List;
import com.baomidou.mybatisplus.core.mapper.BaseMapper; //添加
import com.ruoyi.pmp.domain.AlertInfo;
import com.ruoyi.pmp.domain.vo.AlertInfoVo;


/**
 * 【请填写功能名称】Mapper接口
 *
 * @author ruoyi
 * @date 2024-12-06
 */
public interface AlertInfoMapper extends BaseMapper<AlertInfo> //修改
{
    /**
     * 查询【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public AlertInfoVo selectAlertInfoById(Long id);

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
     * 删除【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteAlertInfoById(String id);

    /**
     * 批量删除【请填写功能名称】
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAlertInfoByIds(String[] ids);
}