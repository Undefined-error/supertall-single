package com.ruoyi.pmp.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.pmp.mapper.InclinatorMapper;
import com.ruoyi.pmp.service.IInclinatorService;
import com.ruoyi.pmp.domain.Inclinator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class InclinatorServiceImpl extends ServiceImpl<InclinatorMapper, Inclinator> implements IInclinatorService {

    @Autowired
    InclinatorMapper inclinatorMapper;

    @Override
    public List<Inclinator> selectHydrostaticList(Inclinator inclinator) {

        // 确保params对象存在
        if (inclinator.getParams() == null) {
            inclinator.setParams(new HashMap<>());
        }

        // 处理时间参数
        try {
            Object beginTime = inclinator.getParams().get("beginTime");
            Object endTime = inclinator.getParams().get("endTime");

            // 如果参数是字符串类型，转换为Long
            if (beginTime instanceof String) {
                inclinator.getParams().put("beginTime", DateUtils.dateTime("yyyy-MM-dd HH:mm:ss", (String) beginTime));
            }
            if (endTime instanceof String) {
                inclinator.getParams().put("endTime",DateUtils.dateTime("yyyy-MM-dd HH:mm:ss", (String) endTime));
            }
        } catch (NumberFormatException e) {
            throw new RuntimeException("时间参数格式错误", e);
        }

        List<Inclinator> inclinators = inclinatorMapper.selectInclinatorList(inclinator);
        return inclinators;
    }



    @Override
    public Map<String, Object> getNormalDistributionData() {

        // 获取数据
        List<Double> amounts = inclinatorMapper.findAmountsByDateRange();

        if (amounts.isEmpty()) {
            throw new RuntimeException("No data found for the given period");
        }

        // 计算统计指标
        double mean = calculateMean(amounts);
        double stdDev = calculateStdDev(amounts, mean);

        // 生成直方图数据
        Map<String, Object> histogram = generateHistogram(amounts, 39);

        // 生成正态分布曲线数据
        Map<String, Object> normalCurve = generateNormalCurve(mean, stdDev,
                (double)histogram.get("minValue"),
                (double)histogram.get("maxValue"));

        // 返回结果
        Map<String, Object> result = new HashMap<>();
        result.put("mean", mean);
        result.put("stdDev", stdDev);
        result.put("histogram", histogram);
        result.put("normalCurve", normalCurve);
        result.put("dataPoints", amounts.size());

        return result;
    }

    private double calculateMean(List<Double> data) {
        return data.stream().mapToDouble(Double::doubleValue).average().orElse(0);
    }

    private double calculateStdDev(List<Double> data, double mean) {
        double variance = data.stream()
                .mapToDouble(d -> Math.pow(d - mean, 2))
                .average().orElse(0.0);
        return Math.sqrt(variance);
    }

    private Map<String, Object> generateHistogram(List<Double> data, int bins) {
        double min = Collections.min(data);
        double max = Collections.max(data);
        double binSize = (max - min) / bins;

        // 初始化桶
        int[] frequencies = new int[bins];
        List<Double> binStarts = new ArrayList<>();

        // 计算每个桶的起始值
        for (int i = 0; i < bins; i++) {
            binStarts.add(min + i * binSize);
        }

        // 统计频率
        for (double value : data) {
            int binIndex = (int) Math.floor((value - min) / binSize);
            // 处理最大值的情况
            if (binIndex == bins){
                binIndex--;
            }
            frequencies[binIndex]++;
        }

        // 转换为百分比
        double total = data.size();
        List<Double> percentFrequencies = new ArrayList<>();
        for (int freq : frequencies) {
            percentFrequencies.add((freq / total) * 100);
        }

        Map<String, Object> histogram = new HashMap<>();
        histogram.put("binStarts", binStarts);
        histogram.put("frequencies", percentFrequencies);
        histogram.put("minValue", min);
        histogram.put("maxValue", max);
        histogram.put("binSize", binSize);

        return histogram;
    }

    private Map<String, Object> generateNormalCurve(double mean, double stdDev,
                                                    double min, double max) {
        List<Double> xValues = new ArrayList<>();
        List<Double> yValues = new ArrayList<>();

        int points = 100;
        double step = (max - min) / points;

        for (int i = 0; i <= points; i++) {
            double x = min + i * step;
            double y = normalPDF(x, mean, stdDev);
            xValues.add(x);
            // 转换为百分比比例
            yValues.add(y * 100);
        }

        Map<String, Object> curve = new HashMap<>();
        curve.put("xValues", xValues);
        curve.put("yValues", yValues);

        return curve;
    }

    // 正态分布概率密度函数
    private double normalPDF(double x, double mean, double stdDev) {
        double exponent = -Math.pow(x - mean, 2) / (2 * Math.pow(stdDev, 2));
        return (1 / (stdDev * Math.sqrt(2 * Math.PI))) * Math.exp(exponent);
    }
}
