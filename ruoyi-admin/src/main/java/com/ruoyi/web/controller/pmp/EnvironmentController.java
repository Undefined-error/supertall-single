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
import com.ruoyi.pmp.domain.Environment;
import com.ruoyi.pmp.service.IEnvironmentService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 环境实时数据表Controller
 * 
 * @author ruoyi
 * @date 2025-04-14
 */
@RestController
@RequestMapping("/system/environment")
public class EnvironmentController extends BaseController
{
    @Autowired
    private IEnvironmentService environmentService;


    /**
     * 获取web图表展示数据 风速 风向
     */
    @GetMapping("/getDataInfo/{projectId}")
    @Anonymous
    public AjaxResult getDataInfo(@PathVariable Long projectId)
    {
        return environmentService.getDataInfo(projectId);
    }


    /**
     * 查询环境实时数据表列表
     */
    @PreAuthorize("@ss.hasPermi('system:environment:list')")
    @GetMapping("/list")
    public TableDataInfo list(Environment environment)
    {
        startPage();
        List<Environment> list = environmentService.selectEnvironmentList(environment);
        return getDataTable(list);
    }

    /**
     * 导出环境实时数据表列表
     */
    @PreAuthorize("@ss.hasPermi('system:environment:export')")
    @Log(title = "环境实时数据表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Environment environment)
    {
        List<Environment> list = environmentService.selectEnvironmentList(environment);
        ExcelUtil<Environment> util = new ExcelUtil<Environment>(Environment.class);
        util.exportExcel(response, list, "环境实时数据表数据");
    }

    /**
     * 获取环境实时数据表详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:environment:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(environmentService.selectEnvironmentById(id));
    }

    /**
     * 新增环境实时数据表
     */
    @PreAuthorize("@ss.hasPermi('system:environment:add')")
    @Log(title = "环境实时数据表", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Environment environment)
    {
        return toAjax(environmentService.insertEnvironment(environment));
    }

    /**
     * 修改环境实时数据表
     */
    @PreAuthorize("@ss.hasPermi('system:environment:edit')")
    @Log(title = "环境实时数据表", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Environment environment)
    {
        return toAjax(environmentService.updateEnvironment(environment));
    }

    /**
     * 删除环境实时数据表
     */
    @PreAuthorize("@ss.hasPermi('system:environment:remove')")
    @Log(title = "环境实时数据表", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(environmentService.deleteEnvironmentByIds(ids));
    }
}
