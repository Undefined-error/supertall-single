package com.ruoyi.pmp.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.pmp.domain.StructuralSafety;

import java.util.List;

/**
 * @author lll
 * @date 2025/03/21
 */
public interface StructuralSafetyService extends IService<StructuralSafety> {

    AjaxResult getInfoToWeb(Integer type);


    /**
     * 查询结构安全
     *
     * @param id 结构安全主键
     * @return 结构安全
     */
    public StructuralSafety selectStructuralSafetyById(Long id);

    /**
     * 查询结构安全列表
     *
     * @param structuralSafety 结构安全
     * @return 结构安全集合
     */
    public List<StructuralSafety> selectStructuralSafetyList(StructuralSafety structuralSafety);

    /**
     * 新增结构安全
     *
     * @param structuralSafety 结构安全
     * @return 结果
     */
    public int insertStructuralSafety(StructuralSafety structuralSafety);

    /**
     * 修改结构安全
     *
     * @param structuralSafety 结构安全
     * @return 结果
     */
    public int updateStructuralSafety(StructuralSafety structuralSafety);

    /**
     * 批量删除结构安全
     *
     * @param ids 需要删除的结构安全主键集合
     * @return 结果
     */
    public int deleteStructuralSafetyByIds(Long[] ids);

    /**
     * 删除结构安全信息
     *
     * @param id 结构安全主键
     * @return 结果
     */
    public int deleteStructuralSafetyById(String id);

    AjaxResult getSafetyFromEcharts(Integer type);
}
