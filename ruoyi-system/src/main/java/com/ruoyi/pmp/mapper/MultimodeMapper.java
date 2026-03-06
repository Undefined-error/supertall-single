package com.ruoyi.pmp.mapper;

import java.util.List;
import com.baomidou.mybatisplus.core.mapper.BaseMapper; //添加
import com.ruoyi.pmp.domain.Multimode;

/**
 * 多阶多模Mapper接口
 *
 * @author ruoyi
 * @date 2025-07-08
 */
public interface MultimodeMapper extends BaseMapper<Multimode> //修改
{
    /**
     * 查询多阶多模
     *
     * @param id 多阶多模主键
     * @return 多阶多模
     */
    public Multimode selectMultimodeById(String id);

    /**
     * 查询多阶多模列表
     *
     * @param multimode 多阶多模
     * @return 多阶多模集合
     */
    public List<Multimode> selectMultimodeList(Multimode multimode);

    /**
     * 新增多阶多模
     *
     * @param multimode 多阶多模
     * @return 结果
     */
    public int insertMultimode(Multimode multimode);

    /**
     * 修改多阶多模
     *
     * @param multimode 多阶多模
     * @return 结果
     */
    public int updateMultimode(Multimode multimode);

    /**
     * 删除多阶多模
     *
     * @param id 多阶多模主键
     * @return 结果
     */
    public int deleteMultimodeById(String id);

    /**
     * 批量删除多阶多模
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMultimodeByIds(String[] ids);
}