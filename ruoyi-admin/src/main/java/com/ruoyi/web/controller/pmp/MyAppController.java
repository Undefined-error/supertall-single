package com.ruoyi.web.controller.pmp;

import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.core.domain.entity.MApp;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.api.AppUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.utils.uuid.IdUtils;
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
import com.ruoyi.system.service.IMAppService;
import com.ruoyi.common.core.page.TableDataInfo;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 【请填写功能名称】Controller
 * 
 * @author ruoyi
 * @date 2024-11-04
 */
@RestController
@RequestMapping("/system/app")
public class MyAppController extends BaseController
{
    @Autowired
    private IMAppService mAppService;

    /**
     * 查询【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('system:app:list')")
    @GetMapping("/list")
    public TableDataInfo list(MApp mApp)
    {
        startPage();
        List<MApp> list = mAppService.selectMAppList(mApp);
        return getDataTable(list);
    }

    /**
     * 导出【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('system:app:export')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MApp mApp)
    {
        List<MApp> list = mAppService.selectMAppList(mApp);
        ExcelUtil<MApp> util = new ExcelUtil<MApp>(MApp.class);
        util.exportExcel(response, list, "【请填写功能名称】数据");
    }

    /**
     * 获取【请填写功能名称】详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:app:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(mAppService.selectMAppById(id));
    }

    /**
     * 新增【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('system:app:add')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MApp mApp) throws Exception {
        mApp.setCreateBy(SecurityUtils.getUsername());
        mApp.setUpdateBy(SecurityUtils.getUsername());
        mApp.setAppId(IdUtils.simpleUUID());
        Map<String, String> map = AppUtils.initKeyPair();
        mApp.setAppPublicSecret(map.get("publicKey"));
        mApp.setAppSecret(map.get("privateKey"));
        return toAjax(mAppService.insertMApp(mApp));
    }

    /**
     * 修改【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('system:app:edit')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MApp mApp)
    {
        mApp.setUpdateTime(new Date());
        mApp.setUpdateBy(SecurityUtils.getUsername());
        return toAjax(mAppService.updateMApp(mApp));
    }

    /**
     * 删除【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('system:app:remove')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(mAppService.deleteMAppByIds(ids));
    }
}
