package com.ruoyi.web.controller.pmp;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.annotation.Anonymous;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.pmp.domain.GreenCompare;
import com.ruoyi.pmp.service.IGreenCompareService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 绿色低碳数据对比Controller
 * 
 * @author ruoyi
 * @date 2025-08-25
 */
@RestController
@RequestMapping("/pmp/compare")
public class GreenCompareController extends BaseController
{
    @Autowired
    private IGreenCompareService greenCompareService;


    @GetMapping(value = "/getWebInfo/{projectId}")
    @Anonymous
    public AjaxResult getWebInfo(@PathVariable("projectId") Long projectId)
    {
        return greenCompareService.getWebInfo(projectId);
    }

    /**
     * 查询绿色低碳数据对比列表
     */
    @PreAuthorize("@ss.hasPermi('system:compare:list')")
    @GetMapping("/list")
    public TableDataInfo list(GreenCompare greenCompare)
    {
        startPage();
        List<GreenCompare> list = greenCompareService.selectGreenCompareList(greenCompare);
        return getDataTable(list);
    }

    /**
     * 导出绿色低碳数据对比列表
     */
    @PreAuthorize("@ss.hasPermi('system:compare:export')")
    @Log(title = "绿色低碳数据对比", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, GreenCompare greenCompare)
    {
        List<GreenCompare> list = greenCompareService.selectGreenCompareList(greenCompare);
        ExcelUtil<GreenCompare> util = new ExcelUtil<GreenCompare>(GreenCompare.class);
        util.exportExcel(response, list, "绿色低碳数据对比数据");
    }

    /**
     * 获取绿色低碳数据对比详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:compare:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(greenCompareService.selectGreenCompareById(id));
    }

    /**
     * 新增绿色低碳数据对比
     */
    @PreAuthorize("@ss.hasPermi('system:compare:add')")
    @Log(title = "绿色低碳数据对比", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody GreenCompare greenCompare)
    {
        return toAjax(greenCompareService.insertGreenCompare(greenCompare));
    }

    /**
     * 修改绿色低碳数据对比
     */
    @PreAuthorize("@ss.hasPermi('system:compare:edit')")
    @Log(title = "绿色低碳数据对比", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    public AjaxResult edit(@RequestBody GreenCompare greenCompare)
    {
        return toAjax(greenCompareService.updateGreenCompare(greenCompare));
    }

    /**
     * 删除绿色低碳数据对比
     */
    @PreAuthorize("@ss.hasPermi('system:compare:remove')")
    @Log(title = "绿色低碳数据对比", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(greenCompareService.deleteGreenCompareByIds(ids));
    }
}
