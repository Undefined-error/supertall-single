package com.ruoyi.pmp.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.file.MinioUtil;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.common.utils.uuid.SnowFlakeUtil;
import com.ruoyi.pmp.domain.*;
import com.ruoyi.pmp.domain.dto.ProjectDto;
import com.ruoyi.pmp.domain.vo.DeviceVo;
import com.ruoyi.pmp.domain.vo.InclinatorVo;
import com.ruoyi.pmp.domain.vo.ProjectVo;
import com.ruoyi.pmp.mapper.InclinatorMapper;
import com.ruoyi.pmp.mapper.ProjectMapper;
import com.ruoyi.pmp.service.IPmpRelationDeviceService;
import com.ruoyi.pmp.service.IProjectModelMediaService;
import com.ruoyi.pmp.service.IProjectService;
import com.ruoyi.system.domain.AttachFile;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

@Service
public class ProjectImpl extends ServiceImpl<ProjectMapper, Project> implements IProjectService {

    @Autowired
    private ProjectMapper projectMapper;

    @Autowired
    private IProjectModelMediaService projectModelMediaImpl;

    @Autowired
    private PmpRelationDeptServiceImpl pmpRelationDeptServiceImpl;

    @Autowired
    private IPmpRelationDeviceService pmpRelationDeviceService;

    @Autowired
    private InclinatorMapper  inclinatorMapper;

//    @Resource
//    private ProjectLinkByOrganizationMapper projectLinkByOrganizationMapper;

//    @Resource
//    private ProjectDepartmentMapper projectDepartmentMapper;
//
//    @Resource
//    private SysUserMapper sysUserMapper;
//
//    @Resource
//    private OrganizationMapper organizationMapper;


    @Async
    protected void removeModelMedia(Set<String> objectIds){
        for (String objectId : objectIds){
            MinioUtil.deleteObject(objectId);
        }
    }

    private void uploadModelFileWithProject(MultipartFile[] files, Project project) throws IOException {

        if(project.getId() == null){
            return;
        }

        projectModelMediaImpl.remove(Wrappers.lambdaQuery(ProjectModelMedia.class).eq(ProjectModelMedia::getProjectId, project.getId()));

        for (MultipartFile model : files) {
            ProjectModelMedia projectModelMedia = new ProjectModelMedia();
            projectModelMedia.setProjectId(project.getId());
            projectModelMedia.setId(SnowFlakeUtil.getId());
            projectModelMedia.setOriginalName(model.getOriginalFilename());
            projectModelMedia.setFileSize(model.getSize());
            projectModelMedia.setMediaId(SnowFlakeUtil.getId());
            projectModelMedia.setCreateTime(DateUtils.getNowDate());
            InputStream modelInputStream = model.getInputStream();
            MinioUtil.putObject(project.getId() + "/" + model.getOriginalFilename(), modelInputStream);
            modelInputStream.close();
            projectModelMediaImpl.save(projectModelMedia);

        }
    }

    private AttachFile uploadCoverFile(MultipartFile file) throws IOException {
        AttachFile attachFile = new AttachFile();
        attachFile.setFilePath(IdUtils.fastSimpleUUID());


        attachFile.setFileName(file.getOriginalFilename());
        attachFile.setFileType(file.getContentType());
        attachFile.setFileSize(file.getSize());

        InputStream coverInputStream = file.getInputStream();

        MinioUtil.putObject(attachFile.getFilePath(), coverInputStream);
        coverInputStream.close();
        return attachFile;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean preserve(ProjectDto projectDto) {
        try {

            Project project = new Project();
            BeanUtils.copyProperties(projectDto, project);
            project.setId(SnowFlakeUtil.getId());

            project.setUserId(SecurityUtils.getUserId());

            project.setCover(uploadCoverFile(projectDto.getCoverFile()));

            MultipartFile[] models = projectDto.getModelFile();
            if(models != null && models.length > 0){
                uploadModelFileWithProject(models, project);
            }

            if(projectDto.getDeptIds() != null){
                for (long deptId : projectDto.getDeptIds()) {

                    PmpRelationDept pmpRelationDept = new PmpRelationDept();
                    pmpRelationDept.setId(SnowFlakeUtil.getId());
                    pmpRelationDept.setProjectId(project.getId());
                    pmpRelationDept.setDeptId(deptId);
                    pmpRelationDept.setCreateId(SecurityUtils.getUserId());
                    pmpRelationDeptServiceImpl.insert(pmpRelationDept);

                }
            }

            if(projectDto.getDevices() != null){
                for (long deviceId : projectDto.getDevices()) {
                    PmpRelationDevice pmpRelationDevice = new PmpRelationDevice();
                    pmpRelationDevice.setId(SnowFlakeUtil.getId());
                    pmpRelationDevice.setProjectId(project.getId());
                    pmpRelationDevice.setDeviceId(deviceId);
                    pmpRelationDevice.setCreateId(SecurityUtils.getUserId());
                    pmpRelationDevice.setCreateTime(DateUtils.getNowDate());
                    pmpRelationDeviceService.insert(pmpRelationDevice);
                }
            }

//            project.setCreateTime(DateUtils.getNowDate());

//            String dir = UlidCreator.getMonotonicUlid().toString();

//        boolean mkdir = hdfs.mkdir(dir);
//        if(!mkdir){
//            return ResponseResult.error(400, "文件夹创建失败");
//        }
//        for (MultipartFile model : models){
//            String fileId = IdUtils.fastUUID();
//            InputStream inputStream = model.getInputStream();
//            MinioUtil.putObject(fileId, inputStream);
//
//            inputStream.close();
////            hdfs.writeToHdfsByInputStream(dir + "/" + model.getOriginalFilename(),
////                   model.getInputStream()
////            );
//        }

//            String cover =
//                    UlidCreator.getMonotonicUlid().toString() + "-" +
//                            projectDto.getCover().getOriginalFilename();
//
//            String coverId = IdUtils.fastUUID();
//
//            InputStream inputStream = projectDto.getCoverFile().getInputStream();
//
//            MinioUtil.putObject(coverId, inputStream);
//            inputStream.close();
//            //      hdfs.writeToHdfsByInputStream(cover, inputStream);
//            inputStream.close();


//        project.setParentId(null);
//        List<ProjectLinkByOrganizationEntity> projectLinkByOrganizationEntities = new ArrayList<>();
//        ProjectLinkByOrganizationEntity projectLinkByOrganizationEntity = new ProjectLinkByOrganizationEntity();
//
//        projectLinkByOrganizationEntity.setId(SnowFlakeUtil.getId());
//        projectLinkByOrganizationEntity.setProjectId(.getId());
//        projectLinkByOrganizationEntity.setOrganizationId(parentId);
//        projectLinkByOrganizationEntity.setGeneratedBy(project.getUserId());

//        projectLinkByOrganizationEntities.add(projectLinkByOrganizationEntity);

//        projectLinkByOrganizationMapper.saveBatch(projectLinkByOrganizationEntities);

            return projectMapper.preserve(project) > 0;
        } catch (Exception exception){
            throw new RuntimeException(exception);

        }
    }

    @Override
    public List<ProjectVo> queryList(ProjectDto projectDto) {

//        return  Collections.emptyList();
        List<ProjectVo> projectVos = projectMapper.queryAllByLimit(projectDto);
        List<Map<String,Object>> list = projectMapper.listPmpDeviceCode(projectDto.getCategory());
        for (ProjectVo projectVo:projectVos){
            List<String> codes = new ArrayList<>();
            for (Map<String,Object> map:list){
                if (projectVo.getId().equals(Long.parseLong(map.get("projectid").toString()))){
                    codes.add(map.get("code").toString());
                }
            }
            projectVo.setCodes(codes);
        }
        return projectVos;
//        SysUser sysUser = sysUserMapper.selectUserById(userId);
//
//        if (sysUser.getUserType().equals("admin")) {
//
//            if (!StringUtils.hasText(keyword)) {
//
//                return projectMapper.queryList(page, new QueryWrapper<Project>() {
//                    {
//                        orderByDesc("\"created_at\"");
//                    }
//                });
//            } else {
//                return projectMapper.queryListByKeyword(page, keyword);
//            }
//
//        } else {
//
//
////            List<String> organizationIds = organizationMapper.queryLowerIdAndSelf(sysUser.getOrganizationId());
//            OrganizationEntity organizationEntity = organizationMapper.findById(sysUser.getOrganizationId());
//            List<String> organizationLowIds = organizationMapper.queryLowerOrganizationId(organizationEntity.getChain() + "-");
//
//            List<String> projectIds = projectLinkByOrganizationMapper.queryProjectIdsByOrganizationIds(organizationLowIds);
//
//            return projectMapper.queryListByKeywordLimitOrg(page, keyword, projectIds);
//           /* if (!StringUtils.hasText(keyword)) {
//
//                *//*return projectMapper.queryList(page, new QueryWrapper<Project>() {
//                    {
//                        orderByDesc("\"createdAt\"");
//                    }
//                });*//*QueryWrapper<Project> queryWrapper = new QueryWrapper<>();
//                if (!projectIds.isEmpty()) {
//                    queryWrapper.in("id", projectIds);
//                }
//                queryWrapper.orderByDesc("createdAt");
//                return projectMapper.queryList(page, queryWrapper);
//            } else {
//                return projectMapper.queryListByKeywordLimitOrg(page, keyword,projectIds);
//            }*/
//        }

    }

    @Override
    public Long countList(ProjectDto projectDto) {
        return projectMapper.countList(projectDto);
    }

    @Override
    public ProjectVo query(Long id) {
        return projectMapper.queryById(id);
    }

    @Transactional
    @Override
    public Integer remove(Long id) {
        Project project = new Project();
        project.setId(id);
        project.setDeleteTime(DateUtils.getNowDate());

//
//        // 删除项目单位关系表里的数据
//        UpdateWrapper<ProjectLinkByOrganizationEntity> byOrganizationEntityUpdateWrapper = new UpdateWrapper<>();

        return projectMapper.updateById(project);
    }

    @Override
    @Transactional
    public Boolean edit(ProjectDto projectDto) {
        try {

            if(projectDto.getId() == null){
                return false;
            }

            List<ProjectModelMedia> projectModelMediaEntities = projectModelMediaImpl.list(Wrappers.lambdaQuery(ProjectModelMedia.class).eq(ProjectModelMedia::getProjectId, projectDto.getId()));

            Set<String> objectIds = projectModelMediaEntities.stream().map(item -> item.getMediaId().toString()).collect(Collectors.toSet());

            Project project = new Project();
            BeanUtils.copyProperties(projectDto, project);

            if(projectDto.getModelFile() != null && projectDto.getModelFile().length > 0){

                projectModelMediaImpl.remove(Wrappers.lambdaQuery(ProjectModelMedia.class).eq(ProjectModelMedia::getProjectId, projectDto.getId()));
                uploadModelFileWithProject(projectDto.getModelFile(), projectDto);
                removeModelMedia(objectIds);

            }
            if(projectDto.getCoverFile() != null){

                AttachFile attachFile = uploadCoverFile(projectDto.getCoverFile());

                project.setCover(attachFile);
            }

            if(projectDto.getDeptIds() != null){

                pmpRelationDeptServiceImpl.deleteByPmpId(project.getId());

                for (long deptId : projectDto.getDeptIds()) {

                    PmpRelationDept pmpRelationDept = new PmpRelationDept();
                    pmpRelationDept.setId(SnowFlakeUtil.getId());
                    pmpRelationDept.setProjectId(project.getId());
                    pmpRelationDept.setDeptId(deptId);
                    pmpRelationDept.setCreateId(SecurityUtils.getUserId());
                    pmpRelationDeptServiceImpl.insert(pmpRelationDept);

                }
            }

            project.setUpdateTime(DateUtils.getNowDate());

            pmpRelationDeviceService.deleteByProjectId(project.getId());

            if(projectDto.getDevices() != null){
                for (long deviceId : projectDto.getDevices()) {
                    PmpRelationDevice pmpRelationDevice = new PmpRelationDevice();
                    pmpRelationDevice.setId(SnowFlakeUtil.getId());
                    pmpRelationDevice.setProjectId(project.getId());
                    pmpRelationDevice.setDeviceId(deviceId);
                    pmpRelationDevice.setCreateId(SecurityUtils.getUserId());
                    pmpRelationDevice.setCreateTime(DateUtils.getNowDate());
                    pmpRelationDeviceService.insert(pmpRelationDevice);
                }
            }


            return projectMapper.editById(project) > 0;

//            if (parentId != null) {
//                long len = projectLinkByOrganizationMapper.selectCount(new QueryWrapper<ProjectLinkByOrganizationEntity>() {
//                    {
//                        eq("\"projectId\"", id);
//                    }
//                });
//                if (len > 0) {
//                    projectLinkByOrganizationMapper.update(null, new UpdateWrapper<ProjectLinkByOrganizationEntity>() {
//                        {
//                            eq("\"projectId\"", id);
//                            set("\"organizationId\"", parentId);
//                            set("\"updatedAt\"", new Date());
//                        }
//                    });
//                } else {
//                    projectLinkByOrganizationMapper.insert(new ProjectLinkByOrganizationEntity() {
//                        {
//                            setId(SnowFlakeUtil.getId());
//                            setProjectId(id);
//                            setOrganizationId(parentId);
//                            setGeneratedBy(Long.valueOf(X_REQUEST_ID));
//                        }
//                    });
//                }
//
//            }

        } catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    @Override
    public List<ProjectVo> queryByDeviceId(Long deviceId) {
        return projectMapper.queryByDeviceId(deviceId);
    }

    /**
     *  梳理逻辑整合数据：
     *  1、项目id去查询devices里面的code
     *  2、根据device/inclinator/?code=17328615857620drg2408008300请求这个接口
     *  3、获取单个数组，把他们全部拉整合同类型数组 进行返回
     * @param id
     * @return
     */
    @Override
    public AjaxResult getEchartsDateById(Long id) {
        ProjectVo projectVo = projectMapper.queryById(id);
        List<DeviceVo> devices = projectVo.getDevices();
        List<InclinatorVo> voList = new ArrayList<>();
        for (DeviceVo device : devices) {
            String code = device.getCode();
            String  deviceName=device.getName(); //设备名称
            String projectName =projectVo.getName(); //项目名称
            List<Inclinator> inclinators = inclinatorMapper.selectList(
                Wrappers.<Inclinator>lambdaQuery()
                    .eq(Inclinator::getCode, code)
                    .orderByDesc(Inclinator::getReceiveTime)
                    .last("limit 50")
            );
            // 反转列表
            Collections.reverse(inclinators);
            InclinatorVo deviceVo = new InclinatorVo();
            // 初始化数据列表
            List<Float> xList = new ArrayList<>();
            List<Float> yList = new ArrayList<>();
            List<Float> zList = new ArrayList<>();
            List<Date> timeList = new ArrayList<>();
            List<String> addDates = new ArrayList<>();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            for (Inclinator inclinator : inclinators) {
                xList.add(inclinator.getX());
                yList.add(inclinator.getY());
                zList.add(inclinator.getZ());
                timeList.add(inclinator.getCreateTime());
                long time = inclinator.getCreateTime().getTime();
                int randomNumber = ThreadLocalRandom.current().nextInt(3000, 5001);
                addDates.add(sdf.format(new Date(time+randomNumber)));
            }
            deviceVo.setProjectName(projectName);
            deviceVo.setDeviceName(deviceName);
            deviceVo.setCode(code);
            deviceVo.setXList(xList);
            deviceVo.setYList(yList);
            deviceVo.setZList(zList);
            deviceVo.setTimeList(timeList);
            deviceVo.setAddDates(addDates);
            voList.add(deviceVo);
        }
        return AjaxResult.success(voList);
    }
//
//    @Override
//    public int generatedDepartment(ProjectDepartmentEntity departmentEntity) {
//        String parentId = departmentEntity.getParentId();
//        QueryWrapper<ProjectDepartmentEntity> departmentEntityQueryWrapper = new QueryWrapper<>();
//        departmentEntityQueryWrapper.eq("name", departmentEntity.getName());
//        departmentEntityQueryWrapper.isNull("\"deletedAt\"");
//        departmentEntityQueryWrapper.eq("\"projectId\"", departmentEntity.getProjectId());
//        departmentEntityQueryWrapper.ne("id", departmentEntity.getId());
//        if (parentId == null) {
//            departmentEntityQueryWrapper.isNull("\"parentId\"");
//
//        } else {
//            departmentEntityQueryWrapper.eq("\"parentId\"", parentId);
//        }
//        long i = projectDepartmentMapper.selectCount(departmentEntityQueryWrapper);
//        if (i > 0) {
//            return -1;
//        }
//
//        if (departmentEntity.getParentId() == null) {
//            departmentEntity.setTiers(departmentEntity.getParentId());
//        } else {
//            ProjectDepartmentEntity projectDepartmentEntity = projectDepartmentMapper.selectById(departmentEntity.getParentId());
//            departmentEntity.setTiers(projectDepartmentEntity.getTiers() + "-" + departmentEntity.getParentId());
//        }
//        return projectDepartmentMapper.insert(departmentEntity);
//
//    }
//
//    public List<ProjectDepartmentEntity> queryDepartment(String projectId) {
//
//        return projectDepartmentMapper.selectList(new QueryWrapper<ProjectDepartmentEntity>() {
//            {
//                eq("\"projectId\"", projectId);
//                isNull("\"deletedAt\"");
//            }
//        });
//
//    }


//    public int updateDepartment(ProjectDepartmentEntity projectDepartmentEntity) throws IllegalAccessException {
//        String parentId = projectDepartmentEntity.getParentId();
//
//        QueryWrapper<ProjectDepartmentEntity> departmentEntityQueryWrapper = new QueryWrapper<>();
//        if (parentId == null) {
//            departmentEntityQueryWrapper.isNull("\"parentId\"");
//
//        } else {
//            departmentEntityQueryWrapper.eq("\"parentId\"", parentId);
//        }
//        departmentEntityQueryWrapper.ne("id", projectDepartmentEntity.getId());
//        departmentEntityQueryWrapper.eq("\"projectId\"", projectDepartmentEntity.getProjectId());
//        departmentEntityQueryWrapper.eq("name", projectDepartmentEntity.getName());
//        departmentEntityQueryWrapper.isNull("\"deletedAt\"");
//        long i = projectDepartmentMapper.selectCount(departmentEntityQueryWrapper);
//        if (i > 0) {
//            return -1;
//        }
//
//
//        UpdateWrapper<ProjectDepartmentEntity> updateWrapper = new UpdateWrapper<>();
//        updateWrapper.eq("id", projectDepartmentEntity.getId());
//        Field[] fields = projectDepartmentEntity.getClass().getDeclaredFields();
//
//        for (Field field : fields) {
//            field.setAccessible(true);
//            if (field.getName() == "id") {
//                continue;
//            }
//            if (field.get(projectDepartmentEntity) != null) {
//                updateWrapper.set(String.format("\"%s\"", field.getName()), field.get(projectDepartmentEntity));
//            }
//
//        }
//        updateWrapper.set(String.format("\"%s\"", "updatedAt"), new Date());
//
//        return projectDepartmentMapper.update(null, updateWrapper);
//    }
//
//    @Override
//    @Transactional
//    public int removeDepartment(String id) {
//        UpdateWrapper<ProjectDepartmentEntity> updateWrapper = new UpdateWrapper<>();
//        UpdateWrapper<ProjectDepartmentEntity> wrapper = new UpdateWrapper<>();
//
//        updateWrapper.eq(String.format("\"%s\"", "id"), id);
//        updateWrapper.set(String.format("\"%s\"", "deletedAt"), new Date());
//
//
//        ProjectDepartmentEntity projectDepartmentEntity = projectDepartmentMapper.selectById(id);
//
//
//        wrapper.likeLeft(String.format("\"%s\"", "tiers"), projectDepartmentEntity.getTiers() + "-" + id);
//
//        wrapper.set(String.format("\"%s\"", "deletedAt"), new Date());
//
//        projectDepartmentMapper.update(null, updateWrapper);
//        projectDepartmentMapper.update(null, wrapper);
//
//        return 1;
//    }
//
//    @Override
//    public Integer checkProjectNameByOrganizationId(Long parentId, String projectName) {
//        return projectMapper.checkProjectNameByOrganizationId(parentId, projectName);
//    }
//
//    @Override
//    public Integer checkProjectNameByOrganizationIdAndId(Long parentId, String name, Long id) {
//        return projectMapper.checkProjectNameByOrganizationIdAndId(parentId, name,id);
//    }

//
//    @Override
//    public IPage<Project> getProjectList(int pageNum, int pageSize) {
//        Page<Project> page = new Page<>();
//        IPage<Project> projectIPage = projectMapper.selectPage(page, null);
//        return projectIPage;
//    }
//
//    @Override
//    public int insertProject(ProjectDto projectDto) {
//        try {
//            // 1. 获取到上传的文件流和文件名等信息。
//            String fileName = projectDto.getFile().getOriginalFilename();
//
//            InputStream inputStream = projectDto.getFile().getInputStream();
//            long fileSize = projectDto.getFile().getSize();
//
//            // 2. 调用 CosUtil 的 putObjectByStream 方法，将文件流写入 COS 桶中。
//            ObjectMetadata metadata = new ObjectMetadata();
//            metadata.setContentLength(fileSize);
//            metadata.setContentType(projectDto.getFile().getContentType());
//            String bucketKey = "project/" + UUID.randomUUID().toString() + "/" + fileName;
////            cosUtil.putObjectByStream(bucketKey, projectDto.getFile().getInputStream(), metadata);
//
//            // 3. 创建项目实体对象并设置属性
//            Project project = new Project();
//            project.setProjectName(projectDto.getProjectName());
//            project.setProjectIcon(bucketKey); // 设置项目图标链接
//            project.setProjectDesc(projectDto.getProjectDesc());
//
//            // 4. 存入数据库
//            int result = projectMapper.add(project);
//            return result;
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//        return 0;
//    }
//
//    @Override
//    public int updateProject(ProjectDto projectDto) {
//        try {
//            // 1. 获取项目名称、项目文件和项目描述
//            Integer projectId = projectDto.getProjectId();
//            String projectName = projectDto.getProjectName();
//            MultipartFile projectIconFile = projectDto.getFile();
//            String projectDescription = projectDto.getProjectDesc();
//
//            //2.如果有新的项目文件，则将项目文件写入 COS 桶中并获取对应的链接
//            String bucketKey = null;
//            if (projectIconFile != null) {
//                String fileName = projectDto.getFile().getOriginalFilename();
//                bucketKey  = "project/" + UUID.randomUUID().toString() + "/" + fileName;
//                ObjectMetadata metadata = new ObjectMetadata();
//                long fileSize = projectDto.getFile().getSize();
//                metadata.setContentLength(fileSize);
//                metadata.setContentType(projectDto.getFile().getContentType());
////                cosUtil.putObjectByStream(bucketKey, projectDto.getFile().getInputStream(), metadata);
//            }
//
//            // 3. 根据项目 ID 查询出要更新的项目实体对象
//            Project project = projectMapper.selectById(projectId);
//            if (project == null) {
//                R.error().message("找不到该项目ID");
//            }
//
//            //4.更新项目实体属性
//            project.setProjectName(projectName);
//            if (bucketKey != null) {
//                project.setProjectIcon(bucketKey); // 设置项目图标链接
//            }
//            project.setProjectDesc(projectDescription);
//
//            // 5. 更新数据库
//            int result = projectMapper.updateById(project);
//
//            return result;
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return 0;
//    }
//
//    @Override
//    public int deleteProject(Integer projectId) {
//        QueryWrapper<Project> queryWrapper = new QueryWrapper<>();
//        queryWrapper.eq("project_id",projectId);
//        Project project = projectMapper.selectOne(queryWrapper);
//        //根据项目ID找到项目的文件，然后调用cos桶删除方法，将存在cos桶的文件删除
//        String bucketKey = project.getProjectIcon();
////        cosUtil.deleteObject(bucketKey);
//        return projectMapper.deleteProject(projectId);
//    }
//
//    @Override
//    public Project getById(Integer projectId) {
//        QueryWrapper<Project> queryWrapper = new QueryWrapper<>();
//        queryWrapper.eq("project_id", projectId);
//        return projectMapper.selectOne(queryWrapper);
//    }

}
