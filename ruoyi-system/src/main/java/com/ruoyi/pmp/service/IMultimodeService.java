package com.ruoyi.pmp.service;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.pmp.domain.Multimode;
import org.springframework.web.multipart.MultipartFile;

/**
 * 多阶多模Service接口
 * 
 * @author ruoyi
 * @date 2025-07-08
 */
public interface IMultimodeService extends IService<Multimode>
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
     * 批量删除多阶多模
     * 
     * @param ids 需要删除的多阶多模主键集合
     * @return 结果
     */
    public int deleteMultimodeByIds(String[] ids);

    /**
     * 删除多阶多模信息
     * 
     * @param id 多阶多模主键
     * @return 结果
     */
    public int deleteMultimodeById(String id);

    AjaxResult importExcel(MultipartFile file, String type);

    AjaxResult getImportMsg();

    AjaxResult deleteMultimodeByType(String type);
}
