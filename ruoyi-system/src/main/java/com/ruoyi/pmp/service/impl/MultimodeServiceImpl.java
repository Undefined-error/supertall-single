package com.ruoyi.pmp.service.impl;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.uuid.SnowFlakeUtil;
import com.ruoyi.pmp.domain.RangeValue;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.Range;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl; //添加
import com.ruoyi.pmp.mapper.MultimodeMapper;
import com.ruoyi.pmp.domain.Multimode;
import com.ruoyi.pmp.service.IMultimodeService;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 * 多阶多模Service业务层处理
 *
 * @author ruoyi
 * @date 2025-07-08
 */
@Service
public class MultimodeServiceImpl extends ServiceImpl<MultimodeMapper, Multimode> implements IMultimodeService //修改
{
    @Autowired
    private MultimodeMapper multimodeMapper;

    @Autowired
    private RedisCache redisCache;


    //不可变列表存储区间
    public static final RangeValue HYDROSTATIC_VALID_RANGES = new RangeValue();
    public static final RangeValue INCLINATOR_VALID_RANGES = new RangeValue();
    public static final RangeValue STRESSOMETER_VALID_RANGES = new RangeValue();
    static {
        //-1.0367 ➜ 0.2855
        HYDROSTATIC_VALID_RANGES.setName("沉降值有效区间（设备DZR20240637/通道2）");
        HYDROSTATIC_VALID_RANGES.setMax(0.2855);
        HYDROSTATIC_VALID_RANGES.setMin(-1.0367);

        INCLINATOR_VALID_RANGES.setName("倾斜值有效区间（设备DRG24080083/x轴）");
        INCLINATOR_VALID_RANGES.setMin(-0.001);
        INCLINATOR_VALID_RANGES.setMax(0.0044);

        STRESSOMETER_VALID_RANGES.setName("应变值有效区间（设备DZA24040222通道3）");
        STRESSOMETER_VALID_RANGES.setMin(-3.42);
        STRESSOMETER_VALID_RANGES.setMax(3.4209);
    }

    /**
     * 查询多阶多模
     *
     * @param id 多阶多模主键
     * @return 多阶多模
     */
    @Override
    public Multimode selectMultimodeById(String id)
    {
        return multimodeMapper.selectMultimodeById(id);
    }

    /**
     * 查询多阶多模列表
     *
     * @param multimode 多阶多模
     * @return 多阶多模
     */
    @Override
    public List<Multimode> selectMultimodeList(Multimode multimode) {
        List<Multimode> list = multimodeMapper.selectMultimodeList(multimode);
        list.forEach(i->{
            i.setOld(roundToFourDecimals(i.getOld()));
            i.setAfter(roundToFourDecimals(i.getAfter()));
        });
        return list;
    }

    /**
     * 新增多阶多模
     *
     * @param multimode 多阶多模
     * @return 结果
     */
    @Override
    public int insertMultimode(Multimode multimode)
    {
            return multimodeMapper.insertMultimode(multimode);
    }

    /**
     * 修改多阶多模
     *
     * @param multimode 多阶多模
     * @return 结果
     */
    @Override
    public int updateMultimode(Multimode multimode)
    {
        return multimodeMapper.updateMultimode(multimode);
    }

    /**
     * 批量删除多阶多模
     *
     * @param ids 需要删除的多阶多模主键
     * @return 结果
     */
    @Override
    public int deleteMultimodeByIds(String[] ids)
    {
        return multimodeMapper.deleteMultimodeByIds(ids);
    }

    /**
     * 删除多阶多模信息
     *
     * @param id 多阶多模主键
     * @return 结果
     */
    @Override
    public int deleteMultimodeById(String id)
    {
        return multimodeMapper.deleteMultimodeById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AjaxResult importExcel(MultipartFile file, String type) {
        try (InputStream is = file.getInputStream()) {

            List<Multimode> list = parseMultimodeExcel(is,type);
            List<Double> doubleList = list.stream().map(Multimode::getOld).collect(Collectors.toList());

            // 均值
            double mean = calculateMean(doubleList);
            // 总体标准差
            //double stdDev = calculateStdDev(doubleList, mean);
            double lowerBound = 0;
            double upperBound = 0;
            // 计算上下限
            if ("1".equals(type)){
                lowerBound = INCLINATOR_VALID_RANGES.getMin();
                upperBound = INCLINATOR_VALID_RANGES.getMax();
            }else if ("2".equals(type)){
                lowerBound = HYDROSTATIC_VALID_RANGES.getMin();
                upperBound = HYDROSTATIC_VALID_RANGES.getMax();
            }else if ("3".equals(type)){
                lowerBound = STRESSOMETER_VALID_RANGES.getMin();
                upperBound = STRESSOMETER_VALID_RANGES.getMax();
            }

            //遍历数据修正无效数据并获取无效数据消息信息
            List<String> invalidMessages = new ArrayList<>();
            List<Multimode> result = correctData(list, lowerBound, upperBound, mean,invalidMessages);
            //标识之前数据为删除
            QueryWrapper<Multimode> multimodeQueryWrapper = new QueryWrapper<>();
            multimodeQueryWrapper.eq("del", 0);
            multimodeQueryWrapper.eq("category",Integer.parseInt(type));
            this.remove(multimodeQueryWrapper);
            //存储数据
            saveBatch(result);

            // 处理订单数据
            return AjaxResult.success("成功导入数据: " + list.size() + " 条");

        } catch (Exception e) {
            return AjaxResult.error("导入失败: " + e.getMessage());
        }
    }

    @Override
    public AjaxResult getImportMsg() {
        AjaxResult success = AjaxResult.success();
        success.put("hydrostatic",HYDROSTATIC_VALID_RANGES);
        success.put("inclinator",INCLINATOR_VALID_RANGES);
        success.put("stressometer",STRESSOMETER_VALID_RANGES);
        long count = this.count(new LambdaQueryWrapper<Multimode>()
                .eq(Multimode::getDel, 0)
                .eq(Multimode::getEffective, 0));
        success.put("errorNum",count);
        return success;
    }

    public List<Multimode> correctData(List<Multimode> dataList, double lowerBound, double upperBound, double mean, List<String> invalidMessages) {

        int n = dataList.size();

        for (int i = 0; i < n; i++) {
            Multimode multimode = dataList.get(i);
            multimode.setMaxValue(upperBound);
            multimode.setMinValue(lowerBound);
            double value = multimode.getOld();

            // 如果值在范围内，直接使用
            if (value >= lowerBound && value <= upperBound) {
                continue;
            }

            StringBuilder invalidMessage = new StringBuilder();
            // 尝试获取有效邻居值
            List<Multimode> neighbors = getValidNeighbors(dataList, i, lowerBound, upperBound);
            invalidMessage.append("第").append(i+2).append("行第1列：").append(value).append("(监测数据异常,不在有效区间)");
            // 计算修正值
            double correctedValue;
            if (!neighbors.isEmpty()) {
                correctedValue = neighbors.stream()
                        .mapToDouble(Multimode::getOld)
                        .average()
                        .orElse(mean);
            } else {
                correctedValue = mean;
            }
            invalidMessages.add(invalidMessage.toString());
            multimode.setAfter(correctedValue);
            multimode.setEffective(0);
        }

        return dataList;
    }

    private List<Multimode> getValidNeighbors(List<Multimode> dataList, int currentIndex,
                                           double lowerBound, double upperBound) {
        List<Multimode> neighbors = new ArrayList<>();
        int n = dataList.size();
        int count = 0;
        // 最多获取10个有效邻居值
        int maxNeighbors = 10;

        // 向前查找有效值
        for (int i = currentIndex - 1; i >= 0 && count < maxNeighbors; i--) {
            double val = dataList.get(i).getOld();
            if (val >= lowerBound && val <= upperBound) {
                neighbors.add(dataList.get(i));
                count++;
            }
        }

        // 向后查找有效值
        for (int i = currentIndex + 1; i < n && count < maxNeighbors; i++) {
            double val = dataList.get(i).getOld();
            if (val >= lowerBound && val <= upperBound) {
                neighbors.add(dataList.get(i));
                count++;
            }
        }

        // 如果有效值不足，尝试向另一个方向查找
        if (neighbors.size() < maxNeighbors) {
            // 优先向前查找更多值
            for (int i = currentIndex - 1; i >= 0 && neighbors.size() < maxNeighbors; i--) {
                double val = dataList.get(i).getOld();
                if (val >= lowerBound && val <= upperBound && !neighbors.contains(val)) {
                    neighbors.add(dataList.get(i));
                }
            }

            // 向后查找更多值
            if (neighbors.size() < maxNeighbors) {
                for (int i = currentIndex + 1; i < n && neighbors.size() < maxNeighbors; i++) {
                    double val = dataList.get(i).getOld();
                    if (val >= lowerBound && val <= upperBound && !neighbors.contains(val)) {
                        neighbors.add(dataList.get(i));
                    }
                }
            }
        }

        return neighbors;
    }

    private List<Multimode> parseMultimodeExcel(InputStream is,String type) throws IOException, ParseException {
        List<Multimode> list = new ArrayList<>();
        Workbook workbook = WorkbookFactory.create(is);
        Sheet sheet = workbook.getSheetAt(0);
        Integer iType = Integer.valueOf(type);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
        String uid = UUID.randomUUID().toString().replaceAll("-", "");
        for (Row row : sheet) {
            if (row.getRowNum() == 0) {
                // 跳过标题行
                continue;
            }
            String doubleValue = getSafeValue(row.getCell(0));
            String stringTime = getSafeValue(row.getCell(1));
            if (StringUtils.isBlank(doubleValue) || StringUtils.isBlank(stringTime)) {
                continue;
            }

            Multimode multimode = new Multimode();
            multimode.setId(SnowFlakeUtil.getId());
            multimode.setOld(roundToFourDecimals(Double.valueOf(doubleValue)));
            multimode.setTime(simpleDateFormat.parse(stringTime));
            multimode.setCategory(iType);
            multimode.setUid(uid);

            list.add(multimode);
        }
        return list;
    }

    // 辅助方法
    /**
     * 保留四位小数（四舍五入）
     * @param value 原始Double值
     * @return 保留四位小数后的Double值（为null时返回null）
     */
    public static Double roundToFourDecimals(Double value) {
        if (value == null) return null;
        return BigDecimal.valueOf(value)
                .setScale(4, RoundingMode.HALF_UP)
                .doubleValue();
    }

    public String getSafeValue(Cell cell) {
        if (cell == null || cell.getCellType() == CellType.BLANK) {
            return "";
        }
        switch (cell.getCellType()) {
            case NUMERIC:
                return String.valueOf(cell.getNumericCellValue());

            case STRING:
                String raw = cell.getStringCellValue().replaceAll("[^\\d.]", "");
                try {
                    return raw;
                } catch (NumberFormatException e) {
                    return "";
                }
            case FORMULA:
                FormulaEvaluator eval = cell.getSheet().getWorkbook().getCreationHelper().createFormulaEvaluator();
                CellValue evalResult = eval.evaluate(cell);
                if (evalResult.getCellType() == CellType.NUMERIC) {
                    return String.valueOf(evalResult.getNumberValue());
                }
                // Handle other formula result types if needed
                return "";

            default:
                return "";
        }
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


    @Override
    public AjaxResult deleteMultimodeByType(String type) {
        if (StringUtils.isBlank(type)) {
            throw new ServiceException("选择类型不能为空");
        }
        //标识之前数据为删除
        QueryWrapper<Multimode> multimodeQueryWrapper = new QueryWrapper<>();
        multimodeQueryWrapper.eq("del", 0);
        multimodeQueryWrapper.eq("category",Integer.parseInt(type));
        this.remove(multimodeQueryWrapper);
        return AjaxResult.success();
    }
}