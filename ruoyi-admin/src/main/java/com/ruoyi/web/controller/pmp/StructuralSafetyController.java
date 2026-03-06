package com.ruoyi.web.controller.pmp;

import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.pmp.domain.StructuralSafety;
import com.ruoyi.pmp.service.StructuralSafetyService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * @author lll
 * @date 2025/03/21
 */
@Validated
@RestController
@RequestMapping(value = "/system/safety")
@Api("结构安全")
public class StructuralSafetyController extends BaseController {

    @Autowired
    private StructuralSafetyService structuralSafetyService;


    @GetMapping(value = "/getInfoToWeb/{type}")
    @Anonymous
    public AjaxResult getInfoToWeb(@PathVariable Integer type) throws IOException {
        return structuralSafetyService.getInfoToWeb(type);
    }

    /**
     * 查询结构安全列表
     */

    @GetMapping("/list")
    public TableDataInfo list(StructuralSafety structuralSafety)
    {
        startPage();
        List<StructuralSafety> list = structuralSafetyService.selectStructuralSafetyList(structuralSafety);
        return getDataTable(list);
    }

    /**
     * 导出结构安全列表
     */

    @Log(title = "结构安全", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, StructuralSafety structuralSafety)
    {
        List<StructuralSafety> list = structuralSafetyService.selectStructuralSafetyList(structuralSafety);
        ExcelUtil<StructuralSafety> util = new ExcelUtil<StructuralSafety>(StructuralSafety.class);
        util.exportExcel(response, list, "结构安全数据");
    }

    /**
     * 获取结构安全详细信息
     */

    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(structuralSafetyService.selectStructuralSafetyById(id));
    }

    /**
     * 新增结构安全
     */

    @Log(title = "结构安全", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody StructuralSafety structuralSafety)
    {
        return toAjax(structuralSafetyService.insertStructuralSafety(structuralSafety));
    }

    /**
     * 修改结构安全
     */

    @Log(title = "结构安全", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody StructuralSafety structuralSafety)
    {
        return toAjax(structuralSafetyService.updateStructuralSafety(structuralSafety));
    }

    /**
     * 删除结构安全
     */

    @Log(title = "结构安全", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(structuralSafetyService.deleteStructuralSafetyByIds(ids));
    }

    @GetMapping(value = "/getSafetyFromEcharts/{type}")
    @Anonymous
    @Log(title = "结构安全echarts列表", businessType = BusinessType.DELETE)
    public AjaxResult getSafetyFromEcharts(@PathVariable Integer type) throws IOException {
        return structuralSafetyService.getSafetyFromEcharts(type);
    }

}
