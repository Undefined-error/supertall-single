package com.ruoyi.generator.mapper;

import com.ruoyi.generator.domain.GenTable;
import com.ruoyi.generator.domain.GenTableColumn;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @className: com.ruoyi.generator.mapper-> GenTablePostgreSqlMapper
 * @description: gentable-PostgreSql版本
 * @author: andy  523333809@qq.com
 * @createDate: 2022/8/10 15:26
 * @version: 1.0
 */

@Repository
public interface GenTablePostgreSqlMapper {

    /**
     * 查询据库列表
     *
     * @param genTable 业务信息
     * @return 数据库表集合
     */
    public List<GenTable> selectDbTableList(@Param("genTable") GenTable genTable, @Param("genTableNames") String[] genTableNames);

    /**
     * 查询据库列表
     *
     * @param tableNames 表名称组
     * @return 数据库表集合
     */
    public List<GenTable> selectDbTableListByNames(String[] tableNames);

    /**
     * 根据表名称查询列信息
     *
     * @param tableName 表名称
     * @return 列信息
     */
    public List<GenTableColumn> selectDbTableColumnsByName(String tableName);
}
