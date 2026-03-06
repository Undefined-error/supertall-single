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
import com.ruoyi.pmp.domain.GreenDeviceLoadRate;
import com.ruoyi.pmp.service.IGreenDeviceLoadRateService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 绿色低碳设备负荷率Controller
 * 
 * @author ruoyi
 * @date 2025-08-25
 */
@RestController
@RequestMapping("/pmp/rate")
public class GreenDeviceLoadRateController extends BaseController
{
    @Autowired
    private IGreenDeviceLoadRateService greenDeviceLoadRateService;


    @GetMapping(value = "/getWebInfo/{projectId}")
    @Anonymous
    public AjaxResult getWebInfo(@PathVariable("projectId") Long projectId)
    {
        return greenDeviceLoadRateService.getWebInfo(projectId);
    }

    /**
     * 查询绿色低碳设备负荷率列表
     */
    @PreAuthorize("@ss.hasPermi('system:rate:list')")
    @GetMapping("/list")
    public TableDataInfo list(GreenDeviceLoadRate greenDeviceLoadRate)
    {
        startPage();
        List<GreenDeviceLoadRate> list = greenDeviceLoadRateService.selectGreenDeviceLoadRateList(greenDeviceLoadRate);
        return getDataTable(list);
    }

    /**
     * 导出绿色低碳设备负荷率列表
     */
    @PreAuthorize("@ss.hasPermi('system:rate:export')")
    @Log(title = "绿色低碳设备负荷率", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, GreenDeviceLoadRate greenDeviceLoadRate)
    {
        List<GreenDeviceLoadRate> list = greenDeviceLoadRateService.selectGreenDeviceLoadRateList(greenDeviceLoadRate);
        ExcelUtil<GreenDeviceLoadRate> util = new ExcelUtil<GreenDeviceLoadRate>(GreenDeviceLoadRate.class);
        util.exportExcel(response, list, "绿色低碳设备负荷率数据");
    }

    /**
     * 获取绿色低碳设备负荷率详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:rate:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(greenDeviceLoadRateService.selectGreenDeviceLoadRateById(id));
    }

    /**
     * 新增绿色低碳设备负荷率
     */
    @PreAuthorize("@ss.hasPermi('system:rate:add')")
    @Log(title = "绿色低碳设备负荷率", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody GreenDeviceLoadRate greenDeviceLoadRate)
    {
        return toAjax(greenDeviceLoadRateService.insertGreenDeviceLoadRate(greenDeviceLoadRate));
    }

    /**
     * 修改绿色低碳设备负荷率
     */
    @PreAuthorize("@ss.hasPermi('system:rate:edit')")
    @Log(title = "绿色低碳设备负荷率", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody GreenDeviceLoadRate greenDeviceLoadRate)
    {
        return toAjax(greenDeviceLoadRateService.updateGreenDeviceLoadRate(greenDeviceLoadRate));
    }

    /**
     * 删除绿色低碳设备负荷率
     */
    @PreAuthorize("@ss.hasPermi('system:rate:remove')")
    @Log(title = "绿色低碳设备负荷率", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(greenDeviceLoadRateService.deleteGreenDeviceLoadRateByIds(ids));
    }
}
