package com.ruoyi.web.controller.pmp;

import java.io.IOException;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.pmp.domain.ServiceVibrationMode;
import com.ruoyi.pmp.domain.vo.ServiceVibrationModeVo;
import com.ruoyi.pmp.service.IServiceVibrationModeService;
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

import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 长期服役振型Controller
 *
 * @author ruoyi
 * @date 2025-03-22
 */
@RestController
@RequestMapping("/system/mode")
public class ServiceVibrationModeController extends BaseController
{
    @Autowired
    private IServiceVibrationModeService serviceVibrationModeService;


    @GetMapping(value = "/getInfoToWeb/{stage}")
    @Anonymous
    public AjaxResult getInfoToWeb(@PathVariable Integer stage) throws IOException {
        return serviceVibrationModeService.getInfoToWeb(stage);
    }


    /**
     * 查询长期服役振型列表
     */
    @PreAuthorize("@ss.hasPermi('system:mode:list')")
    @GetMapping("/list")
    public TableDataInfo list(ServiceVibrationMode serviceVibrationMode)
    {
        startPage();
        List<ServiceVibrationMode> list = serviceVibrationModeService.selectServiceVibrationModeList(serviceVibrationMode);
        return getDataTable(list);
    }

    /**
     * 导出长期服役振型列表
     */
    @PreAuthorize("@ss.hasPermi('system:mode:export')")
    @Log(title = "长期服役振型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ServiceVibrationMode serviceVibrationMode)
    {
        List<ServiceVibrationMode> list = serviceVibrationModeService.selectServiceVibrationModeList(serviceVibrationMode);
        ExcelUtil<ServiceVibrationMode> util = new ExcelUtil<ServiceVibrationMode>(ServiceVibrationMode.class);
        util.exportExcel(response, list, "长期服役振型数据");
    }

    /**
     * 获取长期服役振型详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:mode:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(serviceVibrationModeService.selectServiceVibrationModeById(id));
    }

    /**
     * 新增长期服役振型
     */
    @PreAuthorize("@ss.hasPermi('system:mode:add')")
    @Log(title = "长期服役振型", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ServiceVibrationMode serviceVibrationMode)
    {
        return toAjax(serviceVibrationModeService.insertServiceVibrationMode(serviceVibrationMode));
    }

    /**
     * 修改长期服役振型
     */
    @PreAuthorize("@ss.hasPermi('system:mode:edit')")
    @Log(title = "长期服役振型", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ServiceVibrationMode serviceVibrationMode)
    {
        return toAjax(serviceVibrationModeService.updateServiceVibrationMode(serviceVibrationMode));
    }

    /**
     * 删除长期服役振型
     */
    @PreAuthorize("@ss.hasPermi('system:mode:remove')")
    @Log(title = "长期服役振型", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(serviceVibrationModeService.deleteServiceVibrationModeByIds(ids));
    }

    /**
     * 整合echarts数据
     * @return
     */
    @Anonymous
    @Log(title = "整合echarts数据", businessType = BusinessType.DELETE)
    @GetMapping("/getServiceVibrationModeEcharts")
    public AjaxResult getServiceVibrationModeEcharts()
    {

        //
       List<ServiceVibrationModeVo>  res= serviceVibrationModeService.getServiceVibrationModeEcharts();
        return AjaxResult.success(res);
    }
}
