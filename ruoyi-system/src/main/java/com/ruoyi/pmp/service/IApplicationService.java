package com.ruoyi.pmp.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.entity.ApplicationEntity;
import com.ruoyi.pmp.domain.dto.ApplicationDto;
import com.ruoyi.pmp.domain.vo.ApplicationHistoryVersionVo;
import com.ruoyi.pmp.domain.vo.ApplicationVo;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;


public interface IApplicationService {
    List<ApplicationEntity> queryList(String userId);


    void uploadFileAsync(String directory, MultipartFile file) throws IOException;

    int insert(ApplicationEntity applicationEntity);

    ApplicationVo queryAllDataById(String id);

    int update(ApplicationEntity applicationEntity);

    ApplicationEntity queryById(String id);

    int updateVersionStatus(String id);

    int updateVersion(ApplicationDto applicationDto, String xRequestId) throws IOException;

    IPage<ApplicationHistoryVersionVo> queryHistoryVersion(String id, Page page);
}
