package com.ruoyi.web.controller.tool;


import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.MApp;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.api.ClientUtil;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@RestController
@RequestMapping("/test/api")
public class ApiTestController {
    @PostMapping("/send")
    public AjaxResult send(@RequestHeader("appid") String appid,@RequestHeader("appsecret") String appsecret ,@RequestBody SysUser user) {
        ClientUtil.init(appid,appsecret);
        HashMap<String, String> params = new HashMap<>();
        if(StringUtils.isNotEmpty(user.getUserName()))
            params.put("username",user.getUserName());
        if(StringUtils.isNotEmpty(user.getNickName()))
            params.put("nickname",user.getNickName());
        String send = ClientUtil.send("http://localhost:8080/dev-api/open/getUser", params);
        return AjaxResult.success("成功",send);
    }
}
