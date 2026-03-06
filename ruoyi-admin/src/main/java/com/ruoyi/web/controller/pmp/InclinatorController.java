package com.ruoyi.web.controller.pmp;

import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.pmp.domain.Hydrostatic;
import com.ruoyi.pmp.domain.Inclinator;
import com.ruoyi.pmp.service.IInclinatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/system/inclinator")
public class InclinatorController extends BaseController {

    @Autowired
    IInclinatorService  iInclinatorService ;
    //倾角仪

    /**
     * 查询静力水准仪数据列表（分页）
     */
    @GetMapping("/list")
    public TableDataInfo list(Inclinator inclinator)
    {
        startPage();
        List<Inclinator> list = iInclinatorService.selectHydrostaticList(inclinator);
        return getDataTable(list);
    }

    @GetMapping("/sales")
    @Anonymous
    public AjaxResult getSalesDistribution() {
        try {
            Map<String, Object> result = iInclinatorService.getNormalDistributionData();
            return AjaxResult.success(result);
        } catch (Exception e) {
            return AjaxResult.error( e.getMessage());
        }
    }

}
