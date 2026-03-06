package com.ruoyi.pmp.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.file.MinioUtil;
import com.ruoyi.common.utils.uuid.SnowFlakeUtil;
import com.ruoyi.common.utils.uuid.UUID;
import com.ruoyi.pmp.domain.CurtainWallEvaluation;
import com.ruoyi.pmp.domain.CurtainWallValue;
import com.ruoyi.pmp.domain.Project;
import com.ruoyi.pmp.domain.dto.CurtainWallValueFileDto;
import com.ruoyi.pmp.domain.dto.CurtainWallValueRemoveFileDto;
import com.ruoyi.pmp.domain.vo.CurtainWallListVo;
import com.ruoyi.pmp.domain.vo.CurtainWallVo;
import com.ruoyi.pmp.domain.vo.CurtainWallWebVo;
import com.ruoyi.pmp.mapper.CurtainWallEvaluationMapper;
import com.ruoyi.pmp.mapper.ProjectMapper;
import com.ruoyi.pmp.service.CurtainWallEvaluationService;
import com.ruoyi.pmp.service.CurtainWallValueService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

/**
 * @author lll
 * @date 2025/03/14
 */
@Service
@Slf4j
public class CurtainWallEvaluationServiceImpl extends ServiceImpl<CurtainWallEvaluationMapper, CurtainWallEvaluation> implements CurtainWallEvaluationService {

    @Autowired
    private CurtainWallEvaluationMapper curtainWallEvaluationMapper;

    @Autowired
    private CurtainWallValueService curtainWallValueService;

    @Autowired
    private ProjectMapper projectMapper;


    @Override
    @Transactional(rollbackFor = Exception.class)
    public int addOrUpdate( List<CurtainWallEvaluation> curtainWallEvaluationList) {
        List<CurtainWallValue> curtainWallValueList = new ArrayList<>();
        for (CurtainWallEvaluation curtainWallEvaluation:curtainWallEvaluationList ){
            curtainWallValueList.add(curtainWallEvaluation.getCurtainWallValue());
            if (ObjectUtils.isNotEmpty(curtainWallEvaluation.getChild())){
                for (CurtainWallEvaluation child:curtainWallEvaluation.getChild()){
                    curtainWallValueList.add(child.getCurtainWallValue());
                }
            }
        }
        return curtainWallValueService.saveOrUpdateBatch(curtainWallValueList) ? 1 : 0;
    }


    @Override
    public AjaxResult uploadImage(CurtainWallValueFileDto curtainWallValueFileDto) throws IOException {
        List<MultipartFile> multipartFileList = curtainWallValueFileDto.getFiles();
        //修改数据库存储key的字段
        Long id = curtainWallValueFileDto.getId();
        for (MultipartFile multipartFile : multipartFileList) {
            String fileName = multipartFile.getOriginalFilename().toLowerCase(Locale.ROOT);
            if (!(fileName.endsWith(".jpg") || fileName.endsWith(".jpeg") || fileName.endsWith(".png"))) {
                throw new ServiceException("请上传 jpg,jpeg,png格式的图片文件!");
            }
            String key = UUID.randomUUID().toString().replaceAll("-", "");
            try (InputStream inputStream =multipartFile.getInputStream()){
                MinioUtil.putObject(key,inputStream);
            }
            //id为空就是新增   id不为空就是修改
            if (ObjectUtils.isEmpty(id)){
                 id = SnowFlakeUtil.getId();
                 CurtainWallValue curtainWallValue = new CurtainWallValue();
                 curtainWallValue.setId(id);
                 curtainWallValue.setCreateTime(new Date());
                 curtainWallValue.setEvaluationId(curtainWallValueFileDto.getEvaluationId());
                 curtainWallValue.setProjectId(curtainWallValueFileDto.getProjectId());
                 curtainWallValue.setFileKeys(key);

                 curtainWallValueService.save(curtainWallValue);
            }else {
                CurtainWallValue curtainWallValue = curtainWallValueService.getById(id);
                if (ObjectUtils.isEmpty(curtainWallValue)){
                    throw new ServiceException("上传的id 数据已不存在");
                }
                String fileKeys = curtainWallValue.getFileKeys();
                if (StringUtils.isBlank(fileKeys)){
                    curtainWallValue.setFileKeys(key);
                }else {
                    fileKeys = fileKeys + "," + key;
                    curtainWallValue.setFileKeys(fileKeys);
                }
                curtainWallValueService.updateById(curtainWallValue);
            }
        }
        CurtainWallValue curtainWallValue = curtainWallValueService.getById(id);
        return AjaxResult.success("上传成功",curtainWallValue.getFileKeys());
    }

    @Override
    public AjaxResult deleteImage(CurtainWallValueRemoveFileDto curtainWallValueRemoveFileDto) {
        Long id = curtainWallValueRemoveFileDto.getId();
        String key = curtainWallValueRemoveFileDto.getKey();
        CurtainWallValue curtainWallValue = curtainWallValueService.getById(id);
        if (ObjectUtils.isEmpty(curtainWallValue)){
            throw new ServiceException("非法的 id , id 不存在");
        }
        String fileKeys = curtainWallValue.getFileKeys();
        if (StringUtils.isBlank(fileKeys)){
            throw new ServiceException("删除的文件已不存在!");
        }
        String[] split = fileKeys.split(",");
        List<String> fileKeyList = new ArrayList<>();
        for (String s : split) {
            if (!s.equals(key)) {
                fileKeyList.add(s);
            }else {
                MinioUtil.deleteObject(key);
            }
        }
        StringBuilder str = new StringBuilder();
        for (int i = 0; i < fileKeyList.size(); i++) {
            if (i == 0){
                str.append(fileKeyList.get(i));
            }else {
                str.append(",").append(fileKeyList.get(i));
            }
        }
        curtainWallValue.setFileKeys(str.toString());
        curtainWallValueService.updateById(curtainWallValue);
        return AjaxResult.success("文件删除成功");
    }

    @Override
    public AjaxResult getInfoByProjectId(Long projectId) {
        List<CurtainWallEvaluation> list = this.list(new QueryWrapper<CurtainWallEvaluation>());
        List<CurtainWallEvaluation> oneList = new ArrayList<>();
        List<CurtainWallValue> curtainWallValueList = curtainWallValueService.list(new QueryWrapper<CurtainWallValue>().eq("project_id", projectId));
        for (CurtainWallEvaluation curtainWallEvaluation : list) {
            curtainWallEvaluation.getCurtainWallValue().setProjectId(projectId);
            curtainWallEvaluation.getCurtainWallValue().setEvaluationId(curtainWallEvaluation.getId());
            if (curtainWallEvaluation.getParentId() == 0) {
                oneList.add(curtainWallEvaluation);
            }
        }
        for (CurtainWallEvaluation curtainWallEvaluation : list) {
            for (CurtainWallValue curtainWallValue:curtainWallValueList){
                if (curtainWallEvaluation.getId().equals(curtainWallValue.getEvaluationId())){
                    curtainWallEvaluation.setCurtainWallValue(curtainWallValue);
                }
            }
        }
        for (CurtainWallEvaluation curtainWallEvaluation : oneList) {
            List<CurtainWallEvaluation> twoList = new ArrayList<>();
            for (CurtainWallEvaluation curtainWallEvaluation1:list){
                if (curtainWallEvaluation.getId().equals(curtainWallEvaluation1.getParentId())) {
                    twoList.add(curtainWallEvaluation1);
                }
            }
            curtainWallEvaluation.setChild(twoList);
        }

        return AjaxResult.success(oneList);
    }

    @Override
    public AjaxResult getInfoToWeb() {
        List<CurtainWallVo> result = new ArrayList<>();
        //查询所有的项目
        List<Project> projectList = projectMapper.selectList(new LambdaQueryWrapper<Project>()
                .isNull(Project::getDeleteTime).eq(Project::getStatus, 1));
        //查询所有的一级指标
        List<CurtainWallWebVo> curtainWallWebVoList = curtainWallEvaluationMapper.selectOneListWebVo();
        //查询所有的二级指标
        List<CurtainWallWebVo> curtainWallTwoWebVoList = curtainWallEvaluationMapper.selectTowListWebVo();


        for (Project project:projectList){
            CurtainWallVo curtainWallVo = new CurtainWallVo();
            curtainWallVo.setProjectName(project.getName());
            //组装一级指标整体评价
            for (CurtainWallWebVo allEvaluate:curtainWallWebVoList){
                if (allEvaluate.getProjectId().equals(project.getId())){
                    curtainWallVo.setAllEvaluate(allEvaluate);
                }
            }
            //组装二级指标的评价
            List<CurtainWallWebVo> curtainWallWebVos = new ArrayList<>();

            for (CurtainWallWebVo allEvaluate:curtainWallTwoWebVoList){
                if (allEvaluate.getProjectId().equals(project.getId())){
                    curtainWallWebVos.add(allEvaluate);
                }
            }
            curtainWallVo.setTowEvaluate(curtainWallWebVos);
            result.add(curtainWallVo);
        }


        return AjaxResult.success(result);
    }

    @Override
    public AjaxResult getCurtainWallList() {
        List<CurtainWallListVo> result = new ArrayList<>();
        //查询所有的项目
        List<Project> projectList = projectMapper.selectList(new LambdaQueryWrapper<Project>()
                .isNull(Project::getDeleteTime).eq(Project::getStatus, 1));
        //查询所有的一级指标
        List<CurtainWallWebVo> curtainWallWebVoList = curtainWallEvaluationMapper.selectOneListWebVo();
        //查询所有的二级指标
        List<CurtainWallWebVo> curtainWallTwoWebVoList = curtainWallEvaluationMapper.selectTowListWebVo();

        for (Project project : projectList) {
            CurtainWallListVo curtainWallListVo = new CurtainWallListVo();
            curtainWallListVo.setProjectName(project.getName());

            // 组装一级指标整体评价
            for (CurtainWallWebVo allEvaluate : curtainWallWebVoList) {
                if (allEvaluate.getProjectId().equals(project.getId())) {
                    curtainWallListVo.setAllEvaluate(allEvaluate);
                }
            }

            // 组装二级指标的评价
            List<Double> evaluate = new ArrayList<>();
            List<String> name = new ArrayList<>();

            for (CurtainWallWebVo allEvaluate : curtainWallTwoWebVoList) {
                if (allEvaluate.getProjectId().equals(project.getId())) {
                    String evaluation = allEvaluate.getEvaluate();
                    switch (evaluation) {
                        case "C":
                            evaluate.add(33.0);
                            break;
                        case "B":
                            evaluate.add(66.0);
                            break;
                        case "A":
                            evaluate.add(100.0);
                            break;
                        default:
                            // 可以根据需要处理其他情况
                            break;
                    }
                    name.add(allEvaluate.getName()); // 假设CurtainWallWebVo有getName方法
                }
            }

            curtainWallListVo.setEvaluate(evaluate);
            curtainWallListVo.setName(name);
            result.add(curtainWallListVo);
        }

        return AjaxResult.success(result);
    }
}
