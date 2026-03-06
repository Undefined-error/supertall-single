package com.ruoyi.web.controller.pmp;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.annotation.Anonymous;
import org.apache.commons.lang3.StringUtils;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.pmp.domain.Multimode;
import com.ruoyi.pmp.service.IMultimodeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 多阶多模Controller
 * 
 * @author ruoyi
 * @date 2025-07-08
 */
@RestController
@RequestMapping("/pmp/multimode")
public class MultimodeController extends BaseController
{
    @Autowired
    private IMultimodeService multimodeService;


    @GetMapping("/downloadTemplate")
    @Anonymous
    public ResponseEntity<Resource> downloadTemplate(String type) throws Exception {
        // 从classpath加载资源
        if (StringUtils.isBlank(type)){
            throw new ServletException("模板类型未选择");
        }
        Resource resource = null;
        String encodedFileName = null;
        switch (type){
            case "1":
                resource = new ClassPathResource("moban/倾角仪模板.xlsx");
                encodedFileName = URLEncoder.encode("倾角仪模板.xlsx", "UTF-8");
                break;
            case "2":
                resource = new ClassPathResource("moban/水准仪模板.xlsx");
                encodedFileName = URLEncoder.encode("水准仪模板.xlsx", "UTF-8");
                break;
            case "3":
                resource = new ClassPathResource("moban/应力计模板.xlsx");
                encodedFileName = URLEncoder.encode("应力计模板.xlsx", "UTF-8");
                break;
        }
        // 兼容旧浏览器的编码方式


        String contentDisposition = "attachment; filename=\"" + encodedFileName + "\";" +
                "filename*=utf-8''" + encodedFileName;

        // 设置响应头
        return ResponseEntity.ok()
                .contentType(MediaType.valueOf("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        contentDisposition)
                .body(resource);
    }

    @PostMapping("/import")
    @Anonymous
    public AjaxResult importExcel(@RequestParam("file") MultipartFile file, @RequestParam("type") String type) {

        if (file.isEmpty()) {
            return AjaxResult.error("请上传文件");
        }
        if (!file.getOriginalFilename().endsWith(".xlsx")) {
            return AjaxResult.error("请上传格式为.xlsx的文件");
        }
        return multimodeService.importExcel(file,type);

    }

    @GetMapping("/getImportMsg")
    @Anonymous
    public AjaxResult getImportMsg() {

        return multimodeService.getImportMsg();

    }

    /**
     * 查询多阶多模列表
     */

    @GetMapping("/list")
    @Anonymous
    public TableDataInfo list(Multimode multimode)
    {
        startPage();
        List<Multimode> list = multimodeService.selectMultimodeList(multimode);
        return getDataTable(list);
    }

    /**
     * 导出多阶多模列表
     */

    @Log(title = "多阶多模", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Multimode multimode)
    {
        List<Multimode> list = multimodeService.selectMultimodeList(multimode);
        ExcelUtil<Multimode> util = new ExcelUtil<Multimode>(Multimode.class);
        util.exportExcel(response, list, "多阶多模数据");
    }

    /**
     * 获取多阶多模详细信息
     */

    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return success(multimodeService.selectMultimodeById(id));
    }

    /**
     * 新增多阶多模
     */

    @Log(title = "多阶多模", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Multimode multimode)
    {
        return toAjax(multimodeService.insertMultimode(multimode));
    }

    /**
     * 修改多阶多模
     */

    @Log(title = "多阶多模", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Multimode multimode)
    {
        return toAjax(multimodeService.updateMultimode(multimode));
    }

    /**
     * 删除多阶多模
     */

    @Log(title = "多阶多模", businessType = BusinessType.DELETE)
	@GetMapping("/remove")
    public AjaxResult remove(String category)
    {
        return multimodeService.deleteMultimodeByType(category);
    }
}
