package com.ruoyi.pmp.service;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.pmp.domain.Waypoints;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;


/**
 * 无人机航点Service接口
 * 
 * @author ruoyi
 * @date 2025-03-25
 */
public interface IWaypointsService 
{
    /**
     * 查询无人机航点
     * 
     * @param id 无人机航点主键
     * @return 无人机航点
     */
    public Waypoints selectWaypointsById(Long id);

    /**
     * 查询无人机航点列表
     * 
     * @param waypoints 无人机航点
     * @return 无人机航点集合
     */
    public List<Waypoints> selectWaypointsList(Waypoints waypoints);

    /**
     * 新增无人机航点
     * 
     * @param waypoints 无人机航点
     * @return 结果
     */
    public int insertWaypoints(Waypoints waypoints);

    /**
     * 修改无人机航点
     * 
     * @param waypoints 无人机航点
     * @return 结果
     */
    public int updateWaypoints(Waypoints waypoints);

    /**
     * 批量删除无人机航点
     * 
     * @param ids 需要删除的无人机航点主键集合
     * @return 结果
     */
    public int deleteWaypointsByIds(Long[] ids);

    /**
     * 删除无人机航点信息
     * 
     * @param id 无人机航点主键
     * @return 结果
     */
    public int deleteWaypointsById(Long id);

    AjaxResult getInfoToWeb();

    Map<String, Object> uploadDjiPhotos(MultipartFile[] files);
}
