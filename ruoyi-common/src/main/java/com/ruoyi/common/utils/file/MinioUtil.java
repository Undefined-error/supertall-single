package com.ruoyi.common.utils.file;


import io.minio.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.io.InputStream;
import java.util.UUID;

/**
 * minio工具类
 */
@Component
public class MinioUtil {

    private static String endpoint;

    private static String accessKey;

    private static String secretKey;

    private static String bucket;

    private static MinioClient instance;

    @PostConstruct
    public void init() {

        try {
            instance = new MinioClient.Builder().endpoint(endpoint).credentials(accessKey, secretKey).build();

            makeBucket(bucket);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    public static InputStream getStream(String objectName) {
        try {
            return instance.getObject(GetObjectArgs.builder().bucket(bucket).object(objectName).build());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }





    /**
     * 创建 bucket
     *
     * @param bucketName
     */
    public static void makeBucket(String bucketName) {
        try {

            boolean isExist =  instance.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());
            if (!isExist) {
                instance.makeBucket(MakeBucketArgs.builder().bucket(bucketName).build());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    /**
     * 文件上传
     *
     * @param objectName
     * @param stream
     */
    public static void putObject(String objectName, InputStream stream) {
        try {

            instance.putObject(PutObjectArgs.builder().bucket(bucket).object(objectName).stream(stream, stream.available(), -1).build());

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
    /**
     * 文件是否存在
     *
     * @param objectName
     */
    public static boolean existObject(String objectName) {

        try {
            instance.statObject(StatObjectArgs.builder().bucket(bucket).object(objectName).build());

            return true;

        } catch (Exception e) {
//            e.printStackTrace();
            return false;
        }
    }
    /**
     * 删除文件
     *
     * @param bucketName
     * @param objectName
     */
    public static void removeObject(String bucketName, String objectName) {
        try {

            instance.removeObject(RemoveObjectArgs.builder().bucket(bucketName).object(objectName).build());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteObject(String objectName) {
        try {
            instance.removeObject(RemoveObjectArgs.builder().bucket(bucket).object(objectName).build());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Value("${minio.endpoint}")
    public void setEndpoint(String endpoint) {
        MinioUtil.endpoint = endpoint;
    }

    @Value("${minio.accessKey}")
    public void setAccessKey(String accessKey) {
        MinioUtil.accessKey = accessKey;
    }

    @Value("${minio.secretKey}")
    public void setSecretKey(String secretKey) {
        MinioUtil.secretKey = secretKey;
    }

    @Value("${minio.bucket}")
    public void setBucket(String bucket) {
        MinioUtil.bucket = bucket;
    }

    public static String getMinioPrefix(Long userId, String key) {

        return userId + ":" + key + "-" + UUID.randomUUID().toString();

    }

}
