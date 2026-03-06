package com.ruoyi.common.utils.api;

import com.alibaba.fastjson.JSONObject;
import com.google.common.collect.Maps;
import com.ruoyi.common.core.domain.entity.MApp;
import com.ruoyi.common.core.redis.RedisCache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;
import java.util.concurrent.TimeUnit;

@Component
public class ServerUtil {

    @Autowired
    private RedisCache redisCache;

    public static final long MAX_VALID_TIME_MINUTE = 1; // 请求最长有效时间，以分钟为单位
    public static final Integer MAX_VALID_NONCE_MINUTE = 1; // NONCE最长有效时间，以分钟为单位

    public Map<String,Object> serverVerify(Map<String,Object> parameterMap, Map<String,String> headerMap, MApp app){
        HashMap<String, Object> resultMap = new HashMap<>();

        String sign = AppUtils.getSHA256Str(JSONObject.toJSONString(parameterMap));
        if (!sign.equals(headerMap.get("sign"))) {
            resultMap.put("code",401);
            resultMap.put("msg","参数被修改！");
            return  resultMap;
        }


        // 从header中获取相关信息，其中appSecret需要自己根据传过来的appId来获取
        String appId = headerMap.get("appId");
        String appSecret = app.getAppSecret();
        String nonce = headerMap.get("nonce");
        String timestamp = headerMap.get("timestamp");


        // 请求时间有效期校验
        long now = LocalDateTime.now().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        if ((now - Long.parseLong(timestamp)) / 1000 / 60 >= MAX_VALID_TIME_MINUTE) {
            resultMap.put("code",401);
            resultMap.put("msg","请求过期！");
            return resultMap;
        }




        // nonce有效性判断
        String nonceKey = appId + "_" + nonce;
        if (!redisCache.hasKey(nonceKey)) {
            redisCache.setCacheObject(nonceKey,"1",MAX_VALID_NONCE_MINUTE, TimeUnit.MICROSECONDS);
        }else{
            resultMap.put("code",401);
            resultMap.put("msg","请求不可重复使用！");
            return resultMap;
        }
//        String str = redisCache.getIfPresent(appId + "_" + nonce);
//        if (Objects.nonNull(str)) {
//            resultMap.put("code",401);
//            resultMap.put("msg","请求不可重复使用！");
//        }
//        redisCache.put(appId + "_" + nonce, "1");

        // 按照同样的方式生成appSign，然后使用公钥进行验签
        Map<String, String> data = Maps.newHashMap();
        data.put("appId", appId);
        data.put("nonce", nonce);
        data.put("sign", sign);
        data.put("timestamp", timestamp);
        Set<String> keySet = data.keySet();
        String[] keyArray = keySet.toArray(new String[keySet.size()]);
        Arrays.sort(keyArray);
        StringBuilder sb = new StringBuilder();
        for (String k : keyArray) {
            if (data.get(k).trim().length() > 0) // 参数值为空，则不参与签名
                sb.append(k).append("=").append(data.get(k).trim()).append("&");
        }
        sb.append("appSecret=").append(appSecret);


        try {
            AppUtils.verifySignature(sb.toString(), app.getAppPublicSecret(), headerMap.get("appSign"));
        } catch (Exception e) {
            throw new RuntimeException("签名验证失败！");
        }

        resultMap.put("code",200);
        resultMap.put("msg","成功");

        System.out.println("【提供方】验证通过！");
        return resultMap;
    }
}
