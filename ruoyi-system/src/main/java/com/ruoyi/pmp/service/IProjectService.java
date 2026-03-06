package com.ruoyi.pmp.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.pmp.domain.Project;
import com.ruoyi.pmp.domain.dto.ProjectDto;
import com.ruoyi.pmp.domain.vo.ProjectVo;
import com.ruoyi.pmp.domain.vo.InclinatorVo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface IProjectService extends IService<Project> {

    Boolean preserve(ProjectDto projectDto);

    List<ProjectVo> queryList(ProjectDto projectDto);

    Long countList(ProjectDto projectDto);

    ProjectVo query(Long id);

    Integer remove(Long id);

    Boolean edit(ProjectDto projectDto);

    List<ProjectVo> queryByDeviceId(Long deviceId);

    AjaxResult getEchartsDateById(Long id);

//    int generatedDepartment(ProjectDepartmentEntity departmentEntity);
//
//    List<ProjectDepartmentEntity> queryDepartment(String projectId);
//
//    int updateDepartment(ProjectDepartmentEntity projectDepartmentEntity) throws IllegalAccessException;
//
//    int removeDepartment(String id);
//
//    Integer checkProjectNameByOrganizationId(Long parentId,String projectName);
//
//    Integer checkProjectNameByOrganizationIdAndId(Long parentId, String name, Long id);
//    /**
//     * 项目列表
//     */
//    IPage<Project> getProjectList(int pageNum, int pageSize);
//
//    /**
//     * 增加项目
//     */
//    int insertProject(ProjectDto projectDto);
//
//    /**
//     * 更新项目
//     */
//    int updateProject(ProjectDto projectDto);
//
//    /**
//     * 删除项目
//     */
//    int deleteProject(Integer projectId);
//
//    /**
//     * 项目详情
//     */
//    Project getById(Integer projectId);

}
