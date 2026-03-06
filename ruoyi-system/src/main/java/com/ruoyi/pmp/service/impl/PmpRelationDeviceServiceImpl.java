package com.ruoyi.pmp.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.pmp.domain.PmpRelationDevice;
import com.ruoyi.pmp.mapper.PmpRelationDeviceMapper;
import com.ruoyi.pmp.service.IPmpRelationDeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;


/**
 * (PmpRelationDevice)表服务实现类
 *
 * @author makejava
 * @since 2024-11-28 15:31:14
 */
@Service("pmpRelationDeviceService")
public class PmpRelationDeviceServiceImpl extends ServiceImpl<PmpRelationDeviceMapper, PmpRelationDevice> implements IPmpRelationDeviceService {

    @Autowired
    private PmpRelationDeviceMapper pmpRelationDeviceDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public PmpRelationDevice queryById(Long id) {
        return this.pmpRelationDeviceDao.queryById(id);
    }

    /**
     * 分页查询
     *
     * @param pmpRelationDevice 筛选条件
     * @param pageRequest      分页对象
     * @return 查询结果
     */
    @Override
    public Page<PmpRelationDevice> queryByPage(PmpRelationDevice pmpRelationDevice, PageRequest pageRequest) {
        long total = this.pmpRelationDeviceDao.count(pmpRelationDevice);
        return new PageImpl<>(this.pmpRelationDeviceDao.queryAllByLimit(pmpRelationDevice, pageRequest), pageRequest, total);
    }

    /**
     * 新增数据
     *
     * @param pmpRelationDevice 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(PmpRelationDevice pmpRelationDevice) {

       return this.pmpRelationDeviceDao.insert(pmpRelationDevice);

    }

    @Override
    public int deleteByProjectId(Long projectId) {
        return pmpRelationDeviceDao.deleteByProjectId(projectId);
    }

    /**
     * 修改数据
     *
     * @param pmpRelationDevice 实例对象
     * @return 实例对象
     */
    @Override
    public PmpRelationDevice update(PmpRelationDevice pmpRelationDevice) {
        this.pmpRelationDeviceDao.update(pmpRelationDevice);
        return this.queryById(pmpRelationDevice.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public boolean deleteById(Long id) {
        return this.pmpRelationDeviceDao.deleteById(id) > 0;
    }
}
