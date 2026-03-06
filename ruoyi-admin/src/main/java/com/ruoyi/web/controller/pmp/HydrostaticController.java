package com.ruoyi.web.controller.pmp;



import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.pmp.domain.Hydrostatic;
import com.ruoyi.pmp.service.IHydrostaticService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.ruoyi.common.utils.PageUtils.startPage;

@RestController
@RequestMapping("/system/hydrostatic")
public class HydrostaticController extends BaseController {

    @Autowired
    private IHydrostaticService hydrostaticService;

    /**
     * 查询静力水准仪数据列表（分页）
     */
    @GetMapping("/list")
    public TableDataInfo list(Hydrostatic hydrostatic)
    {
        startPage();
        List<Hydrostatic> list = hydrostaticService.selectHydrostaticList(hydrostatic);
       return getDataTable(list);
    }

    @GetMapping("/getThreeTypeList")
    public TableDataInfo getThreeTypeList(Hydrostatic hydrostatic)
    {
        startPage();
        List<Object> list = hydrostaticService.getThreeTypeList(hydrostatic);
        return getDataTable(list);
    }

}
