package com.ruoyi.web.controller.system;


import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.MApp;
import com.ruoyi.common.utils.api.ServerUtil;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.system.service.IMAppService;
import io.swagger.annotations.ApiOperation;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.ServletInputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@RestController
@RequestMapping("/open")
public class OpenApiController {


    @Autowired
    private IMAppService mAppService;

    @Resource
    private ServerUtil serverUtil;

    private static final String VALID_TOKEN = "eec0e6c281bc40b68190a46804f00648" ;

    @PostMapping("/receiveHandleData")
    public AjaxResult receiveHandleData(HttpServletRequest request, HttpServletResponse rsp, @RequestHeader Map<String, String> headers) throws IOException {
        String token = headers.get("token");
        if (StringUtils.isBlank(token) || !token.trim().equals(VALID_TOKEN)) {
            return AjaxResult.error("token校验失败");
        }
        return AjaxResult.success("数据接收成功");
//        try (InputStream inputStream = request.getInputStream()){
//            InputStreamReader inputStreamReader = new InputStreamReader(inputStream, "utf-8");
//            BufferedReader br = new BufferedReader(inputStreamReader);
//            StringBuffer sb = new StringBuffer("");
//            String temp;
//            while ((temp = br.readLine()) != null) {
//                sb.append(temp);
//            }
//            inputStreamReader.close();
//            br.close();
//            String params = sb.toString();
//            //这个就是最终数据
//            //System.out.println("接收到数据:"+params);
//            mAppService.handleData(params);
//        } catch (Exception e) {
//            System.out.println(e.getMessage());
//        }
//
//
//        return AjaxResult.success("数据接收成功");
    }


    //  如果请求头必须存在但实际未提供，会导致400错误响应。 需要搞一个拦截器，要求加上指定头部。已经添加

    @ApiOperation(value = "开放接口2" , tags = "OpenApi",nickname = "api:test1")
    @PostMapping("/receiveData")
    public AjaxResult receiveData(@RequestBody Map<String, Object> query, @RequestHeader Map<String, String> headers) throws IOException {
        // 头部参数集合
        Map<String,String> headerMap = new HashMap<>();
        //headers的key全部是小写
        headerMap.put("appId",headers.get("appid"));
        headerMap.put("sign",headers.get("sign"));
        MApp app = mAppService.selectMAppByAppId(headers.get("appid"));
        if(app==null){
            return new AjaxResult(401,"无此平台注册信息");
        }
        headerMap.put("appSign",headers.get("appsign"));
        headerMap.put("nonce",headers.get("nonce"));
        headerMap.put("timestamp",headers.get("timestamp"));
        Map<String, Object> result = serverUtil.serverVerify(query, headerMap, app);
        if((Integer) result.get("code") != 200){
            return new AjaxResult((Integer) result.get("code"),(String) result.get("msg"));
        }
        try {
            if (SpringUtils.getActiveProfile().equals("dev")){
                writeString(JSONObject.toJSONString(query),"/usr/local/cay/receiveDataCAY.txt");
            }else {
                writeString(JSONObject.toJSONString(query),"/usr/local/cay/receiveDataCAY.txt");
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("接收到数据:"+query);

        return new AjaxResult((Integer) result.get("code"),"消息接收成功");
    }

    public void writeString(String str,String filePath) throws IOException {
        if (StringUtils.isBlank(str)) {
            return;
        }
        BufferedWriter writer =  new BufferedWriter(new FileWriter(filePath, true));;
        try {
            writer.write(str);
            // 为每个新字符串添加新行，避免都在同一行
            writer.newLine();
            // 确保数据立即写入文件
            writer.flush();
            close(writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void close(BufferedWriter writer) {
        try {
            if (writer!= null) {
                writer.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}

