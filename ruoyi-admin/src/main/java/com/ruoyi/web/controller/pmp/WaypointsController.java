package com.ruoyi.web.controller.pmp;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.utils.file.FileUploadUtils;
import com.ruoyi.pmp.domain.Waypoints;
import com.ruoyi.pmp.service.IWaypointsService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;

import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 无人机航点Controller
 * 
 * @author ruoyi
 * @date 2025-03-25
 */
@RestController
@RequestMapping("/system/waypoints")
public class WaypointsController extends BaseController
{
    @Autowired
    private IWaypointsService waypointsService;


    @GetMapping(value = "/getInfoToWeb")
    @Anonymous
    public AjaxResult getInfoToWeb() throws IOException {
        return waypointsService.getInfoToWeb();
    }


    /**
     * 查询无人机航点列表
     */
    @PreAuthorize("@ss.hasPermi('system:waypoints:list')")
    @GetMapping("/list")
    public TableDataInfo list(Waypoints waypoints)
    {
        startPage();
        List<Waypoints> list = waypointsService.selectWaypointsList(waypoints);
        return getDataTable(list);
    }

    @PostMapping("/uploadDjiPhotos")
    @Anonymous
    public AjaxResult uploadDjiPhotos(@RequestParam("files") MultipartFile[] files) {

        return AjaxResult.success(waypointsService.uploadDjiPhotos(files));
    }


    /**
     * 获取无人机航点详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:waypoints:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(waypointsService.selectWaypointsById(id));
    }

    /**
     * 新增无人机航点
     */
    @PreAuthorize("@ss.hasPermi('system:waypoints:add')")
    @Log(title = "无人机航点", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Waypoints waypoints)
    {
        return toAjax(waypointsService.insertWaypoints(waypoints));
    }

    /**
     * 修改无人机航点
     */
    @PreAuthorize("@ss.hasPermi('system:waypoints:edit')")
    @Log(title = "无人机航点", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Waypoints waypoints)
    {
        return toAjax(waypointsService.updateWaypoints(waypoints));
    }

    /**
     * 删除无人机航点
     */
    @PreAuthorize("@ss.hasPermi('system:waypoints:remove')")
    @Log(title = "无人机航点", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(waypointsService.deleteWaypointsByIds(ids));
    }
}
