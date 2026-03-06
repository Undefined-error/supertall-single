package com.ruoyi.test.service;

import com.ruoyi.test.domain.TestTwodb;

import java.util.List;

/**
 * 参数配置 服务层
 * 
 * @author ruoyi
 */
public interface ITestTwodbService
{
    /**
     * 查询参数配置信息
     * 
     * @param configId 参数配置ID
     * @return 参数配置信息
     */
    public TestTwodb selectConfigById(Long configId);

    /**
     * 查询参数配置列表
     * 
     * @param config 参数配置信息
     * @return 参数配置集合
     */
    public List<TestTwodb> selectConfigList(TestTwodb config);


}
