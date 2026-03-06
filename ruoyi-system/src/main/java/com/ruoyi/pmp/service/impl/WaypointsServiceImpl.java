package com.ruoyi.pmp.service.impl;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.ImgUtil;
import com.ruoyi.common.utils.file.FileUploadUtils;
import com.ruoyi.common.utils.file.MinioUtil;
import com.ruoyi.common.utils.uuid.SnowFlakeUtil;
import com.ruoyi.pmp.domain.Waypoints;
import com.ruoyi.pmp.mapper.WaypointsMapper;
import com.ruoyi.pmp.service.IWaypointsService;
import io.minio.messages.Metadata;
import lombok.Cleanup;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.web.multipart.MultipartFile;


/**
 * 无人机航点Service业务层处理
 *
 * @author ruoyi
 * @date 2025-03-25
 */
@Service
public class WaypointsServiceImpl extends ServiceImpl<WaypointsMapper, Waypoints> implements IWaypointsService
{



    @Autowired
    private WaypointsMapper waypointsMapper;

    @Override
    public AjaxResult getInfoToWeb() {
        List<Waypoints> waypoints = waypointsMapper.selectList(new LambdaQueryWrapper<Waypoints>().orderByAsc(Waypoints::getId));
        return AjaxResult.success(waypoints);
    }

    /**
     * 查询无人机航点
     *
     * @param id 无人机航点主键
     * @return 无人机航点
     */
    @Override
    public Waypoints selectWaypointsById(Long id)
    {
        return waypointsMapper.selectById(id);
    }

    /**
     * 查询无人机航点列表
     *
     * @param waypoints 无人机航点
     * @return 无人机航点
     */
    @Override
    public List<Waypoints> selectWaypointsList(Waypoints waypoints)
    {
        LambdaQueryWrapper<Waypoints> queryWrapper = new LambdaQueryWrapper<>();
        if (waypoints.getLabel() != null && !waypoints.getLabel().isEmpty()) {
            queryWrapper.like(Waypoints::getLabel, waypoints.getLabel());
        }
        if (StringUtils.isNotBlank(waypoints.getProjectName())) {
            queryWrapper.like(Waypoints::getProjectName, waypoints.getProjectName());
        }
        queryWrapper.orderByDesc(Waypoints::getId);
        return waypointsMapper.selectList(queryWrapper);
    }

    /**
     * 新增无人机航点
     *
     * @param waypoints 无人机航点
     * @return 结果
     */
    @Override
    public int insertWaypoints(Waypoints waypoints)
    {
            return waypointsMapper.insert(waypoints);
    }

    /**
     * 修改无人机航点
     *
     * @param waypoints 无人机航点
     * @return 结果
     */
    @Override
    public int updateWaypoints(Waypoints waypoints)
    {
        return waypointsMapper.updateById(waypoints);
    }

    /**
     * 批量删除无人机航点
     *
     * @param ids 需要删除的无人机航点主键
     * @return 结果
     */
    @Override
    public int deleteWaypointsByIds(Long[] ids)
    {
        List<Waypoints> waypoints = waypointsMapper.selectBatchIds(Arrays.asList(ids));
        for (Waypoints waypoint: waypoints) {
            MinioUtil.deleteObject(waypoint.getLabel());
        }
        return waypointsMapper.deleteBatchIds(Arrays.asList(ids));
    }
    /**
     * 删除无人机航点信息
     *
     * @param id 无人机航点主键
     * @return 结果
     */
    @Override
    public int deleteWaypointsById(Long id)
    {
        Waypoints waypoints = waypointsMapper.selectById(id);
        MinioUtil.deleteObject(waypoints.getLabel());
        return waypointsMapper.deleteById(id);
    }


    @Override
    public Map<String, Object> uploadDjiPhotos(MultipartFile[] files) {
        Map<String, Object> result = new HashMap<>();
        List<Map<String, Object>> successList = new ArrayList<>();
        List<Map<String, Object>> failList = new ArrayList<>();

        for (MultipartFile file : files) {
            try(InputStream inputStream = file.getInputStream()){
                // 校验文件类型
                if (!isImageFile(file)) {
                    addFailRecord(failList, file, "非图片格式");
                    continue;
                }
                // 存储文件
                //MinioUtil.putObject(file.getOriginalFilename(),inputStream);

                // 解析元数据
                Map<String, String> exifData = ImgUtil.readPicExifInfo(inputStream);
                if (!exifData.containsKey("GPS Longitude")) {
                    addFailRecord(failList, file, "缺少GPS元数据");
                    continue;
                }

                MinioUtil.putObject(file.getOriginalFilename(),inputStream);
                Waypoints waypoints = new Waypoints();
                waypoints.setId(SnowFlakeUtil.getId());
                waypoints.setLongitude(exifData.get("GPS Longitude") == null? null : dmsToDecimal(exifData.get("GPS Longitude")));
                waypoints.setLatitude(exifData.get("GPS Latitude") == null? null : dmsToDecimal(exifData.get("GPS Latitude")));
                waypoints.setAltitude(exifData.get("GPS Altitude") == null? null : parseAltitude(exifData.get("GPS Altitude")));
                waypoints.setLabel(file.getOriginalFilename());
                save(waypoints);
                // 构建成功记录
                Map<String, Object> success = new HashMap<>();
                success.put("fileName", file.getOriginalFilename());
                success.putAll(exifData);
                successList.add(success);

            } catch (Exception e) {
                e.printStackTrace();
                addFailRecord(failList, file, "解析失败: " + e.getMessage());
            }
        }

        result.put("success", successList.size());
        result.put("failed", failList.size());
        result.put("failedDetails", failList);
        return result;
    }

    private boolean isImageFile(MultipartFile file) {
        String contentType = file.getContentType();
        return contentType != null && contentType.startsWith("image/");
    }

    private void addFailRecord(List<Map<String, Object>> failList,
                               MultipartFile file, String reason) {
        Map<String, Object> fail = new HashMap<>();
        fail.put("fileName", file.getOriginalFilename());
        fail.put("reason", reason);
        failList.add(fail);
    }

    /**
     * 将度分秒格式转换为十进制数值
     * @param dmsStr 输入字符串（如 "22°23'23.24\""）
     * @return 十进制数值（如 22.389788）
     */
    public static double dmsToDecimal(String dmsStr) {
        // 统一替换中文符号和空格（兼容不同格式）
        String cleaned = dmsStr.replaceAll("[度|°]", "°")
                .replaceAll("[分|′|']", "'")
                .replaceAll("[秒|\"|″]", "\"")
                .replaceAll("\\s+", "");

        // 正则匹配度、分、秒
        Pattern pattern = Pattern.compile("([+-]?\\d+\\.?\\d*)°(\\d+\\.?\\d*)'(\\d+\\.?\\d*)\"");
        Matcher matcher = pattern.matcher(cleaned);
        if (matcher.find()) {
            double degrees = Double.parseDouble(matcher.group(1));
            double minutes = Double.parseDouble(matcher.group(2));
            double seconds = Double.parseDouble(matcher.group(3));
            return degrees + minutes / 60 + seconds / 3600;
        } else {
            throw new IllegalArgumentException("无效的度分秒格式: " + dmsStr);
        }
    }


    private static double parseAltitude(String altitudeStr) {
        if (altitudeStr.toLowerCase().contains("metres")) {
            return Double.parseDouble(altitudeStr.replaceAll("[^0-9.]", ""));
        } else if (altitudeStr.toLowerCase().contains("feet")) {
            double feet = Double.parseDouble(altitudeStr.replaceAll("[^0-9.]", ""));
            return feet * 0.3048; // 英尺转米（1英尺=0.3048米）
        } else {
            throw new IllegalArgumentException("未知高度单位: " + altitudeStr);
        }
    }

}
