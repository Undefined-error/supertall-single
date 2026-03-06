package com.ruoyi.pmp.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.ruoyi.system.domain.AttachFile;
import com.ruoyi.validatedGroups.InsertValidated;
import com.ruoyi.validatedGroups.UpdateValidated;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.Date;

@Data
@TableName(autoResultMap = true)
public class InvalidationOfWarningRecords {

    @NotNull(groups = {UpdateValidated.class}, message = "ID不能为空")
    private Long id;

    @NotNull(message = "告警ID不能为空", groups = {InsertValidated.class})
    private Long alertInfoId;

    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<AttachFile> media;

    @NotNull(message = "消警记录不能为空", groups = {InsertValidated.class})
    private String mark;

    @NotNull(message = "抄送不能为空", groups = {InsertValidated.class})
    private Long copyFor;

    private Date createTime;

}
