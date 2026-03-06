package com.ruoyi.pmp.service;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.pmp.domain.Spaceborne;
import com.ruoyi.pmp.domain.vo.SpaceborneVo;

import java.util.List;


/**
 * 星载数据Service接口
 * 
 * @author ruoyi
 * @date 2025-03-24
 */
public interface ISpaceborneService 
{
    /**
     * 查询星载数据
     * 
     * @param id 星载数据主键
     * @return 星载数据
     */
    public Spaceborne selectSpaceborneById(Long id);

    /**
     * 查询星载数据列表
     * 
     * @param spaceborne 星载数据
     * @return 星载数据集合
     */
    public List<SpaceborneVo> selectSpaceborneList(Spaceborne spaceborne);

    /**
     * 新增星载数据
     * 
     * @param spaceborne 星载数据
     * @return 结果
     */
    public int insertSpaceborne(Spaceborne spaceborne);

    /**
     * 修改星载数据
     * 
     * @param spaceborne 星载数据
     * @return 结果
     */
    public int updateSpaceborne(Spaceborne spaceborne);

    /**
     * 批量删除星载数据
     * 
     * @param ids 需要删除的星载数据主键集合
     * @return 结果
     */
    public int deleteSpaceborneByIds(Long[] ids);

    /**
     * 删除星载数据信息
     * 
     * @param id 星载数据主键
     * @return 结果
     */
    public int deleteSpaceborneById(Long id);

    AjaxResult getInfoToWeb(Long projectId);
}
