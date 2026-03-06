package com.ruoyi.pmp.service.impl;


import com.ruoyi.pmp.domain.PmpRelationDept;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

/**
 * 组织(PmpRelationDept)表服务接口
 *
 * @author makejava
 * @since 2024-11-25 14:47:26
 */
public interface IPmpRelationDeptService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    PmpRelationDept queryById(Long id);

    /**
     * 分页查询
     *
     * @param pmpRelationDept 筛选条件
     * @param pageRequest      分页对象
     * @return 查询结果
     */
    Page<PmpRelationDept> queryByPage(PmpRelationDept pmpRelationDept, PageRequest pageRequest);

    /**
     * 新增数据
     *
     * @param pmpRelationDept 实例对象
     * @return 实例对象
     */
    int insert(PmpRelationDept pmpRelationDept);

    /**
     * 修改数据
     *
     * @param pmpRelationDept 实例对象
     * @return 实例对象
     */
    PmpRelationDept update(PmpRelationDept pmpRelationDept);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Long id);

    boolean deleteByPmpId(Long pmpId);

}
