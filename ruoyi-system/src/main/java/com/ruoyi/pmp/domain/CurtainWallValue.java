package com.ruoyi.pmp.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Date;

/**
 * @author lll
 * @date 2025/03/14
 */
@Data
@TableName("curtain_wall_value")
public class CurtainWallValue implements Serializable {

    @TableId
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;

    /**
     * 权重
     */
    @TableField("weight")
    private String weight;

    /**
     * 样本数量
     */
    @TableField("number_of_samples")
    private String numberOfSamples;


    @TableField("")
    private String failSamples;

    /**
     * 合格率
     */
    @TableField("true_rate")
    private String trueRate;

    /**
     * 文件存储key集合
     */
    @TableField("file_keys")
    private String fileKeys;

    /**
     * 评价
     */
    @TableField("overall_evaluation")
    private String overallEvaluation;

    /**
     * 关联CurtainWallEvaluation 的id
     */
    @TableField("evaluation_id")
    @NotNull(message = "evaluationId 不能为空")
    @JsonSerialize(using = ToStringSerializer.class)
    private Long evaluationId;

    @TableField("project_id")
    @NotNull(message = "projectId 不能为空")
    @JsonSerialize(using = ToStringSerializer.class)
    private Long projectId;

    @TableField("create_time")
    private Date createTime;

    @TableField("update_time")
    private Date updateTime;

    @TableField("create_by")
    private String createBy;

    @TableField("update_by")
    private String updateBy;
}
