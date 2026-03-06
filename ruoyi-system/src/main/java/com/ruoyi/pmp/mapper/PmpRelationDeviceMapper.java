package com.ruoyi.pmp.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.pmp.domain.PmpRelationDevice;
import com.ruoyi.pmp.domain.vo.DeviceVo;
import org.apache.ibatis.annotations.Param;
import org.springframework.data.domain.Pageable;
import java.util.List;

/**
 * (PmpRelationDevice)表数据库访问层
 *
 * @author makejava
 * @since 2024-11-28 15:31:14
 */
public interface PmpRelationDeviceMapper extends BaseMapper<PmpRelationDevice> {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    PmpRelationDevice queryById(Long id);

    List<DeviceVo> queryByProjectId(Long projectId);

    /**
     * 查询指定行数据
     *
     * @param pmpRelationDevice 查询条件
     * @param pageable         分页对象
     * @return 对象列表
     */
    List<PmpRelationDevice> queryAllByLimit(PmpRelationDevice pmpRelationDevice, @Param("pageable") Pageable pageable);

    /**
     * 统计总行数
     *
     * @param pmpRelationDevice 查询条件
     * @return 总行数
     */
    long count(PmpRelationDevice pmpRelationDevice);

    /**
     * 新增数据
     *
     * @param pmpRelationDevice 实例对象
     * @return 影响行数
     */
    int insert(PmpRelationDevice pmpRelationDevice);

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<PmpRelationDevice> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<PmpRelationDevice> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<PmpRelationDevice> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<PmpRelationDevice> entities);

    /**
     * 修改数据
     *
     * @param pmpRelationDevice 实例对象
     * @return 影响行数
     */
    int update(PmpRelationDevice pmpRelationDevice);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Long id);

    int deleteByProjectId(Long projectId);

}

