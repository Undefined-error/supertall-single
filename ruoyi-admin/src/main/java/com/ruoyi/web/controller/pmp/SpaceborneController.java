package com.ruoyi.web.controller.pmp;

import java.io.IOException;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.pmp.domain.Spaceborne;
import com.ruoyi.pmp.domain.vo.SpaceborneVo;
import com.ruoyi.pmp.service.ISpaceborneService;
import org.apache.commons.lang3.StringUtils;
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
 * 星载数据Controller
 * 
 * @author ruoyi
 * @date 2025-03-24
 */
@RestController
@RequestMapping("/system/spaceborne")
public class SpaceborneController extends BaseController
{
    @Autowired
    private ISpaceborneService spaceborneService;



    @GetMapping(value = "/getInfoToWeb")
    @Anonymous
    public AjaxResult getInfoToWeb(String projectId) throws IOException {
        return spaceborneService.getInfoToWeb(StringUtils.isBlank(projectId)?null:Long.valueOf(projectId));
    }


    /**
     * 查询星载数据列表
     */
    @PreAuthorize("@ss.hasPermi('system:spaceborne:list')")
    @GetMapping("/list")
    public TableDataInfo list(Spaceborne spaceborne)
    {
        startPage();
        List<SpaceborneVo> list = spaceborneService.selectSpaceborneList(spaceborne);
        return getDataTable(list);
    }


    /**
     * 获取星载数据详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:spaceborne:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(spaceborneService.selectSpaceborneById(id));
    }

    /**
     * 新增星载数据
     */
    @PreAuthorize("@ss.hasPermi('system:spaceborne:add')")
    @Log(title = "星载数据", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Spaceborne spaceborne)
    {
        return toAjax(spaceborneService.insertSpaceborne(spaceborne));
    }

    /**
     * 修改星载数据
     */
    @PreAuthorize("@ss.hasPermi('system:spaceborne:edit')")
    @Log(title = "星载数据", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Spaceborne spaceborne)
    {
        return toAjax(spaceborneService.updateSpaceborne(spaceborne));
    }

    /**
     * 删除星载数据
     */
    @PreAuthorize("@ss.hasPermi('system:spaceborne:remove')")
    @Log(title = "星载数据", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(spaceborneService.deleteSpaceborneByIds(ids));
    }
}
