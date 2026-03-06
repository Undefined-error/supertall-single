package com.ruoyi.common.utils.api;

import org.apache.commons.codec.binary.Hex;

import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.*;


public class AppUtils {
    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final int STRING_LENGTH = 6;
    private static final long EXPIRATION_TIME = 180000; // 180 seconds in milliseconds
    private static final Set<String> recentStrings = new HashSet<>();
    private static long lastGeneratedTime = 0;

    public static String generateRandomString() { // 生成6个随机字符，保证在某段时间内不重复。
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastGeneratedTime > EXPIRATION_TIME) {
            recentStrings.clear(); // Clear the set if 180 seconds have passed
            lastGeneratedTime = currentTime;
        }

        Random random = new Random();
        StringBuilder sb = new StringBuilder(STRING_LENGTH);
        while (sb.length() < STRING_LENGTH) {
            int index = random.nextInt(CHARACTERS.length());
            String nextString = String.valueOf(CHARACTERS.charAt(index));

            // Check if the generated string is not in the recent strings set
            if (!recentStrings.contains(nextString)) {
                sb.append(nextString);
                recentStrings.add(nextString); // Add to the set to avoid repetition
            }
        }
        return sb.toString();
    }
    /**
     * 私钥签名
     *
     * @param privateKeyStr 私钥字符串（Base64编码）
     * @param dataStr       待签名数据字符串
     * @return 签名字符串（Base64编码）
     */
    public static String signature(String privateKeyStr, String dataStr) {
        try {
            byte[] keyBytes = Base64.getDecoder().decode(privateKeyStr);
            PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(keyBytes);
            KeyFactory keyFactory = KeyFactory.getInstance("EC");
            PrivateKey privateKey = keyFactory.generatePrivate(keySpec);
            Signature signature = Signature.getInstance("SHA256withECDSA");
            signature.initSign(privateKey);
            signature.update(dataStr.getBytes());
            byte[] sigBytes = signature.sign();
            return Base64.getEncoder().encodeToString(sigBytes);
        } catch (Exception e) {
            throw new RuntimeException("签名失败,请检查你的密钥是否正确");
        }
    }

    /**
     * 公钥验签
     *
     * @param dataStr       待验证数据字符串
     * @param publicKeyStr  公钥字符串（Base64编码）
     * @param signStr       签名字符串（Base64编码）
     * @return 验证结果
     * @throws Exception
     */
    public static boolean verifySignature(String dataStr, String publicKeyStr, String signStr) throws Exception {
        byte[] publicBytes = Base64.getDecoder().decode(publicKeyStr);
        X509EncodedKeySpec keySpec = new X509EncodedKeySpec(publicBytes);
        KeyFactory keyFactory = KeyFactory.getInstance("EC");
        PublicKey publicKey = keyFactory.generatePublic(keySpec);
        Signature signature = Signature.getInstance("SHA256withECDSA");
        signature.initVerify(publicKey);
        signature.update(dataStr.getBytes());
        return signature.verify(Base64.getDecoder().decode(signStr));
    }

    /**
     * 生成公私钥对
     *
     * @return 密钥对Map，包含公钥和私钥（Base64编码）
     * @throws Exception
     */
    public static Map<String, String> initKeyPair() throws Exception {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC");
        keyPairGenerator.initialize(256); // 使用256位的密钥长度
        KeyPair keyPair = keyPairGenerator.generateKeyPair();
        PublicKey publicKey = keyPair.getPublic();
        PrivateKey privateKey = keyPair.getPrivate();
        Map<String, String> keyMap = new HashMap<>();
        keyMap.put("publicKey", Base64.getEncoder().encodeToString(publicKey.getEncoded()));
        keyMap.put("privateKey", Base64.getEncoder().encodeToString(privateKey.getEncoded()));
        return keyMap;
    }

//    /**
//     * 私钥签名
//     *
//     * @param privateKeyStr
//     * @param dataStr
//     * @return
//     */
//    public static String sha256withRSASignature(String privateKeyStr, String dataStr) {
//        try {
//            byte[] key = Base64.getDecoder().decode(privateKeyStr);
//            byte[] data = dataStr.getBytes();
//            PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(key);
//            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
//            PrivateKey privateKey = keyFactory.generatePrivate(keySpec);
//            Signature signature = Signature.getInstance("SHA256withRSA");
//            signature.initSign(privateKey);
//            signature.update(data);
//            return new String(Base64.getEncoder().encode(signature.sign()));
//        } catch (Exception e) {
//            throw new RuntimeException("签名失败,请检查你的密钥是否正确");
//        }
//    }
//
//    /**
//     * 公钥验签
//     *
//     * @param dataStr
//     * @param publicKeyStr
//     * @param signStr
//     * @return
//     * @throws Exception
//     */
//    public static boolean rsaVerifySignature(String dataStr, String publicKeyStr, String signStr) throws Exception {
//        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
//        X509EncodedKeySpec x509EncodedKeySpec = new X509EncodedKeySpec(Base64.getDecoder().decode(publicKeyStr));
//        PublicKey publicKey = keyFactory.generatePublic(x509EncodedKeySpec);
//        Signature signature = Signature.getInstance("SHA256withRSA");
//        signature.initVerify(publicKey);
//        signature.update(dataStr.getBytes());
//        return signature.verify(Base64.getDecoder().decode(signStr));
//    }
//
//    /**
//     * 生成公私钥对
//     *
//     * @throws Exception
//     */
//    public static Map<String, String> initKeyPair() throws Exception {
//        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
//        keyPairGenerator.initialize(1024);
//        KeyPair keyPair = keyPairGenerator.generateKeyPair();
//        RSAPublicKey publicKey = (RSAPublicKey) keyPair.getPublic();
//        RSAPrivateKey privateKey = (RSAPrivateKey) keyPair.getPrivate();
//        Map<String, String> keyMap = Maps.newHashMap();
//        keyMap.put("publicKey", new String(Base64.getEncoder().encode(publicKey.getEncoded())));
//        keyMap.put("privateKey", new String(Base64.getEncoder().encode(privateKey.getEncoded())));
//
//        return keyMap;
//    }


    public static String getSHA256Str(String str) {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
        byte[] hash = messageDigest.digest(str.getBytes(StandardCharsets.UTF_8));
        return Hex.encodeHexString(hash);
    }

}

