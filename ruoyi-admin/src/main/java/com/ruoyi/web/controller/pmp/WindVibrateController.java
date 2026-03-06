package com.ruoyi.web.controller.pmp;

import java.io.IOException;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.pmp.domain.WindVibrate;
import com.ruoyi.pmp.domain.vo.WindVibrateVo;
import com.ruoyi.pmp.service.IWindVibrateService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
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
 * 振动 风速风向Controller
 *
 * @author ruoyi
 * @date 2025-03-25
 */
@RestController
@RequestMapping("/system/vibrate")
@Validated
public class WindVibrateController extends BaseController
{
    @Autowired
    private IWindVibrateService windVibrateService;

    @GetMapping(value = "/getWindInfoToWeb")
    @Anonymous
    public AjaxResult getWindInfoToWeb() throws IOException {
        return windVibrateService.getWindInfoToWeb();
    }


    @GetMapping(value = "/getVibrateInfoToWeb")
    @Anonymous
    public AjaxResult getVibrateInfoToWeb() throws IOException {
        return windVibrateService.getVibrateInfoToWeb();
    }

    /**
     * 查询振动 风速风向列表
     */
    @PreAuthorize("@ss.hasPermi('system:vibrate:list')")
    @GetMapping("/list")
    public TableDataInfo list(WindVibrate windVibrate)
    {
        startPage();
        List<WindVibrate> list = windVibrateService.selectWindVibrateList(windVibrate);
        return getDataTable(list);
    }



    /**
     * 获取振动 风速风向详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:vibrate:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(windVibrateService.selectWindVibrateById(id));
    }

    /**
     * 新增振动 风速风向
     */
    @PreAuthorize("@ss.hasPermi('system:vibrate:add')")
    @Log(title = "振动 风速风向", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody @Validated WindVibrate windVibrate)
    {
        return toAjax(windVibrateService.insertWindVibrate(windVibrate));
    }

    /**
     * 修改振动 风速风向
     */
    @PreAuthorize("@ss.hasPermi('system:vibrate:edit')")
    @Log(title = "振动 风速风向", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WindVibrate windVibrate)
    {
        return toAjax(windVibrateService.updateWindVibrate(windVibrate));
    }

    /**
     * 删除振动 风速风向
     */
    @PreAuthorize("@ss.hasPermi('system:vibrate:remove')")
    @Log(title = "振动 风速风向", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(windVibrateService.deleteWindVibrateByIds(ids));
    }
    /**
     *  获取Echart数据
     */
    @GetMapping(value = "/getEchartData")
    @Anonymous
    public AjaxResult getEchartData(String projectId){
        List<WindVibrateVo> echartData = windVibrateService.getEchartData(StringUtils.isBlank(projectId)?null:Long.valueOf(projectId));
        return AjaxResult.success(echartData);
    }
}
