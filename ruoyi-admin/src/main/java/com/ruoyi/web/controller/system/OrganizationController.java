//package com.ruoyi.web.controller.system;
//
//
//import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
//import com.baomidou.mybatisplus.core.metadata.IPage;
//
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.github.f4b6a3.ulid.UlidCreator;
//import com.ruoyi.common.annotation.Session;
//import com.ruoyi.common.core.domain.entity.OrganizationDepartmentEntity;
//import com.ruoyi.common.core.domain.entity.OrganizationEntity;
//import com.ruoyi.common.enums.CommonErrorEnum;
//import com.ruoyi.common.model.ResponseResult;
//import com.ruoyi.common.utils.uuid.SnowFlakeUtil;
//import com.ruoyi.common.utils.uuid.UUID;
//import com.ruoyi.system.domain.dto.DepartmentDto;
//import com.ruoyi.system.domain.dto.OrganizationDto;
//import com.ruoyi.system.domain.vo.OrganizationProjectTreeVO;
//import com.ruoyi.project.service.OrganizationService;
//import io.swagger.annotations.ApiOperation;
//import org.springframework.beans.BeanUtils;
//import org.springframework.validation.BindingResult;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//
//import javax.annotation.Resource;
//import javax.validation.Valid;
//import java.io.IOException;
//import java.io.InputStream;
//import java.util.ArrayList;
//import java.util.Date;
//import java.util.List;
//import java.util.Optional;
//
//@RestController
//@RequestMapping(value = "/organization")
//public class OrganizationController {
//
//    @Resource
//    private OrganizationService organizationService;
//
////    @Resource
////    private Hdfs hdfs;
//
//    @ApiOperation(value = "创建单位", tags = "organization",nickname = "organization:create")
//    @RequestMapping(value = "/generate", method = RequestMethod.POST)
//    public ResponseResult generate(@Valid OrganizationDto organizationDto, BindingResult bindingResult, @Session String requestId) throws IOException {
//
//        if (bindingResult.hasErrors() || organizationDto.getCover() == null) {
//            return ResponseResult.error(CommonErrorEnum.ILLEGAL_ARGUMENT);
//        }
//        Long i = organizationService.queryByName(organizationDto.getName(), null);
//        if (i > 0) {
//            return ResponseResult.error(400, "单位名称已存在");
//        }
//
//        OrganizationEntity parentOrganizationEntity = organizationService.query(organizationDto.getParentId());
//
//
//        MultipartFile multipartFile = organizationDto.getCover();
//        String digest = UlidCreator.getMonotonicUlid().toString();
////        boolean upload = hdfs.writeToHdfsByBytes(digest, multipartFile.getBytes());
////
////        if (!upload) {
////            return ResponseResult.error(400, "文件上传失败,请联系管理员");
////        }
//
//      //  String id = UlidCreator.getMonotonicUlid().toString();
//        Long id = SnowFlakeUtil.getId();
//        StringBuilder chainId = new StringBuilder();
//        if(parentOrganizationEntity != null){
//            chainId.append(parentOrganizationEntity.getChain() + "-");
//        }
//        chainId.append(id);
//        OrganizationEntity organizationEntity = new OrganizationEntity();
//        BeanUtils.copyProperties(organizationDto, organizationEntity);
//        organizationEntity.setId(id);
//        organizationEntity.setCover(digest);
//        organizationEntity.setGeneratedBy(Long.valueOf(requestId));
//        organizationEntity.setChain(chainId.toString());
//        List<OrganizationDepartmentEntity> departmentEntities = new ArrayList<>();
//
//        Optional
//                .ofNullable(organizationDto.getDepartments())
//                .orElse(new ArrayList<>())
//                .stream()
//                .forEach(department -> {
//                    System.out.println(department.getName());
//                    OrganizationDepartmentEntity departmentEntity = new OrganizationDepartmentEntity();
//
//                    BeanUtils.copyProperties(department, departmentEntity);
//                    departmentEntity.setId(SnowFlakeUtil.getId());
//
//                    departmentEntity.setGeneratedBy(requestId);
//
//                    departmentEntities.add(departmentEntity);
//                });
//
//        try {
//
//            organizationService.generate(
//                    organizationEntity,
//                    departmentEntities,
//                    Optional.ofNullable(organizationDto.getProjectIds()).orElse(new ArrayList<>())
//            );
//            return ResponseResult.success();
//
//        } catch (Exception exception) {
//            exception.printStackTrace();
//            return ResponseResult.error(400, "数据库写入失败");
//
//        }
//
//    }
//
//    @ApiOperation(value = "移除单位", tags = "organization",nickname = "organization:delete")
//    @RequestMapping(value = "/remove", method = RequestMethod.DELETE)
//    public ResponseResult remove(@RequestParam Long id) throws IOException {
//
//        OrganizationEntity organizationEntity = organizationService.query(id);
//        // 查询单位下是否有单位
//       Long i = organizationService.queryCountProjectByOrganizationId(id);
//        if (i > 0) {
//            return ResponseResult.error(400, "单位下存在项目，不能删除");
//        }
//        int result = organizationService.remove(id);
//
//        if (result == 0) {
//
//            return ResponseResult.error(400, "删除失败");
//        }
//
//        if (result > 0) {
//       //     hdfs.delete(organizationEntity.getCover());
//            return ResponseResult.success();
//        }
//
//        return ResponseResult.error(CommonErrorEnum.SYSTEM_ERROR);
//    }
//
//    @ApiOperation(value = "分页查询单位", tags = "organization",nickname = "organization:read")
//    @RequestMapping(value = "/queryList", method = RequestMethod.GET)
//    public ResponseResult queryList(@RequestParam(defaultValue = "1") Integer currentPage,
//                                    @RequestParam(defaultValue = "15") Integer size,
//                                    @RequestParam(value = "keyword",required = false) String keyword, @Session String X_REQUEST_ID) {
//
//        try {
//            Page page = new Page<>();
//            page.setCurrent(currentPage);
//            page.setSize(size);
//            IPage<OrganizationEntity> result = organizationService.queryList(page,keyword, Long.valueOf(X_REQUEST_ID));
//            return ResponseResult.success(result);
//        } catch (Exception exception) {
//            exception.printStackTrace();
//            return ResponseResult.error(CommonErrorEnum.SYSTEM_ERROR);
//        }
//    }
//
//    @ApiOperation(value = "查询所有单位", tags = "organization",nickname = "organization:readAll")
//    @RequestMapping(value = "/queryAllOrganization", method = RequestMethod.GET)
//    public ResponseResult queryAllOrganization() {
//
//        try {
//            return ResponseResult.success(organizationService.queryAllOrganization());
//        } catch (Exception exception) {
//            exception.printStackTrace();
//            return ResponseResult.error(CommonErrorEnum.SYSTEM_ERROR);
//        }
//    }
//
//    @ApiOperation(value = "通过id查询单位", tags = "organization",nickname = "organization:detail")
//    @RequestMapping(value = "/query", method = RequestMethod.GET)
//    public ResponseResult query(@RequestParam(defaultValue = "") Long id) {
//
//        try {
//
//            if (id==null || id < 0) {
//                return ResponseResult.error(CommonErrorEnum.ILLEGAL_ARGUMENT);
//            }
//
//            OrganizationEntity result = organizationService.query(id);
//            return ResponseResult.success(result);
//        } catch (Exception exception) {
//            exception.printStackTrace();
//            return ResponseResult.error(CommonErrorEnum.SYSTEM_ERROR);
//        }
//    }
//
//    @ApiOperation(value = "更新单位", tags = "organization",nickname = "organization:update")
//    @RequestMapping(value = "/update", method = RequestMethod.PUT)
//    public ResponseResult update(OrganizationDto organizationDto) throws IOException {
//
//        UpdateWrapper<OrganizationEntity> updateWrapper = new UpdateWrapper<>();
//
//        if (organizationDto.getId() == null) {
//
//            return ResponseResult.error(CommonErrorEnum.ILLEGAL_ARGUMENT);
//
//        }
//        Long i = organizationService.queryByName(organizationDto.getName(), organizationDto.getId());
//        if (i > 0) {
//            return ResponseResult.error(400, "单位名称已存在");
//        }
//
//        updateWrapper.eq("id", organizationDto.getId());
//
//
//        if (organizationDto.getCover() != null) {
//
//            MultipartFile multipartFile = organizationDto.getCover();
//            InputStream inputStream = multipartFile.getInputStream();
//
//            int length = inputStream.available();
//            byte[] bytes = new byte[length];
//            inputStream.read(bytes, 0, length);
//
//            inputStream.close();
//            String digest = UlidCreator.getMonotonicUlid().toString();
////            boolean upload = hdfs.writeToHdfsByBytes(digest, bytes);
////
////            if (!upload) {
////                return ResponseResult.error(400, "文件上传失败,请联系管理员");
////            }
//            updateWrapper.set("cover", digest);
//        }
//
//        if (organizationDto.getName() != null) {
//            updateWrapper.set("name", organizationDto.getName());
//        }
//
//        if (organizationDto.getDescription() != null) {
//            updateWrapper.set("description", organizationDto.getDescription());
//        }
//
//        if (organizationDto.getStatus() != null) {
//            updateWrapper.set("status", organizationDto.getStatus());
//        }
//
//        if (organizationDto.getParentId() != null && !organizationDto.getParentId().equals("null")) {
//            updateWrapper.set("\"parentId\"", organizationDto.getParentId());
//        }
//
//        if (organizationDto.getDistrict() != null) {
//            updateWrapper.set("district", organizationDto.getDistrict());
//        }
//
//        updateWrapper.set("\"updatedAt\"", new Date());
//
//        int result = organizationService.update(updateWrapper);
//
//        if (result > 0) {
//            return ResponseResult.success();
//        }
//        return ResponseResult.error(400, "修改失败");
////        List<DepartmentEntity> departmentEntities = new ArrayList<>();
////
////        Optional
////                .ofNullable(organizationDto.getDepartments())
////                .orElse(new ArrayList<>())
////                .stream()
////                .forEach( department -> {
////                    System.out.println(department.getName());
////                    DepartmentEntity departmentEntity = new DepartmentEntity();
////
////                    BeanUtils.copyProperties(department, departmentEntity);
////
////                    departmentEntity.setId(UlidCreator.getMonotonicUlid().toString());
////
////                    departmentEntity.setGeneratedBy(requestId);
////
////                    departmentEntities.add(departmentEntity);
////                });
////
////        try {
////
////            organizationService.update(
////                    organizationEntity,
////                    departmentEntities,
////                    Optional.ofNullable(organizationDto.getProjectIds()).orElse(new ArrayList<>())
////            );
////            return ResponseResult.success();
////
////        } catch (Exception exception){
////            exception.printStackTrace();
////            return ResponseResult.error(400, "数据库写入失败");
////
////        }
//
//    }
//
//    //    @RequestMapping(value = "/getCover", method = RequestMethod.GET)
////    public void getCover(@RequestParam String cover, HttpServletResponse httpServletResponse) throws IOException {
////        byte[] bytes = new Hdfs().readFile(cover);
////        httpServletResponse.getOutputStream().write(bytes);
////        httpServletResponse.getOutputStream().flush();
////        httpServletResponse.getOutputStream().close();
////    }
//    @ApiOperation(value = "创建单位部门", tags = "organization",nickname = "organization:createDepartment")
//    @RequestMapping(value = "/generatedDepartment", method = RequestMethod.POST)
//    public ResponseResult generatedDepartment(@Valid @RequestBody DepartmentDto departmentDto, BindingResult bindingResult, @Session String X_REQUEST_ID) throws IOException {
//
//        if (bindingResult.hasErrors() || departmentDto.getOrganizationId() == null) {
//            return ResponseResult.error(CommonErrorEnum.ILLEGAL_ARGUMENT);
//        }
//        OrganizationDepartmentEntity departmentEntity = new OrganizationDepartmentEntity();
//
//        BeanUtils.copyProperties(departmentDto, departmentEntity);
//        departmentEntity.setId(SnowFlakeUtil.getId());
//        departmentEntity.setGeneratedBy(X_REQUEST_ID);
//        int result = organizationService.generatedDepartment(departmentEntity);
//        if (result > 0) {
//            return ResponseResult.success(departmentEntity.getId());
//        }
//        if (result == -1) {
//            return ResponseResult.error(400, "部门名称已存在");
//        }
//        if (result == 0) {
//            return ResponseResult.error(400, "数据写入失败");
//        }
//        return ResponseResult.error();
//    }
//
//    @ApiOperation(value = "移除项目", tags = "organization",nickname = "organization:delete")
//    @RequestMapping(value = "/undockTheProject", method = RequestMethod.DELETE)
//    public ResponseResult undock(@RequestParam Long organizationId, @RequestParam Long projectId) {
//        int result = organizationService.undockTheProject(organizationId, projectId);
//        if (result > 0) {
//            return ResponseResult.success();
//        }
//        return ResponseResult.error(400, "移除失败");
//    }
//
//    @ApiOperation(value = "查询单位项目", tags = "organization",nickname = "organization:readProject")
//    @RequestMapping(value = "/queryProjectByOrganizationId", method = RequestMethod.GET)
//    public ResponseResult queryProjectByOrganizationId(@RequestParam("organizationId") Long organizationId) {
//        if (organizationId == null) {
//            return ResponseResult.error(CommonErrorEnum.ILLEGAL_ARGUMENT);
//        }
//        return ResponseResult.success(organizationService.queryProjectByOrganizationId(organizationId));
//    }
//
//    @ApiOperation(value = "查询单位部门", tags = "organization",nickname = "organization:readDepartment")
//    @RequestMapping(value = "/queryDepartmentByOrganizationId", method = RequestMethod.GET)
//    public ResponseResult queryDepartmentByOrganizationId(@RequestParam("organizationId") Long organizationId) {
//        if (organizationId == null) {
//            return ResponseResult.error(CommonErrorEnum.ILLEGAL_ARGUMENT);
//        }
//
//        return ResponseResult.success(
//                organizationService.queryDepartmentByOrganizationId(organizationId)
//        );
//    }
//
//    @ApiOperation(value = "更新单位部门", tags = "organization",nickname = "organization:updateDepartment")
//    @RequestMapping(value = "/updateDepartment", method = RequestMethod.PUT)
//    public ResponseResult updateDepartment(@RequestBody DepartmentDto departmentDto) throws IllegalAccessException {
//
//        if (departmentDto.getId() == null) {
//
//            return ResponseResult.error(CommonErrorEnum.ILLEGAL_ARGUMENT);
//
//        }
//
//        OrganizationDepartmentEntity organizationDepartmentEntity = new OrganizationDepartmentEntity();
//
//        BeanUtils.copyProperties(departmentDto, organizationDepartmentEntity);
//
//        int result = organizationService.updateDepartment(organizationDepartmentEntity);
//
//        if (result > 0) {
//            return ResponseResult.success();
//        }
//        if (result == -1) {
//            return ResponseResult.error(400, "部门名称已存在");
//        }
//
//        return ResponseResult.error(400, "修改失败");
//
//    }
//
//    @ApiOperation(value = "删除单位部门", tags = "organization",nickname = "organization:deleteDepartment")
//    @RequestMapping(value = "/removeDepartment", method = RequestMethod.DELETE)
//    public ResponseResult removeDepartment(@RequestParam("id") Long id) {
//
//        if (id == null) {
//            return ResponseResult.error(CommonErrorEnum.ILLEGAL_ARGUMENT);
//        }
//
//        int result = organizationService.removeDepartment(id);
//
//        if (result > 0) {
//            return ResponseResult.success();
//        }
//
//        return ResponseResult.error(400, "删除失败");
//    }
//    @GetMapping(value = "/getOrganizationProjectTree")
//    public ResponseResult getOrganizationProjectTree() {
//
//      List<OrganizationProjectTreeVO> organizationProjectTreeVOs = organizationService.getOrganizationProjectTree();
//        return ResponseResult.success(organizationProjectTreeVOs);
//    }
//}
