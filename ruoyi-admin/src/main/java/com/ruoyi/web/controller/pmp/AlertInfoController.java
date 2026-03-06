package com.ruoyi.web.controller.pmp;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletResponse;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.pmp.domain.AlertInfo;
import com.ruoyi.pmp.domain.Device;
import com.ruoyi.pmp.domain.PmpRelationDevice;
import com.ruoyi.pmp.domain.Project;
import com.ruoyi.pmp.service.IAlertInfoService;
import com.ruoyi.pmp.service.IDeviceService;
import com.ruoyi.pmp.service.IPmpRelationDeviceService;
import com.ruoyi.pmp.service.IProjectService;
import com.ruoyi.validatedGroups.UpdateValidated;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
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
 * 【请填写功能名称】Controller
 * 
 * @author ruoyi
 * @date 2024-12-06
 */
@RestController
@RequestMapping("/alert/info")
public class AlertInfoController extends BaseController
{
    @Autowired
    private IAlertInfoService alertInfoService;

    @Autowired
    private IProjectService projectService;

    @Autowired
    private IPmpRelationDeviceService pmpRelationDeviceService;


    @Autowired
    private IDeviceService deviceService;

    /**
     * 查询【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('system:info:list')")
    @GetMapping("/list")
    public TableDataInfo list(AlertInfo alertInfo)
    {

        startPage();
        List<AlertInfo> list = alertInfoService.selectAlertInfoList(alertInfo);
        return getDataTable(list);
    }


    @GetMapping("/listAlertInfoByProjectId")
    public TableDataInfo listAlertInfoByProjectId()
    {

        Long userId = SecurityUtils.getUserId();

        List<Project> projectVo = projectService.list(Wrappers.lambdaQuery(Project.class).eq(Project::getKeeper, userId));

        if( projectVo == null ){
            return getDataTable(Collections.emptyList());
        }

        List<Long> ids = projectVo.stream().map(Project::getId).collect(Collectors.toList());
        List<PmpRelationDevice> pmpRelationDevices = pmpRelationDeviceService.list(Wrappers.<PmpRelationDevice>lambdaQuery().in(PmpRelationDevice::getProjectId, ids));
        if( pmpRelationDevices == null ){
            return getDataTable(Collections.emptyList());
        }

        List<Device> devices = deviceService.list(Wrappers.<Device>lambdaQuery().in(Device::getId, pmpRelationDevices.stream().map(PmpRelationDevice::getDeviceId).collect(Collectors.toList())));

        startPage();

        List<AlertInfo> list = alertInfoService.list(Wrappers.<AlertInfo>lambdaQuery()
                        .eq(AlertInfo::getStatus, 0)
                .in(AlertInfo::getCode, devices.stream().map(Device::getCode)
                        .collect(Collectors.toList())
                ).orderByDesc(AlertInfo::getReceiveTime));
       return getDataTable(list);

    }


    /**
     * 导出【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('system:info:export')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AlertInfo alertInfo)
    {
        List<AlertInfo> list = alertInfoService.selectAlertInfoList(alertInfo);
        ExcelUtil<AlertInfo> util = new ExcelUtil<AlertInfo>(AlertInfo.class);
        util.exportExcel(response, list, "【请填写功能名称】数据");
    }

    /**
     * 获取【请填写功能名称】详细信息
     */
    @GetMapping(value = "/queryById")
    public AjaxResult getInfo(Long id)
    {
        return success(alertInfoService.selectAlertInfoById(id));
    }

    /**
     * 新增【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('system:info:add')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.INSERT)
    @PostMapping(value = "/")
    public AjaxResult add(@RequestBody AlertInfo alertInfo)
    {
        return toAjax(alertInfoService.insertAlertInfo(alertInfo));
    }

    /**
     * 修改【请填写功能名称】
     */
    @Log(title = "【请填写功能名称】", businessType = BusinessType.UPDATE)
    @PutMapping(value = "/")
    public AjaxResult edit(@RequestBody @Validated(value = UpdateValidated.class) AlertInfo alertInfo, BindingResult result)
    {

        if(result.hasErrors()){
            return error(Objects.requireNonNull(result.getFieldError()).getDefaultMessage());
        }

        return toAjax(alertInfoService.updateAlertInfo(alertInfo));
    }

    /**
     * 删除【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('system:info:remove')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(alertInfoService.deleteAlertInfoByIds(ids));
    }


}
