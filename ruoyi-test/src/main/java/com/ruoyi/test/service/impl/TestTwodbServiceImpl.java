package com.ruoyi.test.service.impl;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.ruoyi.test.domain.TestTwodb;
import com.ruoyi.test.mapper.TestTwodbMapper;
import com.ruoyi.test.service.ITestTwodbService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 参数配置 服务层实现
 * 
 * @author ruoyi
 */
@Service
public class TestTwodbServiceImpl implements ITestTwodbService
{
    @Autowired
    private TestTwodbMapper configMapper;


    /**
     * 查询参数配置信息
     * 
     * @param configId 参数配置ID
     * @return 参数配置信息
     */
    @DataSource(DataSourceType.SLAVE)
    @Override
    public TestTwodb selectConfigById(Long configId)
    {
        TestTwodb config = new TestTwodb();
        config.setConfigId(configId);
        return configMapper.selectConfig(config);
    }



    /**
     * 查询参数配置列表
     * 
     * @param config 参数配置信息
     * @return 参数配置集合
     */
    @DataSource(DataSourceType.SLAVE)
    @Override
    public List<TestTwodb> selectConfigList(TestTwodb config)
    {
        return configMapper.selectConfigList(config);
    }








}
