package com.ruoyi.pmp.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.pmp.domain.Inclinator;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public interface IInclinatorService extends IService<Inclinator> {

    List<Inclinator> selectHydrostaticList(Inclinator inclinator);

    Map<String, Object> getNormalDistributionData();
}
