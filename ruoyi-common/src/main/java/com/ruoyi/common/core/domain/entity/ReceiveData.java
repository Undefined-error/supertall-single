package com.ruoyi.common.core.domain.entity;

import lombok.Data;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Data
public class ReceiveData {
    private String deviceId;
    private String type;
    private String identifier;
    private Map<String, Object> data;


    public static void main(String[] args) {
        String str = "{deviceId=17328611296660dza240401240000011d, type=property, identifier=report, data={zx_zz4=25.4, zx_zz3=25.1, zx_zz2=24.9, zx_zz1=25, zx_sz4=-261.105, zx_sz3=-321.8116, zx_sz2=94.0252, zx_sz1=3212594.5559}}";
        ReceiveData receiveData = parseReceiveData(str);
        System.out.println(receiveData.getDeviceId());
        System.out.println(receiveData.getType());
        System.out.println(receiveData.getIdentifier());
        System.out.println(receiveData.getData());
    }

    public static ReceiveData parseReceiveData(String str) {
        ReceiveData receiveData = new ReceiveData();
        Pattern pattern = Pattern.compile("deviceId=(.*?), type=(.*?), identifier=(.*?), data=(.*)}");
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            receiveData.setDeviceId(matcher.group(1));
            receiveData.setType(matcher.group(2));
            receiveData.setIdentifier(matcher.group(3));
            String dataStr = matcher.group(4);
            Map<String, Object> dataMap = new HashMap<>();
            Pattern dataPattern = Pattern.compile("(\\w+)=([^,}]+)");
            Matcher dataMatcher = dataPattern.matcher(dataStr);
            while (dataMatcher.find()) {
                dataMap.put(dataMatcher.group(1), dataMatcher.group(2));
            }
            receiveData.setData(dataMap);
        }
        return receiveData;
    }
}