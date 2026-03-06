package com.ruoyi.pmp.mapper;

import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.pmp.domain.PmpRelationDept;
import com.ruoyi.pmp.domain.vo.PmpDeptUserVo;
import org.apache.ibatis.annotations.Param;
import org.springframework.data.domain.Pageable;
import java.util.List;

/**
 * 组织(PmpRelationDept)表数据库访问层
 *
 * @author makejava
 * @since 2024-11-25 14:40:33
 */
public interface PmpRelationDeptMapper {

    /**
     * 通过ID查询单条数据
     *
     * @param  主键id
     * @return 实例对象
     */
    PmpRelationDept queryById( Long id );

    /**
     * 查询指定行数据
     *
     * @param pmpRelationDept 查询条件
     * @param pageable         分页对象
     * @return 对象列表
     */
    List<PmpRelationDept> queryAllByLimit(PmpRelationDept pmpRelationDept, @Param("pageable") Pageable pageable);

    /**
     * 统计总行数
     *
     * @param pmpRelationDept 查询条件
     * @return 总行数
     */
    long count(PmpRelationDept pmpRelationDept);

    /**
     * 新增数据
     *
     * @param pmpRelationDept 实例对象
     * @return 影响行数
     */
    int insert(PmpRelationDept pmpRelationDept);

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<PmpRelationDept> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<PmpRelationDept> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<PmpRelationDept> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<PmpRelationDept> entities);

    /**
     * 修改数据
     *
     * @param pmpRelationDept 实例对象
     * @return 影响行数
     */
    int update(PmpRelationDept pmpRelationDept);

    /**
     * 通过主键删除数据
     *
     * @param  主键
     * @return 影响行数
     */
    int deleteById( Long id );

    int deleteByPmpId(Long pmpId);

    List<PmpDeptUserVo> selectDeptById(Long pmpId);

}

