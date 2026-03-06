package com.ruoyi.common.core.domain.entity;

import com.baomidou.mybatisplus.annotation.TableId; //添加
import com.baomidou.mybatisplus.annotation.TableName; //添加
import lombok.Data; //添加
import java.io.Serializable; //添加
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 m_app
 *
 * @author ruoyi
 * @date 2024-11-07
 */
@Data //添加
@TableName("m_app") //添加
public class MApp extends BaseEntity implements Serializable //修改
{
    private static final long serialVersionUID = 1L;

    /** ID */
    //添加
    @TableId
    private String id;

    /** 唯一第三方平台ID */
    @Excel(name = "唯一第三方平台ID")
    private String appId;

    /** 用来签名的密钥 */
    @Excel(name = "用来签名的密钥")
    private String appSecret;

    /** 名称 */
    @Excel(name = "名称")
    private String appName;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    /** 公钥验证 */
    @Excel(name = "公钥验证")
    private String appPublicSecret;


}