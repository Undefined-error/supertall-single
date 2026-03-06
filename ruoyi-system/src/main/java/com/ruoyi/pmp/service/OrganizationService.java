//package com.ruoyi.project.service;
//
//
//
//
//import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
//import com.baomidou.mybatisplus.core.metadata.IPage;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.ruoyi.common.core.domain.entity.OrganizationDepartmentEntity;
//import com.ruoyi.common.core.domain.entity.OrganizationEntity;
//import com.ruoyi.project.domain.Project;
//import com.ruoyi.system.domain.vo.OrganizationProjectTreeVO;
//
//import java.util.List;
//
//public interface OrganizationService {
//
//     int generate(OrganizationEntity organizationEntity, List<OrganizationDepartmentEntity> departmentEntities, List<Long> projects);
//
//     int update(UpdateWrapper<OrganizationEntity> updateWrapper);
//
//     int remove(Long id);
//
//     IPage<OrganizationEntity> queryList(Page page, String keyword, Long userId);
//
//     List<OrganizationEntity> queryAllOrganization();
//
//     OrganizationEntity query(Long id);
//
//     int generatedDepartment(OrganizationDepartmentEntity departmentEntity);
//
//     int undockTheProject(Long organizationId, Long projectId);
//
//     List<Project> queryProjectByOrganizationId(Long organizationId);
//
//     List<OrganizationDepartmentEntity> queryDepartmentByOrganizationId(Long organization);
//
//     int updateDepartment(OrganizationDepartmentEntity organizationDepartmentEntity) throws IllegalAccessException;
//
//     int removeDepartment(Long id);
//
//     Long queryByName(String name,Long id);
//
//     Long queryCountProjectByOrganizationId(Long id);
//
//     List<OrganizationProjectTreeVO> getOrganizationProjectTree();
//
//}
