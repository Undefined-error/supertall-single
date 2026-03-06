package com.ruoyi.web.controller.pmp;

import java.io.IOException;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.pmp.domain.Serviceability;
import com.ruoyi.pmp.domain.vo.ServiceabilityVo;
import com.ruoyi.pmp.service.IServiceabilityService;
import org.checkerframework.checker.units.qual.A;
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
 * 长期服役性Controller
 *
 * @author ruoyi
 * @date 2025-03-22
 */
@RestController
@RequestMapping("/system/serviceability")
public class ServiceabilityController extends BaseController
{
    @Autowired
    private IServiceabilityService serviceabilityService;



    @GetMapping(value = "/getInfoToWeb/{type}")
    @Anonymous
    public AjaxResult getInfoToWeb(@PathVariable Integer type) throws IOException {
        return serviceabilityService.getInfoToWeb(type);
    }

    @GetMapping(value = "/getServiceabilityEcharts")
    @Anonymous
    public AjaxResult getServiceabilityEcharts() throws IOException {
//        return  AjaxResult.success();

        List<ServiceabilityVo> serviceabilityEcharts = serviceabilityService.getServiceabilityEcharts();

        return AjaxResult.success(serviceabilityEcharts);
    }

    /**
     * 查询长期服役性列表
     */
    @PreAuthorize("@ss.hasPermi('system:serviceability:list')")
    @GetMapping("/list")
    public TableDataInfo list(Serviceability serviceability)
    {
        startPage();
        List<Serviceability> list = serviceabilityService.selectServiceabilityList(serviceability);
        return getDataTable(list);
    }

    /**
     * 导出长期服役性列表
     */
    @PreAuthorize("@ss.hasPermi('system:serviceability:export')")
    @Log(title = "长期服役性", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Serviceability serviceability)
    {
        List<Serviceability> list = serviceabilityService.selectServiceabilityList(serviceability);
        ExcelUtil<Serviceability> util = new ExcelUtil<Serviceability>(Serviceability.class);
        util.exportExcel(response, list, "长期服役性数据");
    }

    /**
     * 获取长期服役性详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:serviceability:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(serviceabilityService.selectServiceabilityById(id));
    }

    /**
     * 新增长期服役性
     */
    @PreAuthorize("@ss.hasPermi('system:serviceability:add')")
    @Log(title = "长期服役性", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Serviceability serviceability)
    {
        return toAjax(serviceabilityService.insertServiceability(serviceability));
    }

    /**
     * 修改长期服役性
     */
    @PreAuthorize("@ss.hasPermi('system:serviceability:edit')")
    @Log(title = "长期服役性", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Serviceability serviceability)
    {
        return toAjax(serviceabilityService.updateServiceability(serviceability));
    }

    /**
     * 删除长期服役性
     */
    @PreAuthorize("@ss.hasPermi('system:serviceability:remove')")
    @Log(title = "长期服役性", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(serviceabilityService.deleteServiceabilityByIds(ids));
    }
}
