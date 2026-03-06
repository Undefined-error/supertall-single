package com.ruoyi.common.utils.remote;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.remote.entity.TokenEntity;
import okhttp3.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class Token {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    private static RedisCache redisCache;

    private final static String APPID = "appid";

    private final static String REDIS_TOKEN_KEY = "remote_token";

    private final static String SECRET_KEY = "appsecret";

    private static String URL;

    @Value("${remote}")
    public void setRemote(String remote) {
        URL = remote;
    }

    @Autowired
    public void setRedisCache(RedisCache redisCache) {
        Token.redisCache = redisCache;
    }

    private  static void setToken() throws IOException {

        OkHttpClient client = new OkHttpClient();
        Request request = new Request.Builder()
                .url(URL + "/oauth2/token")
                .addHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_FORM_URLENCODED_VALUE)
                .post(new FormBody.Builder()
                        .add("grant_type", "client_credentials")
                        .add("client_id", APPID)
                        .add("client_secret", SECRET_KEY).build())
                .build();
        Call call = client.newCall(request);
        Response response = call.execute();
        if(response.code() == 200){
            if (response.body() != null) {
                TokenEntity tokenEntity = objectMapper.readValue(response.body().bytes(), TokenEntity.class);
                redisCache.setCacheObject(REDIS_TOKEN_KEY, tokenEntity, tokenEntity.getExpiresIn(), TimeUnit.SECONDS);
            }
        }
    };

    public static TokenEntity getToken() throws IOException {

        TokenEntity tokenEntity = redisCache.getCacheObject(REDIS_TOKEN_KEY);

        if(tokenEntity == null){
            setToken();
            tokenEntity = redisCache.getCacheObject(REDIS_TOKEN_KEY);
        }
        return tokenEntity;
    }

}
