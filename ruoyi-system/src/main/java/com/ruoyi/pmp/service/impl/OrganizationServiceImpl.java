//package com.ruoyi.project.service.impl;
//
//import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
//import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
//import com.baomidou.mybatisplus.core.metadata.IPage;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.ruoyi.common.core.domain.entity.*;
//import com.ruoyi.common.utils.uuid.SnowFlakeUtil;
//import com.ruoyi.project.domain.Project;
//import com.ruoyi.system.domain.vo.OrganizationProjectTreeVO;
//import com.ruoyi.system.mapper.*;
//import com.ruoyi.pmp.mapper.ProjectMapper;
//import com.ruoyi.project.service.OrganizationService;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//import org.springframework.util.CollectionUtils;
//import org.springframework.util.StringUtils;
//
//import javax.annotation.Resource;
//import java.lang.reflect.Field;
//import java.util.ArrayList;
//import java.util.Date;
//import java.util.List;
//
//@Service
//public class OrganizationServiceImpl implements OrganizationService {
//
//    @Resource
//    private OrganizationMapper organizationMapper;
//
//    @Resource
//    private OrganizationDepartmentMapper departmentMapper;
//
//    @Resource
//    private ProjectLinkByOrganizationMapper projectLinkByOrganizationMapper;
//
//    @Resource
//    private ProjectMapper projectMapper;
//    @Resource
//    private SysUserMapper sysUserMapper;
//
//    @Override
//    @Transactional
//    public int generate(OrganizationEntity organizationEntity, List<OrganizationDepartmentEntity> departmentEntities, List<Long> projectIds) {
//
//        try {
//
//            organizationMapper.insert(organizationEntity);
//            if (departmentEntities.size() > 0) {
//                departmentMapper.saveBatch(departmentEntities);
//            }
//
//            List<ProjectLinkByOrganizationEntity> projectLinkByOrganizationEntities = new ArrayList<>();
//
//            if (projectIds.size() > 0) {
//                for (int i = 0; i < projectIds.size(); i++) {
//                    System.out.println(projectIds.get(i));
//                    ProjectLinkByOrganizationEntity projectLinkByOrganizationEntity = new ProjectLinkByOrganizationEntity();
//                    projectLinkByOrganizationEntity.setId(SnowFlakeUtil.getId());
//                    projectLinkByOrganizationEntity.setProjectId(projectIds.get(i));
//                    projectLinkByOrganizationEntity.setOrganizationId(organizationEntity.getId());
//                    projectLinkByOrganizationEntity.setGeneratedBy(organizationEntity.getGeneratedBy());
//                    projectLinkByOrganizationEntities.add(projectLinkByOrganizationEntity);
//                }
//                projectLinkByOrganizationMapper.saveBatch(projectLinkByOrganizationEntities);
//            }
//            return 1;
//        } catch (Exception exception) {
//            exception.printStackTrace();
//            throw new RuntimeException(exception);
//        }
//    }
//
//    @Override
//    public int update(UpdateWrapper<OrganizationEntity> updateWrapper) {
//
//        return organizationMapper.update(null, updateWrapper);
//
//    }
//
//    @Override
//    public int remove(Long id) {
//        UpdateWrapper<OrganizationEntity> organizationEntityUpdateWrapper = new UpdateWrapper<>();
//        organizationEntityUpdateWrapper.eq("id", id);
//        organizationEntityUpdateWrapper.set("\"deletedAt\"", new Date());
//        organizationEntityUpdateWrapper.or().eq("\"parentId\"", id);
//        return organizationMapper.update(null, organizationEntityUpdateWrapper);
//    }
//
//    @Override
//    public IPage<OrganizationEntity> queryList(Page page, String keyword, Long userId) {
//        SysUser sysUser = sysUserMapper.selectUserById(userId);
//        if (sysUser.getUserType().equals("admin")) {
//            if (StringUtils.hasText(keyword)) {
//                return organizationMapper.pageByKeyword(page, keyword);
//            }
//
//            return organizationMapper.page(page);
//
//        } else {
//            List<String> orgIds = organizationMapper.queryLowerIdAndSelf(sysUser.getOrganizationId());
//            return organizationMapper.pageLimitOrg(page, keyword, orgIds);
//        }
//
//    }
//
//    @Override
//    public List<OrganizationEntity> queryAllOrganization() {
//        return organizationMapper.page();
//    }
//
//    @Override
//    public OrganizationEntity query(Long id) {
//
//        return organizationMapper.findById(id);
//
//    }
//
//    @Override
//    public int generatedDepartment(OrganizationDepartmentEntity departmentEntity) {
//        Long parentId = departmentEntity.getParentId();
//        QueryWrapper<OrganizationDepartmentEntity> departmentEntityQueryWrapper = new QueryWrapper<>();
//        departmentEntityQueryWrapper.eq("name", departmentEntity.getName());
//        departmentEntityQueryWrapper.isNull("\"deletedAt\"");
//        departmentEntityQueryWrapper.eq("\"organizationId\"", departmentEntity.getOrganizationId());
//        departmentEntityQueryWrapper.ne("id", departmentEntity.getId());
//        if (parentId == null) {
//            departmentEntityQueryWrapper.isNull("\"parentId\"");
//
//        } else {
//            departmentEntityQueryWrapper.eq("\"parentId\"", parentId);
//        }
//        Long i = departmentMapper.selectCount(departmentEntityQueryWrapper);
//        if (i > 0) {
//            return -1;
//        }
////        if (departmentEntity.getParentId() == null) {
////            departmentEntity.setTiers(departmentEntity.getParentId().toString());
////        } else {
////
////            OrganizationDepartmentEntity organizationDepartmentEntity = departmentMapper.selectById(departmentEntity.getParentId());
////
////            departmentEntity.setTiers(organizationDepartmentEntity.getTiers() + "-" + departmentEntity.getParentId());
////
////        }
//        return departmentMapper.insert(departmentEntity);
//    }
//
//    @Override
//    public int undockTheProject(Long organizationId, Long projectId) {
//
//        return projectLinkByOrganizationMapper.remove(organizationId, projectId);
//
//    }
//
//    @Override
//    public List<Project> queryProjectByOrganizationId(Long organizationId) {
//        return projectMapper.queryProjectByOrganizationId(organizationId);
//    }
//
//    @Override
//    public List<OrganizationDepartmentEntity> queryDepartmentByOrganizationId(Long organizationId) {
//        QueryWrapper<OrganizationDepartmentEntity> queryWrapper = new QueryWrapper<>();
//        queryWrapper.eq("\"organizationId\"", organizationId);
//        queryWrapper.isNull("\"deletedAt\"");
////        queryWrapper.select("id", "name", "description", "\"parentId\"", "\"organizationId\"");
//        queryWrapper.orderByDesc("\"createdAt\"");
//        return departmentMapper.selectList(queryWrapper);
//    }
//
//
//    public int updateDepartment(OrganizationDepartmentEntity organizationDepartmentEntity) throws IllegalAccessException {
//        Long parentId = organizationDepartmentEntity.getParentId();
//        QueryWrapper<OrganizationDepartmentEntity> departmentEntityQueryWrapper = new QueryWrapper<>();
//        departmentEntityQueryWrapper.eq("name", organizationDepartmentEntity.getName());
//        departmentEntityQueryWrapper.isNull("\"deletedAt\"");
//        departmentEntityQueryWrapper.eq("\"organizationId\"", organizationDepartmentEntity.getOrganizationId());
//        departmentEntityQueryWrapper.ne("id", organizationDepartmentEntity.getId());
//        if (parentId == null) {
//            departmentEntityQueryWrapper.isNull("\"parentId\"");
//
//        } else {
//            departmentEntityQueryWrapper.eq("\"parentId\"", parentId);
//        }
//        Long i = departmentMapper.selectCount(departmentEntityQueryWrapper);
//        if (i > 0) {
//            return -1;
//        }
//
//        UpdateWrapper<OrganizationDepartmentEntity> updateWrapper = new UpdateWrapper<>();
//
//        updateWrapper.eq("id", organizationDepartmentEntity.getId());
//
//        Field[] fields = organizationDepartmentEntity.getClass().getDeclaredFields();
//
//        for (Field field : fields) {
//            field.setAccessible(true);
//            if (field.getName() == "id") {
//                continue;
//            }
//            if (field.get(organizationDepartmentEntity) != null) {
//                updateWrapper.set(String.format("\"%s\"", field.getName()), field.get(organizationDepartmentEntity));
//            }
//
//        }
//        updateWrapper.set(String.format("\"%s\"", "updatedAt"), new Date());
//
//        return departmentMapper.update(null, updateWrapper);
//    }
//
//    @Override
//    @Transactional
//    public int removeDepartment(Long id) {
//        UpdateWrapper<OrganizationDepartmentEntity> updateWrapper = new UpdateWrapper<>();
//        updateWrapper.eq(String.format("\"%s\"", "id"), id);
//        updateWrapper.set(String.format("\"%s\"", "deletedAt"), new Date());
//
//        OrganizationDepartmentEntity organizationDepartmentEntity = departmentMapper.selectById(id);
//        UpdateWrapper<OrganizationDepartmentEntity> wrapper = new UpdateWrapper<>();
//        //wrapper.likeLeft(String.format("\"%s\"", "tiers"), organizationDepartmentEntity.getTiers() + "-" + id);
//        wrapper.set(String.format("\"%s\"", "deletedAt"), new Date());
//        departmentMapper.update(null, updateWrapper);
//        departmentMapper.update(null, wrapper);
//        return 1;
//    }
//
//    @Override
//    public Long queryByName(String name, Long id) {
//
//        QueryWrapper<OrganizationEntity> organizationEntityQueryWrapper = new QueryWrapper<OrganizationEntity>();
//        organizationEntityQueryWrapper.eq("name", name);
//        organizationEntityQueryWrapper.isNull("\"deletedAt\"");
//        if (id != null) {
//            organizationEntityQueryWrapper.ne("id", id);
//        }
//        return organizationMapper.selectCount(organizationEntityQueryWrapper);
//
//    }
//
//    @Override
//    public Long queryCountProjectByOrganizationId(Long id) {
//        QueryWrapper<ProjectLinkByOrganizationEntity> queryWrapper = new QueryWrapper<ProjectLinkByOrganizationEntity>();
//        queryWrapper.eq("\"organizationId\"", id);
//        return projectLinkByOrganizationMapper.selectCount(queryWrapper);
//    }
//
//    @Override
//    public List<OrganizationProjectTreeVO> getOrganizationProjectTree() {
//        QueryWrapper<OrganizationEntity> queryWrapper = new QueryWrapper<>();
//        queryWrapper.isNull("\"deletedAt\"").select("id","name","\"parentId\"");
//        List<OrganizationProjectTreeVO> finalData = new ArrayList<>();
//        List<OrganizationEntity> organizationEntities = organizationMapper.selectList(queryWrapper);
//        // 创建根单位的树形结构
//        for (OrganizationEntity organizationEntity : organizationEntities) {
//            if (organizationEntity.getParentId() == null) {
//                OrganizationProjectTreeVO root = buildOrganizationTree(organizationEntity);
//                finalData.add(root);
//            }
//        }
//        return finalData;
//
//
//    }
//
//    private OrganizationProjectTreeVO buildOrganizationTree(OrganizationEntity organizationEntity) {
//        OrganizationProjectTreeVO node = new OrganizationProjectTreeVO();
//        node.setId(organizationEntity.getId());
//        node.setName(organizationEntity.getName());
//        node.setType("organization");
//
//        // 查询项目列表并添加到 children 中
//        List<Project> projectEntities = queryProjectByOrganizationId(organizationEntity.getId());
//        List<OrganizationProjectTreeVO> children = new ArrayList<>();
//        if (!CollectionUtils.isEmpty(projectEntities)) {
//            for (Project projectEntity : projectEntities) {
//                OrganizationProjectTreeVO projectNode = new OrganizationProjectTreeVO();
//                projectNode.setId(projectEntity.getId());
//                projectNode.setName(projectEntity.getName());
//                projectNode.setType("project");
//                children.add(projectNode);
//            }
//        }
//
//        // 查询下级单位并递归构建树形结构
//        QueryWrapper<OrganizationEntity> organizationEntityQueryWrapper = new QueryWrapper<>();
//        organizationEntityQueryWrapper.eq("\"parentId\"", organizationEntity.getId());
//        organizationEntityQueryWrapper.isNull("\"deletedAt\"").select("id","name","\"parentId\"");
//        List<OrganizationEntity> childOrganizations = organizationMapper.selectList(organizationEntityQueryWrapper);
//        if (!CollectionUtils.isEmpty(childOrganizations)) {
//            for (OrganizationEntity childOrganization : childOrganizations) {
//                OrganizationProjectTreeVO childNode = buildOrganizationTree(childOrganization);
//                children.add(childNode);
//            }
//        }
//
//        node.setChildren(children);
//        return node;
//    }
//
//
//}
