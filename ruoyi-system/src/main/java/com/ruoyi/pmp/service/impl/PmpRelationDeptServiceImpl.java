package com.ruoyi.pmp.service.impl;


import com.ruoyi.pmp.domain.PmpRelationDept;
import com.ruoyi.pmp.mapper.PmpRelationDeptMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

/**
 * 组织(PmpRelationDept)表服务实现类
 *
 * @author makejava
 * @since 2024-11-25 14:49:45
 */
@Service("pmpRelationDeptServiceImpl")
public class PmpRelationDeptServiceImpl implements com.ruoyi.pmp.service.impl.IPmpRelationDeptService {

    @Autowired
    private PmpRelationDeptMapper pmpRelationDeptDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public PmpRelationDept queryById(Long id) {
        return this.pmpRelationDeptDao.queryById(id);
    }

    /**
     * 分页查询
     *
     * @param pmpRelationDept 筛选条件
     * @param pageRequest      分页对象
     * @return 查询结果
     */
    @Override
    public Page<PmpRelationDept> queryByPage(PmpRelationDept pmpRelationDept, PageRequest pageRequest) {
        long total = this.pmpRelationDeptDao.count(pmpRelationDept);
        return new PageImpl<>(this.pmpRelationDeptDao.queryAllByLimit(pmpRelationDept, pageRequest), pageRequest, total);
    }

    /**
     * 新增数据
     *
     * @param pmpRelationDept 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(PmpRelationDept pmpRelationDept) {

        return this.pmpRelationDeptDao.insert(pmpRelationDept);

    }

    /**
     * 修改数据
     *
     * @param pmpRelationDept 实例对象
     * @return 实例对象
     */
    @Override
    public PmpRelationDept update(PmpRelationDept pmpRelationDept) {
        this.pmpRelationDeptDao.update(pmpRelationDept);
        return this.queryById(pmpRelationDept.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public boolean deleteById(Long id) {
        return this.pmpRelationDeptDao.deleteById(id) > 0;
    }

    @Override
    public boolean deleteByPmpId(Long pmpId) {
        return pmpRelationDeptDao.deleteByPmpId(pmpId) > 0;
    }
}
