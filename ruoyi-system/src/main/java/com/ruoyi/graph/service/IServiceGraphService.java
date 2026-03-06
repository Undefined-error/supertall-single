package com.ruoyi.graph.service;

import com.ruoyi.graph.vo.ImportResultVo;
import org.springframework.web.multipart.MultipartFile;


public interface IServiceGraphService {

    /**
     * 解析 csv 文件
     * @param file
     * @return
     */
    ImportResultVo  importCsv(MultipartFile file);

}
