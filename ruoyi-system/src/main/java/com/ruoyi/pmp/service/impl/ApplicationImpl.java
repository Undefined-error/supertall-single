package com.ruoyi.pmp.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.f4b6a3.ulid.UlidCreator;
import com.google.gson.Gson;
import com.ruoyi.common.core.domain.entity.ApplicationEntity;
import com.ruoyi.pmp.domain.dto.ApplicationDto;
import com.ruoyi.pmp.domain.vo.ApplicationHistoryVersionVo;
import com.ruoyi.pmp.domain.vo.ApplicationVo;
import com.ruoyi.pmp.service.IApplicationService;
import com.ruoyi.system.mapper.ApplicationMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ApplicationImpl implements IApplicationService {


    @Autowired
    private ApplicationMapper applicationMapper;
//    @Autowired
//    private Hdfs hdfsService;
//    @Autowired
//    private IApplicationService applicationService;

//    @Resource
//    private SysUserMapper sysUserMapper;
//    @Resource
//    private OrganizationMapper organizationMapper;

    @Override
    public List<ApplicationEntity> queryList(String userId) {

        return applicationMapper.queryList();
//        SysUser sysUser = sysUserMapper.selectUserById(userId);
//        if (sysUser.getType().equals("admin")) {
//            return applicationMapper.queryList();
//        }else{
//            List<String> orgIds = organizationMapper.queryLowerIdAndSelf(sysUser.getOrganizationId());
//            List<ApplicationEntity> applicationEntities = applicationMapper.queryList();
//            List<ApplicationEntity> applications = applicationEntities.stream()
//                    .filter(applicationEntity -> {
//                        for (String orgId : orgIds) {
//                            SysUser sysUser1 = sysUserMapper.selectById(applicationEntity.getGenerated());
//                            if (sysUser1.getType().equals("admin") || sysUser1.getOrganizationId().equals(orgId)) {
//                                return true;
//                            }
//                        }
//                        return false;
//                    })
//                    .distinct()
//                    .collect(Collectors.toList());
//            return applications;
//
//        }

    }

    @Async
    public void uploadFileAsync(String directory, MultipartFile file) throws IOException {
//        boolean mkdir = hdfsService.mkdir(directory);
//        if (!mkdir) {
//            //
//        }
//        hdfsService.writeToHdfsByInputStream(directory + "/" + file.getOriginalFilename(), file.getInputStream());
    }

    @Transactional
    @Override
    public int insert(ApplicationEntity applicationEntity) {


        return applicationMapper.insertApplication(applicationEntity);
    }

    @Override
    public ApplicationVo queryAllDataById(String id) {
        ApplicationEntity applicationEntity = applicationMapper.selectById(id);
        ApplicationVo applicationVo = new ApplicationVo();
        BeanUtils.copyProperties(applicationEntity, applicationVo);

        String preApplication = applicationEntity.getPreApplication();
        if (StringUtils.hasText(preApplication) && !preApplication.equals("undefined")) {
            Gson gson = new Gson();
            String[] stringArray = gson.fromJson(preApplication, String[].class);
            List<String> list = Arrays.asList(stringArray);
            if (!CollectionUtils.isEmpty(list) ) {
                List<ApplicationEntity> preApplications = applicationMapper.selectBatchIds(list);
                List<HashMap<String, String>> maps = preApplications.stream()
                        .map(obj -> {
                            HashMap<String, String> map = new HashMap<>();
                            map.put("id", obj.getId());
                            map.put("name", obj.getName());
                            return map;

                        })
                        .collect(Collectors.toList());
                applicationVo.setPreApplications(maps);
            }
        }



        return applicationVo;
    }

    @Override
    public int update(ApplicationEntity applicationEntity) {

        return applicationMapper.updateApplication(applicationEntity);

    }

    @Override
    public ApplicationEntity queryById(String id) {
        return applicationMapper.selectById(id);
    }

    @Override
    public int updateVersionStatus(String id) {
        UpdateWrapper<ApplicationEntity> applicationEntityUpdateWrapper = new UpdateWrapper<>();
        applicationEntityUpdateWrapper.eq("id", id);
        UpdateWrapper<ApplicationEntity> versionStatus = applicationEntityUpdateWrapper.set("version_status", 0);
        return applicationMapper.update(null, applicationEntityUpdateWrapper);


    }

    @Transactional
    @Override
    public int updateVersion(ApplicationDto applicationDto, String X_REQUEST_ID) throws IOException {

            String file = UlidCreator.getMonotonicUlid().toString();
          //  hdfsService.writeToHdfsByInputStream(file, applicationDto.getFile().getInputStream());
            ApplicationEntity applicationEntity = new ApplicationEntity();
            BeanUtils.copyProperties(applicationDto, applicationEntity);
            applicationEntity.setId(UlidCreator.getMonotonicUlid().toString());
            applicationEntity.setGenerated(X_REQUEST_ID);

            applicationEntity.setFile(file);
            // 查询应用父版本
            ApplicationEntity parentApplication = queryById(applicationDto.getId());
            String parentVersion = parentApplication.getParentVersion();
            if (StringUtils.hasText(parentVersion)) {
                applicationEntity.setParentVersion(parentVersion);
            } else {
                applicationEntity.setParentVersion(applicationDto.getId());
            }
            applicationEntity.setCreatedTime(new Date());
            applicationEntity.setVersionStatus(1);
            MultipartFile logoImg = applicationDto.getLogo();
            if (logoImg != null && !logoImg.isEmpty()) {
                String logo = UlidCreator.getMonotonicUlid().toString();
          //      hdfsService.writeToHdfsByInputStream(logo, applicationDto.getLogo().getInputStream());
                applicationEntity.setLogo(logo);

            } else {
                applicationEntity.setLogo(parentApplication.getLogo());

            }
            // 更改前一版本的版本状态
            updateVersionStatus(applicationDto.getId());
            return insert(applicationEntity);

    }
    public Page<ApplicationHistoryVersionVo> queryHistoryVersion(String id, Page page) {
        ApplicationEntity application = applicationMapper.selectById(id);
        Long size = page.getSize();
        Long offset = (page.getCurrent() - 1) * page.getSize();
        String parentVersionId = application.getParentVersion();
        if (StringUtils.hasText(parentVersionId)) {
            List<ApplicationHistoryVersionVo> applicationHistoryVersionVos = applicationMapper.selectHistoryVersionPage(size, parentVersionId, offset);
            page.setRecords(applicationHistoryVersionVos);
            int total = applicationMapper.selectHistoryVersionCount(parentVersionId);
            page.setTotal(total);
        }
        return page;
    }
}
