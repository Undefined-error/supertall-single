package com.ruoyi.web.controller.pmp;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.core.domain.AjaxResult;

import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.file.MinioUtil;
import com.ruoyi.pmp.domain.Project;
import com.ruoyi.pmp.domain.ProjectModelMedia;
import com.ruoyi.pmp.domain.dto.ProjectDto;
import com.ruoyi.pmp.domain.vo.ProjectVo;
import com.ruoyi.pmp.service.IProjectModelMediaService;
import com.ruoyi.pmp.service.IProjectService;
import org.apache.commons.compress.utils.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotNull;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/project")
public class ProjectController {

//    private final AntPathMatcher antPathMatcher = new AntPathMatcher();


    @Autowired
    private IProjectModelMediaService projectModelMediaService;


    @Autowired
    private IProjectService projectService;


//    @Resource
//    private Hdfs hdfs;

    /**
     *当前登录用户项目列表
     */
    @GetMapping("/queryListAdministration")
    public AjaxResult queryListAdministration( ProjectDto projectDto ) {

        IPage<ProjectVo> page = new Page<>();

        page.setCurrent(Optional.ofNullable(projectDto.getPageCurrent()).orElse(1L));
        page.setSize(Optional.ofNullable(projectDto.getPageSize()).orElse(10L));
        projectDto.setOffset(page.offset());
        if(!UserConstants.USERTYPE_00.equals(SecurityUtils.getLoginUser().getUser().getUserType())){
            projectDto.setUserId(SecurityUtils.getUserId());
        }

        page.setRecords(projectService.queryList(projectDto));
        page.setTotal(projectService.countList(projectDto));

        return AjaxResult.success(page);
    }

    /**
     * 当前登录用户下的项目
     * @param
     * @return
     */
    @GetMapping("/queryProject")
    public AjaxResult queryProject(  ) {
        List<Project> list = projectService.list(new LambdaQueryWrapper<Project>().select(Project::getId, Project::getName).orderByAsc(Project::getId));
        return AjaxResult.success(list);
    }

    /**
     * 当前登录用户下的项目
     * @param projectDto
     * @return
     */
    @GetMapping("/queryList")
    public AjaxResult queryList( ProjectDto projectDto ) {
        IPage<ProjectVo> page = new Page<>();

        page.setCurrent(Optional.ofNullable(projectDto.getPageCurrent()).orElse(1L));
        page.setSize(Optional.ofNullable(projectDto.getPageSize()).orElse(100L));
        projectDto.setOffset(page.offset());


        page.setRecords(projectService.queryList(projectDto));
        page.setTotal(projectService.countList(projectDto));
        return AjaxResult.success(page);
    }


    /**
     * 当前登录用户下的项目
     *
     * @param projectDto
     * @return
     */
    @Anonymous  //需要放开匿名，不然建模那边渲染echarts图表数据需要登录
    @GetMapping("/queryListByEcharts")
    public AjaxResult queryListByEcharts( ProjectDto projectDto ) {
        IPage<ProjectVo> page = new Page<>();

        page.setCurrent(Optional.ofNullable(projectDto.getPageCurrent()).orElse(1L));
        page.setSize(Optional.ofNullable(projectDto.getPageSize()).orElse(10L));
        projectDto.setOffset(page.offset());

//        if(!UserConstants.USERTYPE_00.equals(SecurityUtils.getLoginUser().getUser().getUserType())){
//            projectDto.setKeeper(SecurityUtils.getUserId());
//        }
        projectDto.setKeeper(1l);
        page.setRecords(projectService.queryList(projectDto));
        page.setTotal(projectService.countList(projectDto));
        return AjaxResult.success(page);
    }

    @GetMapping("/queryByDeviceId")
    public AjaxResult queryByDeviceId(@NotNull(message = "设备ID不能为空") Long deviceId ) {

        return AjaxResult.success(projectService.queryByDeviceId(deviceId));
    }

    /**
     *项目详情
     */
    @GetMapping("/query")
    public AjaxResult query( @RequestParam(required = false) Long id ) throws IOException {

        if(id == null){
            return AjaxResult.error("参数错误");
        }

        return AjaxResult.success(projectService.query(id));
    }
    /**
     *项目删除
     */
    @PreAuthorize("@ss.hasAnyPermi('system:project:delete')")
    @RequestMapping(value = "/", method = RequestMethod.DELETE)
    public AjaxResult delete( @RequestBody Long id ) throws IOException {

        if(id == null){
            return AjaxResult.error("参数错误");
        }
        int result = projectService.remove(id);
        if(result > 0){
            return AjaxResult.success();
        }
        return AjaxResult.error("删除失败");
    }


    @RequestMapping(value = "/model/{projectId}", method = RequestMethod.GET)
    @Anonymous
    public void getModel(@PathVariable Long projectId, HttpServletResponse httpServletResponse ) throws IOException, URISyntaxException {


        OutputStream outputStream = httpServletResponse.getOutputStream();

        QueryWrapper<ProjectModelMedia> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("project_id", projectId);
        List<ProjectModelMedia> list = projectModelMediaService.list(queryWrapper);

        List<ProjectModelMedia> mediaList = list.stream().filter(projectModelMedia -> {
            String fileName = projectModelMedia.getOriginalName();
            int dotIndex = fileName.lastIndexOf(".glb");
            return dotIndex > 0 && dotIndex < fileName.length() - 1;
        }).collect(Collectors.toList());

        InputStream stream = null;
        if (!mediaList.isEmpty()) {
            stream = MinioUtil.getStream( projectId + "/" + mediaList.get(0).getOriginalName());
        }

        assert stream != null;
        IOUtils.copy(stream, outputStream);
        //hdfs.readFile(path, outputStream);

        outputStream.flush();

        outputStream.close();
    }

    /**
     * 创建项目
     */
    @PostMapping("/")
    public AjaxResult preserve( ProjectDto projectDto,  BindingResult bindingResult ) {

        if(bindingResult.hasErrors()){

            return AjaxResult.error("参数错误");

        }

        if(projectDto.getCoverFile() == null){

            return AjaxResult.error("参数错误");

        }
//        Long parentId = projectDto.getParentId();
//        if (parentId!=null) {
//            Integer i = IProjectService.checkProjectNameByOrganizationId(parentId,projectDto.getName());
//            if (i > 0) {
//                return ResponseResult.error(400, "项目名称已存在");
//            }
//        }

        Boolean result = projectService.preserve(projectDto);

        if(result){
            return AjaxResult.success();
        }else {
            return AjaxResult.error("数据写入失败");
        }
    }

    /**直接转换echarts
     *
     * @param id
     * @return
     * @throws IOException
     */
    @Anonymous
    @GetMapping("/getEchartDateById")
    public AjaxResult getEchartDateById( @RequestParam(required = false) Long id ) throws IOException {

        if(id == null){
            return AjaxResult.error("参数错误");
        }

        return AjaxResult.success(projectService.getEchartsDateById(id));
    }


    /**
     * 项目更新
     */
    @RequestMapping(value = "/", method = RequestMethod.PUT)
    public AjaxResult update( ProjectDto project ) throws IOException {

        if(project.getId() == null){

            return AjaxResult.error( "参数错误" );

        }

        return projectService.edit(project) ? AjaxResult.success() : AjaxResult.error("更新失败");
//        Long parentId = project.getParentId();
//        if (parentId!=null) {
//            Integer i = IProjectService.checkProjectNameByOrganizationIdAndId(parentId,project.getName(),project.getId());
//            if (i > 0) {
//                return ResponseResult.error(400, "项目名称已存在");
//            }
//        }

//        ProjectEntity projectEntity = IProjectService.query(project.getId());
//
//        UpdateWrapper<ProjectEntity> updateWrapper = new UpdateWrapper<>();
//
//        updateWrapper.eq("id", project.getId());
//
//        if(project.getName() != null){
//            updateWrapper.set("name", project.getName());
//        }
//
//        if(project.getDescription() != null){
//            updateWrapper.set("description", project.getDescription());
//        }
//
//        if(project.getDistrict() != null){
//            updateWrapper.set("district", project.getDistrict());
//        }
//
//        if(project.getKeeper() != null){
//            updateWrapper.set("keeper", project.getKeeper());
//        }
//        String modelDir = null;
//        if(project.getModel() != null && project.getModel().length > 0){
//            MultipartFile[] models = project.getModel();
//            modelDir = UlidCreator.getMonotonicUlid().toString();
//
////            boolean mkdir = hdfs.mkdir(modelDir);
////            if(!mkdir){
////                return ResponseResult.error(400, "文件夹创建失败");
////            }
//            for (MultipartFile model : models){
//      //          hdfs.writeToHdfsByBytes(modelDir + "/" + model.getOriginalFilename(), model.getBytes());
//            }
//
//            updateWrapper.set("model", modelDir);
//        }
//        String coverFile = null;
//        if (project.getCover() != null){
//
//            coverFile = UlidCreator.getMonotonicUlid().toString();
//     //       hdfs.writeToHdfsByBytes(coverFile, project.getCover().getBytes());
//            updateWrapper.set("cover", coverFile);
//
//        }
//
//
//
//        if (project.getStatus() != null){
//
//            updateWrapper.set("\"status\"", project.getStatus());
//
//        }
//
//        updateWrapper.set("\"updatedAt\"", new Date());
//
//        int result = IProjectService.update(updateWrapper, project.getParentId(), project.getId(), Long.valueOf(X_REQUEST_ID));
//
//        if(result > 0){
//            if(modelDir != null){
//        //        hdfs.delete(projectEntity.getModel());
//            }
//
//            if(coverFile != null){
//      //          hdfs.delete(projectEntity.getCover());
//            }
//
//            return ResponseResult.success();
//        }
//        return ResponseResult.error("修改失败");
    }
//
//    /**
//     * 删除项目
//     */
//    @DeleteMapping("/delete")
//    public R deleteProject(@RequestParam("projectId") Integer projectId){
//        int i = IProjectService.deleteProject(projectId);
//        if(i > 0){
//            return R.ok().message("Project delete successfully");
//        }else {
//            return R.error().message("Project delete failed");
//        }
//    }
//
//    /**
//     * 项目详情
//     */
//    @GetMapping("/query")
//    public R queryProject(@RequestParam("project_id")Integer project_id){
//        try {
//            ProjectEntity byId = IProjectService.getById(project_id);
//            return R.ok().data("project", byId);
//        } catch (Exception e) {
//            // 处理异常，例如返回错误信息
//            return R.error().message("查询项目详情失败：" + e.getMessage());
//        }
//
//    }
//@ApiOperation(value = "创建项目部门" , tags = "project",nickname = "project:createDepartment")
//    @RequestMapping(value = "/generatedDepartment", method = RequestMethod.POST)
//    public AjaxResult generatedDepartment(@Valid @RequestBody DepartmentDto departmentDto, BindingResult bindingResult, @Session String X_REQUEST_ID) throws IOException {
//
//        if(bindingResult.hasErrors() || departmentDto.getProjectId() == null){
//            return ResponseResult.error(CommonErrorEnum.ILLEGAL_ARGUMENT);
//        }
//        ProjectDepartmentEntity departmentEntity = new ProjectDepartmentEntity();
//
//        BeanUtils.copyProperties(departmentDto, departmentEntity);
//        departmentEntity.setId(UlidCreator.getMonotonicUlid().toString());
//        departmentEntity.setGeneratedBy(X_REQUEST_ID);
//        int result = IProjectService.generatedDepartment(departmentEntity);
//        if(result > 0){
//            return ResponseResult.success(departmentEntity.getId());
//        }
//    if (result == -1) {
//        return ResponseResult.error(400, "部门名称已存在");
//    }
//        if(result == 0){
//            return ResponseResult.error(400, "数据写入失败");
//        }
//        return ResponseResult.error();
//    }
//    @ApiOperation(value = "查询项目部门" , tags = "project",nickname = "project:readDepartment")
//    @RequestMapping(value = "/queryDepartmentList" , method = RequestMethod.GET)
//    public ResponseResult queryDepartmentList(@RequestParam("projectId") String projectId){
//
//        return ResponseResult.success(IProjectService.queryDepartment(projectId));
//
//    }
//    @ApiOperation(value = "更新项目部门" , tags = "project",nickname = "project:updateDepartment")
//    @RequestMapping(value = "/updateDepartment" , method = RequestMethod.PUT)
//    public ResponseResult updateDepartment(@RequestBody DepartmentDto departmentDto) throws IllegalAccessException {
//
//        if(departmentDto.getId() == null){
//
//            return ResponseResult.error(CommonErrorEnum.ILLEGAL_ARGUMENT);
//
//        }
//
//        ProjectDepartmentEntity projectDepartmentEntity = new ProjectDepartmentEntity();
//
//        BeanUtils.copyProperties(departmentDto, projectDepartmentEntity);
//
//        int result = IProjectService.updateDepartment(projectDepartmentEntity);
//
//        if(result > 0){
//            return ResponseResult.success();
//        }
//        if (result == -1) {
//            return ResponseResult.error(400, "部门名称已存在");
//        }
//
//        return ResponseResult.error(400, "修改失败");
//
//    }
//    @ApiOperation(value = "删除项目部门" , tags = "project",nickname = "project:delete")
//    @RequestMapping(value = "/removeDepartment" , method = RequestMethod.DELETE)
//    public ResponseResult removeDepartment(@RequestParam("id") String id){
//
//        if(id == null){
//            return ResponseResult.error(CommonErrorEnum.ILLEGAL_ARGUMENT);
//        }
//
//        int result = IProjectService.removeDepartment(id);
//
//        if(result > 0){
//            return ResponseResult.success();
//        }
//
//        return ResponseResult.error(400, "删除失败");
//    }
}
