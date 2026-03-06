package com.ruoyi.pmp.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.pmp.domain.PmpRelationDevice;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

/**
 * (PmpRelationDevice)表服务接口
 *
 * @author makejava
 * @since 2024-11-28 15:31:14
 */
public interface IPmpRelationDeviceService extends IService<PmpRelationDevice> {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    PmpRelationDevice queryById(Long id);

    /**
     * 分页查询
     *
     * @param pmpRelationDevice 筛选条件
     * @param pageRequest      分页对象
     * @return 查询结果
     */
    Page<PmpRelationDevice> queryByPage(PmpRelationDevice pmpRelationDevice, PageRequest pageRequest);

    /**
     * 新增数据
     *
     * @param pmpRelationDevice 实例对象
     * @return 实例对象
     */
    int insert(PmpRelationDevice pmpRelationDevice);

    int deleteByProjectId(Long projectId);

    /**
     * 修改数据
     *
     * @param pmpRelationDevice 实例对象
     * @return 实例对象
     */
    PmpRelationDevice update(PmpRelationDevice pmpRelationDevice);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Long id);

}
