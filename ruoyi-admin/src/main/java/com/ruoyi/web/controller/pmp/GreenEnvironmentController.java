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
import com.ruoyi.pmp.domain.GreenEnvironment;
import com.ruoyi.pmp.service.IGreenEnvironmentService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 绿色低碳环境数据Controller
 * 
 * @author ruoyi
 * @date 2025-08-25
 */
@RestController
@RequestMapping("/pmp/environment")
public class GreenEnvironmentController extends BaseController
{
    @Autowired
    private IGreenEnvironmentService greenEnvironmentService;


    @GetMapping(value = "/getWebInfo/{projectId}")
    @Anonymous
    public AjaxResult getWebInfo(@PathVariable("projectId") Long projectId)
    {
        return greenEnvironmentService.getWebInfo(projectId);
    }


    /**
     * 查询绿色低碳环境数据列表
     */

    @GetMapping("/list")
    public TableDataInfo list(GreenEnvironment greenEnvironment)
    {
        startPage();
        List<GreenEnvironment> list = greenEnvironmentService.selectGreenEnvironmentList(greenEnvironment);
        return getDataTable(list);
    }

    /**
     * 导出绿色低碳环境数据列表
     */

    @Log(title = "绿色低碳环境数据", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, GreenEnvironment greenEnvironment)
    {
        List<GreenEnvironment> list = greenEnvironmentService.selectGreenEnvironmentList(greenEnvironment);
        ExcelUtil<GreenEnvironment> util = new ExcelUtil<GreenEnvironment>(GreenEnvironment.class);
        util.exportExcel(response, list, "绿色低碳环境数据数据");
    }

    /**
     * 获取绿色低碳环境数据详细信息
     */

    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(greenEnvironmentService.selectGreenEnvironmentById(id));
    }

    /**
     * 新增绿色低碳环境数据
     */

    @Log(title = "绿色低碳环境数据", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody GreenEnvironment greenEnvironment)
    {
        return toAjax(greenEnvironmentService.insertGreenEnvironment(greenEnvironment));
    }

    /**
     * 修改绿色低碳环境数据
     */

    @Log(title = "绿色低碳环境数据", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody GreenEnvironment greenEnvironment)
    {
        return toAjax(greenEnvironmentService.updateGreenEnvironment(greenEnvironment));
    }

    /**
     * 删除绿色低碳环境数据
     */

    @Log(title = "绿色低碳环境数据", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(greenEnvironmentService.deleteGreenEnvironmentByIds(ids));
    }
}
