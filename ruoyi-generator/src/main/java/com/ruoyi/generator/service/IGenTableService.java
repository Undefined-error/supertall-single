package com.ruoyi.generator.service;

import java.util.List;
import java.util.Map;
import com.ruoyi.generator.domain.GenTable;
import com.ruoyi.generator.domain.GenTableColumn;
import org.springframework.transaction.annotation.Transactional;

/**
 * 业务 服务层
 * 
 * @author ruoyi
 */
public interface IGenTableService
{
    /**
     * 查询业务列表
     * 
     * @param genTable 业务信息
     * @return 业务集合
     */
    public List<GenTable> selectGenTableList(GenTable genTable);

    /**
     * 查询据库列表
     * 
     * @param genTable 业务信息
     * @return 数据库表集合
     */
    public List<GenTable> selectDbTableList(GenTable genTable);

    /**
     * 查询据库列表
     * 
     * @param tableNames 表名称组
     * @param dataSourceType 数据源类型
     * @param databaseType 数据库类型
     * @return 数据库表集合
     */
    public List<GenTable> selectDbTableListByNames(String[] tableNames,String dataSourceType,String databaseType);

    /**
     * 查询所有表信息
     * 
     * @return 表信息集合
     */
    public List<GenTable> selectGenTableAll();

    /**
     * 查询业务信息
     * 
     * @param id 业务ID
     * @return 业务信息
     */
    public GenTable selectGenTableById(Long id);

    /**
     * 修改业务
     * 
     * @param genTable 业务信息
     * @return 结果
     */
    public void updateGenTable(GenTable genTable);

    /**
     * 删除业务信息
     * 
     * @param tableIds 需要删除的表数据ID
     * @return 结果
     */
    public void deleteGenTableByIds(Long[] tableIds);

    /**
     * 导入表结构
     * 
     * @param tableList 导入表列表
     * @param dataSourceType 数据源类型
     * @param databaseType 数据库类型
     */
    public void importGenTable(List<GenTable> tableList,String dataSourceType,String databaseType);

    /**
     * 预览代码
     * 
     * @param tableId 表编号
     * @return 预览数据列表
     */
    public Map<String, String> previewCode(Long tableId);

    /**
     * 生成代码（下载方式）
     * 
     * @param tableName 表名称
     * @return 数据
     */
    public byte[] downloadCode(String tableName);

    /**
     * 生成代码（自定义路径）
     * 
     * @param tableName 表名称
     * @return 数据
     */
    public void generatorCode(String tableName);

    /**
     * 同步数据库
     * 
     * @param tableName 表名称
     */
    public void synchDb(String tableName);

    /**
     * 批量生成代码（下载方式）
     * 
     * @param tableNames 表数组
     * @return 数据
     */
    public byte[] downloadCode(String[] tableNames);

    /**
     * 修改保存参数校验
     * 
     * @param genTable 业务信息
     */
    public void validateEdit(GenTable genTable);

    /**
     * 导入表结构
     *  事务内无法切换数据源，那么就需要进行提取出不同数据源的方法。
     *
     * @param tableList 导入表列表
     * @param dataSourceType 数据源类型
     * @param databaseType 数据库类型
     */
    public void importGenTableForSlave(List<GenTable> tableList,Map<String,List<GenTableColumn>> tableColumnsMap,String dataSourceType,String databaseType);

    /**
     *  如果存在事务，则将事务挂起。
     * @param tableList 数据表名称
     * @param dataSourceType 数据源类型
     * @param databaseType 数据库类型
     * @return
     */
    public Map<String,List<GenTableColumn>> getDbTableColumnsByName(List<GenTable> tableList, String dataSourceType, String databaseType);

    /**
     * 根据表名获取表信息
     * @param tableName
     * @return
     */
    public GenTable selectGenTableByName(String tableName);

    /**
     * 根据表名查询单个数据表的所有列
     * @param tableName 数据表名
     * @param dataSourceType 数据源类型
     * @param databaseType 数据库类型
     * @return
     */
    public List<GenTableColumn> getDbTableColumnsByName (String tableName,String dataSourceType,String databaseType);

    /**
     * 同步数据库
     *
     * @param tableName 表对象
     * @param dbTableColumns 数据列list
     */
    public void synchDbForSlave(String tableName,List<GenTableColumn> dbTableColumns);


    /**
     * 获取现在genTable表内存在表。
     * @return
     */
    public String selectGenTableName();
}
