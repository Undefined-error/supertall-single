package com.ruoyi.common.utils.api;


import com.alibaba.fastjson.JSONObject;
import com.google.common.collect.Maps;
import com.ruoyi.common.utils.StringUtils;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;


public class ClientUtil {


    private static String APPID;
    private static String APPSECRET;

    private ClientUtil(){};

    public static void init(String appId, String appSecret) {
        APPID = appId;
        APPSECRET = appSecret;
    }

    public  static  String send(String url, Map<String, String> param){
        if(StringUtils.isEmpty(APPID) || StringUtils.isEmpty(APPSECRET)){
            return null;
        }

        HashMap<String, String> header = new HashMap<>();
        // 使用sha256的方式生成签名
        String sign = AppUtils.getSHA256Str(JSONObject.toJSONString(param));

        String nonce = AppUtils.generateRandomString();

        String timestamp = String.valueOf(System.currentTimeMillis());

        Map<String, String> data = Maps.newHashMap();
        data.put("appId", APPID);
        data.put("nonce",nonce );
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
        sb.append("appSecret=").append(APPSECRET);
        System.out.println("【请求方】拼接后的参数：" + sb);
        System.out.println();
        
        String appSign = AppUtils.signature(APPSECRET, sb.toString());
        System.out.println("【请求方】appSign：" + appSign);
        System.out.println();

        header.put("appId",APPID);
        header.put("appSign",appSign);
        header.put("nonce",nonce);
        header.put("sign",sign);
        header.put("timestamp",timestamp);

        return sendPost(url,param,header);
    }


    /**
     * 向指定 URL 发送POST方法的请求
     *
     * @param targetUrl
     *            发送请求的 URL
     * @param param
     *            请求参数
     * @return 所代表远程资源的响应结果
     */
    private static String sendPost(String targetUrl, Map<String, String> param,Map<String, String> headers) {
        HttpURLConnection connection = null;
        StringBuilder response = new StringBuilder();
        String jsonInput = buildJson(param);
        try {
            // 创建URL对象
            URL url = new URL(targetUrl);
            // 打开连接
            connection = (HttpURLConnection) url.openConnection();
            // 设置请求方法为POST
            connection.setRequestMethod("POST");
            // 设置允许输出
            connection.setDoOutput(true);
            // 设置请求头
            connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            connection.setRequestProperty("Accept", "application/json");

            connection.setRequestProperty("appId",headers.get("appId"));
            connection.setRequestProperty("appSign",headers.get("appSign"));
            connection.setRequestProperty("nonce",headers.get("nonce"));
            connection.setRequestProperty("sign",headers.get("sign"));
            connection.setRequestProperty("timestamp",headers.get("timestamp"));

            // 写入请求体
            try(OutputStream os = connection.getOutputStream()) {
                byte[] input = jsonInput.getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
            }

            // 读取响应
            int responseCode = connection.getResponseCode();
            System.out.println("返回码 :: " + responseCode);

            if (responseCode == HttpURLConnection.HTTP_OK) { // success
                try(BufferedReader br = new BufferedReader(
                        new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
                    String responseLine = null;
                    while ((responseLine = br.readLine()) != null) {
                        response.append(responseLine.trim());
                    }
                    System.out.println(response);
                }
            } else {
                System.out.println("POST请求失败");
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
        return response.toString();
    }



    private static String buildJson(Map<String, String> param) {
        StringBuilder json = new StringBuilder("{");
        for (Map.Entry<String, String> entry : param.entrySet()) {
            json.append("\"").append(entry.getKey()).append("\":\"").append(entry.getValue()).append("\",");
        }
        if (json.length() > 1) {
            json = json.deleteCharAt(json.length() - 1);
        }
        json.append("}");
        return json.toString();
    }

}
