package com.ruoyi.pmp.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.pmp.domain.PmpRelationDevice;
import com.ruoyi.pmp.domain.Project;
import com.ruoyi.pmp.domain.dto.ProjectDto;
import com.ruoyi.pmp.domain.vo.ProjectVo;


import java.util.List;
import java.util.Map;

//@Mapper
//@Repository
public interface ProjectMapper extends BaseMapper<Project> {

    List<ProjectVo> queryAllByLimit(ProjectDto projectDto);

    List<ProjectVo> queryByDeviceId(Long deviceId);

    ProjectVo queryById(Long id);

    Long[] selectDeptById(Long id);

    Long countList(ProjectDto projectDto);

    Long editById(Project project);

    int preserve(Project project);

    List<Map<String,Object>> listPmpDeviceCode(Integer category);

    List<Map<String, Object>> selectCodeName2(List<String> codes);
    /**
     * 删除项目
     */
//    int deleteProject(Integer projectId);
//    int getById(Integer projectId);
//    @Insert("insert into project_module (project_name, project_icon,  project_desc) value (#{project.projectName}, #{project.projectIcon},  #{project.projectDesc})")
//    int add(@Param("project") Project project);
//
//    IPage<Project> queryList(Page page, @Param("wrapper") QueryWrapper queryWrapper);
//
//    Project query(@Param("id") Long id);
//
//    List<Project> queryProjectByOrganizationId(@Param("organizationId") Long organizationId);
//
//
//    Integer checkProjectNameByOrganizationId(@Param("parentId") Long parentId,@Param("projectName") String projectName);
//
//    IPage<Project> queryListByKeyword(Page page, @Param("keyword")String keyword);
//
//    Integer checkProjectNameByOrganizationIdAndId(@Param("parentId")Long parentId,@Param("name") String name, @Param("id")Long id);
//
//    IPage<Project> queryListByKeywordLimitOrg(Page page,@Param("keyword") String keyword,@Param("projectIds") List<String> projectIds);

}
